package cm.enspd.phishguard.dsl;

import java.util.Collections;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.util.Diagnostician;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;

import com.google.inject.Injector;

/**
 * Convertit un texte .phg en modèle XMI conforme à phishguard.ecore, après validation
 * (syntaxe + contraintes OCL). Sert d'entrée à la transformation ATL hors du workbench.
 * Usage : Phg2Xmi chemin/politique.phg chemin/politique.xmi
 */
public class Phg2Xmi {

    public static void main(String[] args) {
        if (args.length != 2) {
            System.err.println("Usage : Phg2Xmi <entree.phg> <sortie.xmi>");
            System.exit(1);
        }
        Injector injector = new PhishGuardDslStandaloneSetup().createInjectorAndDoEMFRegistration();
        ResourceSet rs = injector.getInstance(ResourceSet.class);
        Resource source = rs.getResource(URI.createFileURI(args[0]), true);

        if (!source.getErrors().isEmpty()) {
            source.getErrors().forEach(e -> System.err.println("Erreur de syntaxe : " + e.getMessage()));
            System.exit(2);
        }
        EObject racine = source.getContents().get(0);
        var diagnostic = Diagnostician.INSTANCE.validate(racine);
        if (diagnostic.getSeverity() == org.eclipse.emf.common.util.Diagnostic.ERROR) {
            diagnostic.getChildren().forEach(d -> System.err.println("Contrainte violée : " + d.getMessage()));
            System.exit(3);
        }
        rs.getResourceFactoryRegistry().getExtensionToFactoryMap().put("xmi", new XMIResourceFactoryImpl());
        Resource cible = rs.createResource(URI.createFileURI(args[1]));
        cible.getContents().add(EcoreUtil.copy(racine));
        try {
            cible.save(Collections.emptyMap());
            System.out.println("Modèle écrit : " + args[1]);
        } catch (java.io.IOException e) {
            System.err.println("Écriture impossible : " + e.getMessage());
            System.exit(4);
        }
    }
}
