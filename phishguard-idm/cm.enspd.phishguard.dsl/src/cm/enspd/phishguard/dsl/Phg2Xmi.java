package cm.enspd.phishguard.dsl;

import java.util.Collections;

import org.eclipse.emf.common.util.Diagnostic;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.util.Diagnostician;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;

import com.google.inject.Injector;

import cm.enspd.phishguard.PhishguardPackage;

/**
 * Convertit un texte .phg en modèle XMI conforme à phishguard.ecore, après validation
 * (syntaxe + contraintes OCL). Sert d'entrée à la transformation ATL hors du workbench.
 * Usage : Phg2Xmi chemin/politique.phg chemin/politique.xmi
 *
 * Exécuté comme application Java (hors IDE), les délégués OCL Pivot ne sont pas
 * enregistrés par les points d'extension Eclipse : on les enregistre ici, sinon EMF
 * répond « Unable to find delegate » pour chacune des contraintes du métamodèle.
 * Bundles requis dans le MANIFEST du projet DSL : cm.enspd.phishguard.model,
 * org.eclipse.ocl.pivot, org.eclipse.ocl.xtext.essentialocl.
 */
public class Phg2Xmi {

    public static void main(String[] args) {
        if (args.length != 2) {
            System.err.println("Usage : Phg2Xmi <entree.phg> <sortie.xmi>");
            System.exit(1);
        }
        initialiserOcl();
        // Hors IDE, le métamodèle importé (phishguard.ecore) n'est enregistré par aucun
        // point d'extension : sans cette ligne, « Unresolved proxy http://enspd.cm/phishguard ».
        // L'accès à eINSTANCE enregistre aussi le validateur EMF qui porte les contraintes OCL.
        EPackage.Registry.INSTANCE.put(PhishguardPackage.eNS_URI, PhishguardPackage.eINSTANCE);

        Injector injector = new PhishGuardDslStandaloneSetup().createInjectorAndDoEMFRegistration();
        ResourceSet rs = injector.getInstance(ResourceSet.class);
        Resource source = rs.getResource(URI.createFileURI(args[0]), true);

        if (!source.getErrors().isEmpty()) {
            source.getErrors().forEach(e ->
                    System.err.println("Erreur de syntaxe (ligne " + e.getLine() + ") : " + e.getMessage()));
            System.exit(2);
        }
        EObject racine = source.getContents().get(0);
        Diagnostic diagnostic = Diagnostician.INSTANCE.validate(racine);
        if (diagnostic.getSeverity() >= Diagnostic.ERROR) {
            afficher(diagnostic, "");
            System.exit(3);
        }
        rs.getResourceFactoryRegistry().getExtensionToFactoryMap().put("xmi", new XMIResourceFactoryImpl());
        Resource cible = rs.createResource(URI.createFileURI(args[1]));
        cible.getContents().add(EcoreUtil.copy(racine));
        try {
            cible.save(Collections.emptyMap());
            System.out.println("Modèle valide (syntaxe + OCL), écrit : " + args[1]);
        } catch (java.io.IOException e) {
            System.err.println("Écriture impossible : " + e.getMessage());
            System.exit(4);
        }
    }

    /** Enregistre la bibliothèque standard OCL et les délégués Pivot (mode autonome). */
    private static void initialiserOcl() {
        org.eclipse.ocl.pivot.model.OCLstdlib.install();
        org.eclipse.ocl.xtext.essentialocl.EssentialOCLStandaloneSetup.doSetup();
        org.eclipse.ocl.pivot.internal.delegate.OCLDelegateDomain.initialize(null);
    }

    private static void afficher(Diagnostic d, String retrait) {
        for (Diagnostic enfant : d.getChildren()) {
            if (enfant.getSeverity() >= Diagnostic.ERROR) {
                System.err.println(retrait + "Contrainte violée : " + enfant.getMessage());
            }
            afficher(enfant, retrait + "  ");
        }
    }
}
