package cm.enspd.phishguard.gen.main;

import java.io.File;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.xmi.impl.EcoreResourceFactoryImpl;

/**
 * Enregistre le métamodèle PSM (moteur.ecore) quand le générateur tourne comme
 * application Java : ce métamodèle n'a pas de code EMF généré, il est chargé
 * dynamiquement depuis son fichier .ecore.
 *
 * À appeler dans Generate.registerPackages(...) (méthode marquée « @generated NOT ») :
 *     MetamodeleMoteur.enregistrer(resourceSet);
 *
 * Emplacement du fichier : propriété système -Dphishguard.moteur.ecore=..., sinon
 * ../cm.enspd.phishguard.transfo/metamodels/moteur.ecore (répertoire de travail =
 * projet cm.enspd.phishguard.gen, valeur par défaut d'un lancement Eclipse).
 * CODE ÉCRIT À LA MAIN.
 */
public final class MetamodeleMoteur {

    public static final String NS_URI = "http://enspd.cm/phishguard/moteur";

    private static final String CHEMIN_PAR_DEFAUT =
            "../cm.enspd.phishguard.transfo/metamodels/moteur.ecore";

    private MetamodeleMoteur() { }

    public static void enregistrer(ResourceSet resourceSet) {
        EPackage deja = EPackage.Registry.INSTANCE.getEPackage(NS_URI);
        if (deja != null) {
            resourceSet.getPackageRegistry().put(NS_URI, deja);
            return;
        }
        File fichier = new File(System.getProperty("phishguard.moteur.ecore", CHEMIN_PAR_DEFAUT));
        if (!fichier.isFile()) {
            throw new IllegalStateException("Métamodèle PSM introuvable : " + fichier.getAbsolutePath()
                    + " (préciser -Dphishguard.moteur.ecore=<chemin de moteur.ecore>)");
        }
        resourceSet.getResourceFactoryRegistry().getExtensionToFactoryMap()
                .put("ecore", new EcoreResourceFactoryImpl());
        Resource r = resourceSet.getResource(URI.createFileURI(fichier.getAbsolutePath()), true);
        EPackage moteur = (EPackage) r.getContents().get(0);
        resourceSet.getPackageRegistry().put(NS_URI, moteur);
        EPackage.Registry.INSTANCE.put(NS_URI, moteur);
    }
}
