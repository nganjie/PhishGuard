/**
 */
package cm.enspd.phishguard;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each operation of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * <!-- begin-model-doc -->
 * PIM de la plateforme PhishGuard : politiques de détection des URL de phishing en temps réel.
 * <!-- end-model-doc -->
 * @see cm.enspd.phishguard.PhishguardFactory
 * @model kind="package"
 *        annotation="http://www.eclipse.org/emf/2002/Ecore"
 * @generated
 */
public interface PhishguardPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "phishguard";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://enspd.cm/phishguard";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "phishguard";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	PhishguardPackage eINSTANCE = cm.enspd.phishguard.impl.PhishguardPackageImpl.init();

	/**
	 * The meta object id for the '{@link cm.enspd.phishguard.impl.PolitiqueDetectionImpl <em>Politique Detection</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cm.enspd.phishguard.impl.PolitiqueDetectionImpl
	 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getPolitiqueDetection()
	 * @generated
	 */
	int POLITIQUE_DETECTION = 0;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POLITIQUE_DETECTION__NAME = 0;

	/**
	 * The feature id for the '<em><b>Seuil Suspect</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POLITIQUE_DETECTION__SEUIL_SUSPECT = 1;

	/**
	 * The feature id for the '<em><b>Seuil Dangereux</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POLITIQUE_DETECTION__SEUIL_DANGEREUX = 2;

	/**
	 * The feature id for the '<em><b>Marques</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POLITIQUE_DETECTION__MARQUES = 3;

	/**
	 * The feature id for the '<em><b>Listes</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POLITIQUE_DETECTION__LISTES = 4;

	/**
	 * The feature id for the '<em><b>Regles</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POLITIQUE_DETECTION__REGLES = 5;

	/**
	 * The number of structural features of the '<em>Politique Detection</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POLITIQUE_DETECTION_FEATURE_COUNT = 6;

	/**
	 * The operation id for the '<em>Seuils Coherents</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POLITIQUE_DETECTION___SEUILS_COHERENTS__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The operation id for the '<em>Noms Marques Uniques</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POLITIQUE_DETECTION___NOMS_MARQUES_UNIQUES__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * The operation id for the '<em>Noms Regles Uniques</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POLITIQUE_DETECTION___NOMS_REGLES_UNIQUES__DIAGNOSTICCHAIN_MAP = 2;

	/**
	 * The number of operations of the '<em>Politique Detection</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POLITIQUE_DETECTION_OPERATION_COUNT = 3;

	/**
	 * The meta object id for the '{@link cm.enspd.phishguard.impl.MarqueImpl <em>Marque</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cm.enspd.phishguard.impl.MarqueImpl
	 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getMarque()
	 * @generated
	 */
	int MARQUE = 1;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MARQUE__NAME = 0;

	/**
	 * The feature id for the '<em><b>Libelle</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MARQUE__LIBELLE = 1;

	/**
	 * The feature id for the '<em><b>Domaines Officiels</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MARQUE__DOMAINES_OFFICIELS = 2;

	/**
	 * The number of structural features of the '<em>Marque</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MARQUE_FEATURE_COUNT = 3;

	/**
	 * The operation id for the '<em>Domaines Valides</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MARQUE___DOMAINES_VALIDES__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The number of operations of the '<em>Marque</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MARQUE_OPERATION_COUNT = 1;

	/**
	 * The meta object id for the '{@link cm.enspd.phishguard.impl.ListeMotsImpl <em>Liste Mots</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cm.enspd.phishguard.impl.ListeMotsImpl
	 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getListeMots()
	 * @generated
	 */
	int LISTE_MOTS = 2;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LISTE_MOTS__NAME = 0;

	/**
	 * The feature id for the '<em><b>Mots</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LISTE_MOTS__MOTS = 1;

	/**
	 * The number of structural features of the '<em>Liste Mots</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LISTE_MOTS_FEATURE_COUNT = 2;

	/**
	 * The operation id for the '<em>Mots Non Vides</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LISTE_MOTS___MOTS_NON_VIDES__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The number of operations of the '<em>Liste Mots</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LISTE_MOTS_OPERATION_COUNT = 1;

	/**
	 * The meta object id for the '{@link cm.enspd.phishguard.impl.RegleImpl <em>Regle</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cm.enspd.phishguard.impl.RegleImpl
	 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getRegle()
	 * @generated
	 */
	int REGLE = 3;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REGLE__NAME = 0;

	/**
	 * The feature id for the '<em><b>Description</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REGLE__DESCRIPTION = 1;

	/**
	 * The feature id for the '<em><b>Desactivee</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REGLE__DESACTIVEE = 2;

	/**
	 * The feature id for the '<em><b>Operateur</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REGLE__OPERATEUR = 3;

	/**
	 * The feature id for the '<em><b>Score</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REGLE__SCORE = 4;

	/**
	 * The feature id for the '<em><b>Severite</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REGLE__SEVERITE = 5;

	/**
	 * The feature id for the '<em><b>Action</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REGLE__ACTION = 6;

	/**
	 * The feature id for the '<em><b>Conditions</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REGLE__CONDITIONS = 7;

	/**
	 * The number of structural features of the '<em>Regle</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REGLE_FEATURE_COUNT = 8;

	/**
	 * The operation id for the '<em>Score Valide</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REGLE___SCORE_VALIDE__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The operation id for the '<em>Blocage Reserve Aux Menaces Graves</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REGLE___BLOCAGE_RESERVE_AUX_MENACES_GRAVES__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * The number of operations of the '<em>Regle</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REGLE_OPERATION_COUNT = 2;

	/**
	 * The meta object id for the '{@link cm.enspd.phishguard.impl.ConditionImpl <em>Condition</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cm.enspd.phishguard.impl.ConditionImpl
	 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getCondition()
	 * @generated
	 */
	int CONDITION = 4;

	/**
	 * The number of structural features of the '<em>Condition</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONDITION_FEATURE_COUNT = 0;

	/**
	 * The number of operations of the '<em>Condition</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONDITION_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link cm.enspd.phishguard.impl.ImitationMarqueImpl <em>Imitation Marque</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cm.enspd.phishguard.impl.ImitationMarqueImpl
	 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getImitationMarque()
	 * @generated
	 */
	int IMITATION_MARQUE = 5;

	/**
	 * The feature id for the '<em><b>Marque</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMITATION_MARQUE__MARQUE = CONDITION_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Distance Max</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMITATION_MARQUE__DISTANCE_MAX = CONDITION_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Imitation Marque</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMITATION_MARQUE_FEATURE_COUNT = CONDITION_FEATURE_COUNT + 2;

	/**
	 * The operation id for the '<em>Distance Raisonnable</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMITATION_MARQUE___DISTANCE_RAISONNABLE__DIAGNOSTICCHAIN_MAP = CONDITION_OPERATION_COUNT + 0;

	/**
	 * The number of operations of the '<em>Imitation Marque</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMITATION_MARQUE_OPERATION_COUNT = CONDITION_OPERATION_COUNT + 1;

	/**
	 * The meta object id for the '{@link cm.enspd.phishguard.impl.AgeDomaineImpl <em>Age Domaine</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cm.enspd.phishguard.impl.AgeDomaineImpl
	 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getAgeDomaine()
	 * @generated
	 */
	int AGE_DOMAINE = 6;

	/**
	 * The feature id for the '<em><b>Jours Max</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AGE_DOMAINE__JOURS_MAX = CONDITION_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Age Domaine</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AGE_DOMAINE_FEATURE_COUNT = CONDITION_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Jours Positifs</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AGE_DOMAINE___JOURS_POSITIFS__DIAGNOSTICCHAIN_MAP = CONDITION_OPERATION_COUNT + 0;

	/**
	 * The number of operations of the '<em>Age Domaine</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AGE_DOMAINE_OPERATION_COUNT = CONDITION_OPERATION_COUNT + 1;

	/**
	 * The meta object id for the '{@link cm.enspd.phishguard.impl.ExtensionSuspecteImpl <em>Extension Suspecte</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cm.enspd.phishguard.impl.ExtensionSuspecteImpl
	 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getExtensionSuspecte()
	 * @generated
	 */
	int EXTENSION_SUSPECTE = 7;

	/**
	 * The feature id for the '<em><b>Extensions</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXTENSION_SUSPECTE__EXTENSIONS = CONDITION_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Extension Suspecte</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXTENSION_SUSPECTE_FEATURE_COUNT = CONDITION_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Extensions Commencent Par Point</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXTENSION_SUSPECTE___EXTENSIONS_COMMENCENT_PAR_POINT__DIAGNOSTICCHAIN_MAP = CONDITION_OPERATION_COUNT + 0;

	/**
	 * The number of operations of the '<em>Extension Suspecte</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXTENSION_SUSPECTE_OPERATION_COUNT = CONDITION_OPERATION_COUNT + 1;

	/**
	 * The meta object id for the '{@link cm.enspd.phishguard.impl.MotsDansUrlImpl <em>Mots Dans Url</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cm.enspd.phishguard.impl.MotsDansUrlImpl
	 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getMotsDansUrl()
	 * @generated
	 */
	int MOTS_DANS_URL = 8;

	/**
	 * The feature id for the '<em><b>Liste</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOTS_DANS_URL__LISTE = CONDITION_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Mots Dans Url</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOTS_DANS_URL_FEATURE_COUNT = CONDITION_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Mots Dans Url</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOTS_DANS_URL_OPERATION_COUNT = CONDITION_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link cm.enspd.phishguard.impl.SansHttpsImpl <em>Sans Https</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cm.enspd.phishguard.impl.SansHttpsImpl
	 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getSansHttps()
	 * @generated
	 */
	int SANS_HTTPS = 9;

	/**
	 * The number of structural features of the '<em>Sans Https</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SANS_HTTPS_FEATURE_COUNT = CONDITION_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Sans Https</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SANS_HTTPS_OPERATION_COUNT = CONDITION_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link cm.enspd.phishguard.impl.AdresseIPImpl <em>Adresse IP</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cm.enspd.phishguard.impl.AdresseIPImpl
	 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getAdresseIP()
	 * @generated
	 */
	int ADRESSE_IP = 10;

	/**
	 * The number of structural features of the '<em>Adresse IP</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ADRESSE_IP_FEATURE_COUNT = CONDITION_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Adresse IP</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ADRESSE_IP_OPERATION_COUNT = CONDITION_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link cm.enspd.phishguard.impl.LongueurUrlImpl <em>Longueur Url</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cm.enspd.phishguard.impl.LongueurUrlImpl
	 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getLongueurUrl()
	 * @generated
	 */
	int LONGUEUR_URL = 11;

	/**
	 * The feature id for the '<em><b>Max</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LONGUEUR_URL__MAX = CONDITION_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Longueur Url</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LONGUEUR_URL_FEATURE_COUNT = CONDITION_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Longueur Plausible</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LONGUEUR_URL___LONGUEUR_PLAUSIBLE__DIAGNOSTICCHAIN_MAP = CONDITION_OPERATION_COUNT + 0;

	/**
	 * The number of operations of the '<em>Longueur Url</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LONGUEUR_URL_OPERATION_COUNT = CONDITION_OPERATION_COUNT + 1;

	/**
	 * The meta object id for the '{@link cm.enspd.phishguard.impl.RaccourcisseurImpl <em>Raccourcisseur</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cm.enspd.phishguard.impl.RaccourcisseurImpl
	 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getRaccourcisseur()
	 * @generated
	 */
	int RACCOURCISSEUR = 12;

	/**
	 * The number of structural features of the '<em>Raccourcisseur</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RACCOURCISSEUR_FEATURE_COUNT = CONDITION_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Raccourcisseur</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RACCOURCISSEUR_OPERATION_COUNT = CONDITION_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link cm.enspd.phishguard.impl.ListeNoireImpl <em>Liste Noire</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cm.enspd.phishguard.impl.ListeNoireImpl
	 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getListeNoire()
	 * @generated
	 */
	int LISTE_NOIRE = 13;

	/**
	 * The feature id for the '<em><b>Source</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LISTE_NOIRE__SOURCE = CONDITION_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Liste Noire</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LISTE_NOIRE_FEATURE_COUNT = CONDITION_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Liste Noire</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LISTE_NOIRE_OPERATION_COUNT = CONDITION_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link cm.enspd.phishguard.Operateur <em>Operateur</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cm.enspd.phishguard.Operateur
	 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getOperateur()
	 * @generated
	 */
	int OPERATEUR = 14;

	/**
	 * The meta object id for the '{@link cm.enspd.phishguard.Severite <em>Severite</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cm.enspd.phishguard.Severite
	 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getSeverite()
	 * @generated
	 */
	int SEVERITE = 15;

	/**
	 * The meta object id for the '{@link cm.enspd.phishguard.Action <em>Action</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cm.enspd.phishguard.Action
	 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getAction()
	 * @generated
	 */
	int ACTION = 16;

	/**
	 * The meta object id for the '{@link cm.enspd.phishguard.SourceListe <em>Source Liste</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cm.enspd.phishguard.SourceListe
	 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getSourceListe()
	 * @generated
	 */
	int SOURCE_LISTE = 17;


	/**
	 * Returns the meta object for class '{@link cm.enspd.phishguard.PolitiqueDetection <em>Politique Detection</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Politique Detection</em>'.
	 * @see cm.enspd.phishguard.PolitiqueDetection
	 * @generated
	 */
	EClass getPolitiqueDetection();

	/**
	 * Returns the meta object for the attribute '{@link cm.enspd.phishguard.PolitiqueDetection#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see cm.enspd.phishguard.PolitiqueDetection#getName()
	 * @see #getPolitiqueDetection()
	 * @generated
	 */
	EAttribute getPolitiqueDetection_Name();

	/**
	 * Returns the meta object for the attribute '{@link cm.enspd.phishguard.PolitiqueDetection#getSeuilSuspect <em>Seuil Suspect</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Seuil Suspect</em>'.
	 * @see cm.enspd.phishguard.PolitiqueDetection#getSeuilSuspect()
	 * @see #getPolitiqueDetection()
	 * @generated
	 */
	EAttribute getPolitiqueDetection_SeuilSuspect();

	/**
	 * Returns the meta object for the attribute '{@link cm.enspd.phishguard.PolitiqueDetection#getSeuilDangereux <em>Seuil Dangereux</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Seuil Dangereux</em>'.
	 * @see cm.enspd.phishguard.PolitiqueDetection#getSeuilDangereux()
	 * @see #getPolitiqueDetection()
	 * @generated
	 */
	EAttribute getPolitiqueDetection_SeuilDangereux();

	/**
	 * Returns the meta object for the containment reference list '{@link cm.enspd.phishguard.PolitiqueDetection#getMarques <em>Marques</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Marques</em>'.
	 * @see cm.enspd.phishguard.PolitiqueDetection#getMarques()
	 * @see #getPolitiqueDetection()
	 * @generated
	 */
	EReference getPolitiqueDetection_Marques();

	/**
	 * Returns the meta object for the containment reference list '{@link cm.enspd.phishguard.PolitiqueDetection#getListes <em>Listes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Listes</em>'.
	 * @see cm.enspd.phishguard.PolitiqueDetection#getListes()
	 * @see #getPolitiqueDetection()
	 * @generated
	 */
	EReference getPolitiqueDetection_Listes();

	/**
	 * Returns the meta object for the containment reference list '{@link cm.enspd.phishguard.PolitiqueDetection#getRegles <em>Regles</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Regles</em>'.
	 * @see cm.enspd.phishguard.PolitiqueDetection#getRegles()
	 * @see #getPolitiqueDetection()
	 * @generated
	 */
	EReference getPolitiqueDetection_Regles();

	/**
	 * Returns the meta object for the '{@link cm.enspd.phishguard.PolitiqueDetection#seuilsCoherents(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Seuils Coherents</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Seuils Coherents</em>' operation.
	 * @see cm.enspd.phishguard.PolitiqueDetection#seuilsCoherents(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getPolitiqueDetection__SeuilsCoherents__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link cm.enspd.phishguard.PolitiqueDetection#nomsMarquesUniques(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Noms Marques Uniques</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Noms Marques Uniques</em>' operation.
	 * @see cm.enspd.phishguard.PolitiqueDetection#nomsMarquesUniques(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getPolitiqueDetection__NomsMarquesUniques__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link cm.enspd.phishguard.PolitiqueDetection#nomsReglesUniques(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Noms Regles Uniques</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Noms Regles Uniques</em>' operation.
	 * @see cm.enspd.phishguard.PolitiqueDetection#nomsReglesUniques(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getPolitiqueDetection__NomsReglesUniques__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link cm.enspd.phishguard.Marque <em>Marque</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Marque</em>'.
	 * @see cm.enspd.phishguard.Marque
	 * @generated
	 */
	EClass getMarque();

	/**
	 * Returns the meta object for the attribute '{@link cm.enspd.phishguard.Marque#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see cm.enspd.phishguard.Marque#getName()
	 * @see #getMarque()
	 * @generated
	 */
	EAttribute getMarque_Name();

	/**
	 * Returns the meta object for the attribute '{@link cm.enspd.phishguard.Marque#getLibelle <em>Libelle</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Libelle</em>'.
	 * @see cm.enspd.phishguard.Marque#getLibelle()
	 * @see #getMarque()
	 * @generated
	 */
	EAttribute getMarque_Libelle();

	/**
	 * Returns the meta object for the attribute list '{@link cm.enspd.phishguard.Marque#getDomainesOfficiels <em>Domaines Officiels</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute list '<em>Domaines Officiels</em>'.
	 * @see cm.enspd.phishguard.Marque#getDomainesOfficiels()
	 * @see #getMarque()
	 * @generated
	 */
	EAttribute getMarque_DomainesOfficiels();

	/**
	 * Returns the meta object for the '{@link cm.enspd.phishguard.Marque#domainesValides(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Domaines Valides</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Domaines Valides</em>' operation.
	 * @see cm.enspd.phishguard.Marque#domainesValides(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getMarque__DomainesValides__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link cm.enspd.phishguard.ListeMots <em>Liste Mots</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Liste Mots</em>'.
	 * @see cm.enspd.phishguard.ListeMots
	 * @generated
	 */
	EClass getListeMots();

	/**
	 * Returns the meta object for the attribute '{@link cm.enspd.phishguard.ListeMots#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see cm.enspd.phishguard.ListeMots#getName()
	 * @see #getListeMots()
	 * @generated
	 */
	EAttribute getListeMots_Name();

	/**
	 * Returns the meta object for the attribute list '{@link cm.enspd.phishguard.ListeMots#getMots <em>Mots</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute list '<em>Mots</em>'.
	 * @see cm.enspd.phishguard.ListeMots#getMots()
	 * @see #getListeMots()
	 * @generated
	 */
	EAttribute getListeMots_Mots();

	/**
	 * Returns the meta object for the '{@link cm.enspd.phishguard.ListeMots#motsNonVides(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Mots Non Vides</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Mots Non Vides</em>' operation.
	 * @see cm.enspd.phishguard.ListeMots#motsNonVides(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getListeMots__MotsNonVides__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link cm.enspd.phishguard.Regle <em>Regle</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Regle</em>'.
	 * @see cm.enspd.phishguard.Regle
	 * @generated
	 */
	EClass getRegle();

	/**
	 * Returns the meta object for the attribute '{@link cm.enspd.phishguard.Regle#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see cm.enspd.phishguard.Regle#getName()
	 * @see #getRegle()
	 * @generated
	 */
	EAttribute getRegle_Name();

	/**
	 * Returns the meta object for the attribute '{@link cm.enspd.phishguard.Regle#getDescription <em>Description</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Description</em>'.
	 * @see cm.enspd.phishguard.Regle#getDescription()
	 * @see #getRegle()
	 * @generated
	 */
	EAttribute getRegle_Description();

	/**
	 * Returns the meta object for the attribute '{@link cm.enspd.phishguard.Regle#isDesactivee <em>Desactivee</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Desactivee</em>'.
	 * @see cm.enspd.phishguard.Regle#isDesactivee()
	 * @see #getRegle()
	 * @generated
	 */
	EAttribute getRegle_Desactivee();

	/**
	 * Returns the meta object for the attribute '{@link cm.enspd.phishguard.Regle#getOperateur <em>Operateur</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Operateur</em>'.
	 * @see cm.enspd.phishguard.Regle#getOperateur()
	 * @see #getRegle()
	 * @generated
	 */
	EAttribute getRegle_Operateur();

	/**
	 * Returns the meta object for the attribute '{@link cm.enspd.phishguard.Regle#getScore <em>Score</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Score</em>'.
	 * @see cm.enspd.phishguard.Regle#getScore()
	 * @see #getRegle()
	 * @generated
	 */
	EAttribute getRegle_Score();

	/**
	 * Returns the meta object for the attribute '{@link cm.enspd.phishguard.Regle#getSeverite <em>Severite</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Severite</em>'.
	 * @see cm.enspd.phishguard.Regle#getSeverite()
	 * @see #getRegle()
	 * @generated
	 */
	EAttribute getRegle_Severite();

	/**
	 * Returns the meta object for the attribute '{@link cm.enspd.phishguard.Regle#getAction <em>Action</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Action</em>'.
	 * @see cm.enspd.phishguard.Regle#getAction()
	 * @see #getRegle()
	 * @generated
	 */
	EAttribute getRegle_Action();

	/**
	 * Returns the meta object for the containment reference list '{@link cm.enspd.phishguard.Regle#getConditions <em>Conditions</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Conditions</em>'.
	 * @see cm.enspd.phishguard.Regle#getConditions()
	 * @see #getRegle()
	 * @generated
	 */
	EReference getRegle_Conditions();

	/**
	 * Returns the meta object for the '{@link cm.enspd.phishguard.Regle#scoreValide(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Score Valide</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Score Valide</em>' operation.
	 * @see cm.enspd.phishguard.Regle#scoreValide(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getRegle__ScoreValide__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link cm.enspd.phishguard.Regle#blocageReserveAuxMenacesGraves(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Blocage Reserve Aux Menaces Graves</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Blocage Reserve Aux Menaces Graves</em>' operation.
	 * @see cm.enspd.phishguard.Regle#blocageReserveAuxMenacesGraves(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getRegle__BlocageReserveAuxMenacesGraves__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link cm.enspd.phishguard.Condition <em>Condition</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Condition</em>'.
	 * @see cm.enspd.phishguard.Condition
	 * @generated
	 */
	EClass getCondition();

	/**
	 * Returns the meta object for class '{@link cm.enspd.phishguard.ImitationMarque <em>Imitation Marque</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Imitation Marque</em>'.
	 * @see cm.enspd.phishguard.ImitationMarque
	 * @generated
	 */
	EClass getImitationMarque();

	/**
	 * Returns the meta object for the reference '{@link cm.enspd.phishguard.ImitationMarque#getMarque <em>Marque</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Marque</em>'.
	 * @see cm.enspd.phishguard.ImitationMarque#getMarque()
	 * @see #getImitationMarque()
	 * @generated
	 */
	EReference getImitationMarque_Marque();

	/**
	 * Returns the meta object for the attribute '{@link cm.enspd.phishguard.ImitationMarque#getDistanceMax <em>Distance Max</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Distance Max</em>'.
	 * @see cm.enspd.phishguard.ImitationMarque#getDistanceMax()
	 * @see #getImitationMarque()
	 * @generated
	 */
	EAttribute getImitationMarque_DistanceMax();

	/**
	 * Returns the meta object for the '{@link cm.enspd.phishguard.ImitationMarque#distanceRaisonnable(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Distance Raisonnable</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Distance Raisonnable</em>' operation.
	 * @see cm.enspd.phishguard.ImitationMarque#distanceRaisonnable(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getImitationMarque__DistanceRaisonnable__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link cm.enspd.phishguard.AgeDomaine <em>Age Domaine</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Age Domaine</em>'.
	 * @see cm.enspd.phishguard.AgeDomaine
	 * @generated
	 */
	EClass getAgeDomaine();

	/**
	 * Returns the meta object for the attribute '{@link cm.enspd.phishguard.AgeDomaine#getJoursMax <em>Jours Max</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Jours Max</em>'.
	 * @see cm.enspd.phishguard.AgeDomaine#getJoursMax()
	 * @see #getAgeDomaine()
	 * @generated
	 */
	EAttribute getAgeDomaine_JoursMax();

	/**
	 * Returns the meta object for the '{@link cm.enspd.phishguard.AgeDomaine#joursPositifs(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Jours Positifs</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Jours Positifs</em>' operation.
	 * @see cm.enspd.phishguard.AgeDomaine#joursPositifs(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getAgeDomaine__JoursPositifs__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link cm.enspd.phishguard.ExtensionSuspecte <em>Extension Suspecte</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Extension Suspecte</em>'.
	 * @see cm.enspd.phishguard.ExtensionSuspecte
	 * @generated
	 */
	EClass getExtensionSuspecte();

	/**
	 * Returns the meta object for the attribute list '{@link cm.enspd.phishguard.ExtensionSuspecte#getExtensions <em>Extensions</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute list '<em>Extensions</em>'.
	 * @see cm.enspd.phishguard.ExtensionSuspecte#getExtensions()
	 * @see #getExtensionSuspecte()
	 * @generated
	 */
	EAttribute getExtensionSuspecte_Extensions();

	/**
	 * Returns the meta object for the '{@link cm.enspd.phishguard.ExtensionSuspecte#extensionsCommencentParPoint(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Extensions Commencent Par Point</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Extensions Commencent Par Point</em>' operation.
	 * @see cm.enspd.phishguard.ExtensionSuspecte#extensionsCommencentParPoint(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getExtensionSuspecte__ExtensionsCommencentParPoint__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link cm.enspd.phishguard.MotsDansUrl <em>Mots Dans Url</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Mots Dans Url</em>'.
	 * @see cm.enspd.phishguard.MotsDansUrl
	 * @generated
	 */
	EClass getMotsDansUrl();

	/**
	 * Returns the meta object for the reference '{@link cm.enspd.phishguard.MotsDansUrl#getListe <em>Liste</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Liste</em>'.
	 * @see cm.enspd.phishguard.MotsDansUrl#getListe()
	 * @see #getMotsDansUrl()
	 * @generated
	 */
	EReference getMotsDansUrl_Liste();

	/**
	 * Returns the meta object for class '{@link cm.enspd.phishguard.SansHttps <em>Sans Https</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Sans Https</em>'.
	 * @see cm.enspd.phishguard.SansHttps
	 * @generated
	 */
	EClass getSansHttps();

	/**
	 * Returns the meta object for class '{@link cm.enspd.phishguard.AdresseIP <em>Adresse IP</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Adresse IP</em>'.
	 * @see cm.enspd.phishguard.AdresseIP
	 * @generated
	 */
	EClass getAdresseIP();

	/**
	 * Returns the meta object for class '{@link cm.enspd.phishguard.LongueurUrl <em>Longueur Url</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Longueur Url</em>'.
	 * @see cm.enspd.phishguard.LongueurUrl
	 * @generated
	 */
	EClass getLongueurUrl();

	/**
	 * Returns the meta object for the attribute '{@link cm.enspd.phishguard.LongueurUrl#getMax <em>Max</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Max</em>'.
	 * @see cm.enspd.phishguard.LongueurUrl#getMax()
	 * @see #getLongueurUrl()
	 * @generated
	 */
	EAttribute getLongueurUrl_Max();

	/**
	 * Returns the meta object for the '{@link cm.enspd.phishguard.LongueurUrl#longueurPlausible(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Longueur Plausible</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Longueur Plausible</em>' operation.
	 * @see cm.enspd.phishguard.LongueurUrl#longueurPlausible(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getLongueurUrl__LongueurPlausible__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link cm.enspd.phishguard.Raccourcisseur <em>Raccourcisseur</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Raccourcisseur</em>'.
	 * @see cm.enspd.phishguard.Raccourcisseur
	 * @generated
	 */
	EClass getRaccourcisseur();

	/**
	 * Returns the meta object for class '{@link cm.enspd.phishguard.ListeNoire <em>Liste Noire</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Liste Noire</em>'.
	 * @see cm.enspd.phishguard.ListeNoire
	 * @generated
	 */
	EClass getListeNoire();

	/**
	 * Returns the meta object for the attribute '{@link cm.enspd.phishguard.ListeNoire#getSource <em>Source</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Source</em>'.
	 * @see cm.enspd.phishguard.ListeNoire#getSource()
	 * @see #getListeNoire()
	 * @generated
	 */
	EAttribute getListeNoire_Source();

	/**
	 * Returns the meta object for enum '{@link cm.enspd.phishguard.Operateur <em>Operateur</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Operateur</em>'.
	 * @see cm.enspd.phishguard.Operateur
	 * @generated
	 */
	EEnum getOperateur();

	/**
	 * Returns the meta object for enum '{@link cm.enspd.phishguard.Severite <em>Severite</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Severite</em>'.
	 * @see cm.enspd.phishguard.Severite
	 * @generated
	 */
	EEnum getSeverite();

	/**
	 * Returns the meta object for enum '{@link cm.enspd.phishguard.Action <em>Action</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Action</em>'.
	 * @see cm.enspd.phishguard.Action
	 * @generated
	 */
	EEnum getAction();

	/**
	 * Returns the meta object for enum '{@link cm.enspd.phishguard.SourceListe <em>Source Liste</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Source Liste</em>'.
	 * @see cm.enspd.phishguard.SourceListe
	 * @generated
	 */
	EEnum getSourceListe();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	PhishguardFactory getPhishguardFactory();

	/**
	 * <!-- begin-user-doc -->
	 * Defines literals for the meta objects that represent
	 * <ul>
	 *   <li>each class,</li>
	 *   <li>each feature of each class,</li>
	 *   <li>each operation of each class,</li>
	 *   <li>each enum,</li>
	 *   <li>and each data type</li>
	 * </ul>
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * The meta object literal for the '{@link cm.enspd.phishguard.impl.PolitiqueDetectionImpl <em>Politique Detection</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cm.enspd.phishguard.impl.PolitiqueDetectionImpl
		 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getPolitiqueDetection()
		 * @generated
		 */
		EClass POLITIQUE_DETECTION = eINSTANCE.getPolitiqueDetection();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute POLITIQUE_DETECTION__NAME = eINSTANCE.getPolitiqueDetection_Name();

		/**
		 * The meta object literal for the '<em><b>Seuil Suspect</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute POLITIQUE_DETECTION__SEUIL_SUSPECT = eINSTANCE.getPolitiqueDetection_SeuilSuspect();

		/**
		 * The meta object literal for the '<em><b>Seuil Dangereux</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute POLITIQUE_DETECTION__SEUIL_DANGEREUX = eINSTANCE.getPolitiqueDetection_SeuilDangereux();

		/**
		 * The meta object literal for the '<em><b>Marques</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference POLITIQUE_DETECTION__MARQUES = eINSTANCE.getPolitiqueDetection_Marques();

		/**
		 * The meta object literal for the '<em><b>Listes</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference POLITIQUE_DETECTION__LISTES = eINSTANCE.getPolitiqueDetection_Listes();

		/**
		 * The meta object literal for the '<em><b>Regles</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference POLITIQUE_DETECTION__REGLES = eINSTANCE.getPolitiqueDetection_Regles();

		/**
		 * The meta object literal for the '<em><b>Seuils Coherents</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation POLITIQUE_DETECTION___SEUILS_COHERENTS__DIAGNOSTICCHAIN_MAP = eINSTANCE.getPolitiqueDetection__SeuilsCoherents__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Noms Marques Uniques</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation POLITIQUE_DETECTION___NOMS_MARQUES_UNIQUES__DIAGNOSTICCHAIN_MAP = eINSTANCE.getPolitiqueDetection__NomsMarquesUniques__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Noms Regles Uniques</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation POLITIQUE_DETECTION___NOMS_REGLES_UNIQUES__DIAGNOSTICCHAIN_MAP = eINSTANCE.getPolitiqueDetection__NomsReglesUniques__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link cm.enspd.phishguard.impl.MarqueImpl <em>Marque</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cm.enspd.phishguard.impl.MarqueImpl
		 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getMarque()
		 * @generated
		 */
		EClass MARQUE = eINSTANCE.getMarque();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MARQUE__NAME = eINSTANCE.getMarque_Name();

		/**
		 * The meta object literal for the '<em><b>Libelle</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MARQUE__LIBELLE = eINSTANCE.getMarque_Libelle();

		/**
		 * The meta object literal for the '<em><b>Domaines Officiels</b></em>' attribute list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MARQUE__DOMAINES_OFFICIELS = eINSTANCE.getMarque_DomainesOfficiels();

		/**
		 * The meta object literal for the '<em><b>Domaines Valides</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation MARQUE___DOMAINES_VALIDES__DIAGNOSTICCHAIN_MAP = eINSTANCE.getMarque__DomainesValides__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link cm.enspd.phishguard.impl.ListeMotsImpl <em>Liste Mots</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cm.enspd.phishguard.impl.ListeMotsImpl
		 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getListeMots()
		 * @generated
		 */
		EClass LISTE_MOTS = eINSTANCE.getListeMots();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute LISTE_MOTS__NAME = eINSTANCE.getListeMots_Name();

		/**
		 * The meta object literal for the '<em><b>Mots</b></em>' attribute list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute LISTE_MOTS__MOTS = eINSTANCE.getListeMots_Mots();

		/**
		 * The meta object literal for the '<em><b>Mots Non Vides</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation LISTE_MOTS___MOTS_NON_VIDES__DIAGNOSTICCHAIN_MAP = eINSTANCE.getListeMots__MotsNonVides__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link cm.enspd.phishguard.impl.RegleImpl <em>Regle</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cm.enspd.phishguard.impl.RegleImpl
		 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getRegle()
		 * @generated
		 */
		EClass REGLE = eINSTANCE.getRegle();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute REGLE__NAME = eINSTANCE.getRegle_Name();

		/**
		 * The meta object literal for the '<em><b>Description</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute REGLE__DESCRIPTION = eINSTANCE.getRegle_Description();

		/**
		 * The meta object literal for the '<em><b>Desactivee</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute REGLE__DESACTIVEE = eINSTANCE.getRegle_Desactivee();

		/**
		 * The meta object literal for the '<em><b>Operateur</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute REGLE__OPERATEUR = eINSTANCE.getRegle_Operateur();

		/**
		 * The meta object literal for the '<em><b>Score</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute REGLE__SCORE = eINSTANCE.getRegle_Score();

		/**
		 * The meta object literal for the '<em><b>Severite</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute REGLE__SEVERITE = eINSTANCE.getRegle_Severite();

		/**
		 * The meta object literal for the '<em><b>Action</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute REGLE__ACTION = eINSTANCE.getRegle_Action();

		/**
		 * The meta object literal for the '<em><b>Conditions</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference REGLE__CONDITIONS = eINSTANCE.getRegle_Conditions();

		/**
		 * The meta object literal for the '<em><b>Score Valide</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation REGLE___SCORE_VALIDE__DIAGNOSTICCHAIN_MAP = eINSTANCE.getRegle__ScoreValide__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Blocage Reserve Aux Menaces Graves</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation REGLE___BLOCAGE_RESERVE_AUX_MENACES_GRAVES__DIAGNOSTICCHAIN_MAP = eINSTANCE.getRegle__BlocageReserveAuxMenacesGraves__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link cm.enspd.phishguard.impl.ConditionImpl <em>Condition</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cm.enspd.phishguard.impl.ConditionImpl
		 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getCondition()
		 * @generated
		 */
		EClass CONDITION = eINSTANCE.getCondition();

		/**
		 * The meta object literal for the '{@link cm.enspd.phishguard.impl.ImitationMarqueImpl <em>Imitation Marque</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cm.enspd.phishguard.impl.ImitationMarqueImpl
		 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getImitationMarque()
		 * @generated
		 */
		EClass IMITATION_MARQUE = eINSTANCE.getImitationMarque();

		/**
		 * The meta object literal for the '<em><b>Marque</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference IMITATION_MARQUE__MARQUE = eINSTANCE.getImitationMarque_Marque();

		/**
		 * The meta object literal for the '<em><b>Distance Max</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute IMITATION_MARQUE__DISTANCE_MAX = eINSTANCE.getImitationMarque_DistanceMax();

		/**
		 * The meta object literal for the '<em><b>Distance Raisonnable</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation IMITATION_MARQUE___DISTANCE_RAISONNABLE__DIAGNOSTICCHAIN_MAP = eINSTANCE.getImitationMarque__DistanceRaisonnable__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link cm.enspd.phishguard.impl.AgeDomaineImpl <em>Age Domaine</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cm.enspd.phishguard.impl.AgeDomaineImpl
		 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getAgeDomaine()
		 * @generated
		 */
		EClass AGE_DOMAINE = eINSTANCE.getAgeDomaine();

		/**
		 * The meta object literal for the '<em><b>Jours Max</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AGE_DOMAINE__JOURS_MAX = eINSTANCE.getAgeDomaine_JoursMax();

		/**
		 * The meta object literal for the '<em><b>Jours Positifs</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation AGE_DOMAINE___JOURS_POSITIFS__DIAGNOSTICCHAIN_MAP = eINSTANCE.getAgeDomaine__JoursPositifs__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link cm.enspd.phishguard.impl.ExtensionSuspecteImpl <em>Extension Suspecte</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cm.enspd.phishguard.impl.ExtensionSuspecteImpl
		 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getExtensionSuspecte()
		 * @generated
		 */
		EClass EXTENSION_SUSPECTE = eINSTANCE.getExtensionSuspecte();

		/**
		 * The meta object literal for the '<em><b>Extensions</b></em>' attribute list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EXTENSION_SUSPECTE__EXTENSIONS = eINSTANCE.getExtensionSuspecte_Extensions();

		/**
		 * The meta object literal for the '<em><b>Extensions Commencent Par Point</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation EXTENSION_SUSPECTE___EXTENSIONS_COMMENCENT_PAR_POINT__DIAGNOSTICCHAIN_MAP = eINSTANCE.getExtensionSuspecte__ExtensionsCommencentParPoint__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link cm.enspd.phishguard.impl.MotsDansUrlImpl <em>Mots Dans Url</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cm.enspd.phishguard.impl.MotsDansUrlImpl
		 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getMotsDansUrl()
		 * @generated
		 */
		EClass MOTS_DANS_URL = eINSTANCE.getMotsDansUrl();

		/**
		 * The meta object literal for the '<em><b>Liste</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference MOTS_DANS_URL__LISTE = eINSTANCE.getMotsDansUrl_Liste();

		/**
		 * The meta object literal for the '{@link cm.enspd.phishguard.impl.SansHttpsImpl <em>Sans Https</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cm.enspd.phishguard.impl.SansHttpsImpl
		 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getSansHttps()
		 * @generated
		 */
		EClass SANS_HTTPS = eINSTANCE.getSansHttps();

		/**
		 * The meta object literal for the '{@link cm.enspd.phishguard.impl.AdresseIPImpl <em>Adresse IP</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cm.enspd.phishguard.impl.AdresseIPImpl
		 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getAdresseIP()
		 * @generated
		 */
		EClass ADRESSE_IP = eINSTANCE.getAdresseIP();

		/**
		 * The meta object literal for the '{@link cm.enspd.phishguard.impl.LongueurUrlImpl <em>Longueur Url</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cm.enspd.phishguard.impl.LongueurUrlImpl
		 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getLongueurUrl()
		 * @generated
		 */
		EClass LONGUEUR_URL = eINSTANCE.getLongueurUrl();

		/**
		 * The meta object literal for the '<em><b>Max</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute LONGUEUR_URL__MAX = eINSTANCE.getLongueurUrl_Max();

		/**
		 * The meta object literal for the '<em><b>Longueur Plausible</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation LONGUEUR_URL___LONGUEUR_PLAUSIBLE__DIAGNOSTICCHAIN_MAP = eINSTANCE.getLongueurUrl__LongueurPlausible__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link cm.enspd.phishguard.impl.RaccourcisseurImpl <em>Raccourcisseur</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cm.enspd.phishguard.impl.RaccourcisseurImpl
		 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getRaccourcisseur()
		 * @generated
		 */
		EClass RACCOURCISSEUR = eINSTANCE.getRaccourcisseur();

		/**
		 * The meta object literal for the '{@link cm.enspd.phishguard.impl.ListeNoireImpl <em>Liste Noire</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cm.enspd.phishguard.impl.ListeNoireImpl
		 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getListeNoire()
		 * @generated
		 */
		EClass LISTE_NOIRE = eINSTANCE.getListeNoire();

		/**
		 * The meta object literal for the '<em><b>Source</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute LISTE_NOIRE__SOURCE = eINSTANCE.getListeNoire_Source();

		/**
		 * The meta object literal for the '{@link cm.enspd.phishguard.Operateur <em>Operateur</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cm.enspd.phishguard.Operateur
		 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getOperateur()
		 * @generated
		 */
		EEnum OPERATEUR = eINSTANCE.getOperateur();

		/**
		 * The meta object literal for the '{@link cm.enspd.phishguard.Severite <em>Severite</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cm.enspd.phishguard.Severite
		 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getSeverite()
		 * @generated
		 */
		EEnum SEVERITE = eINSTANCE.getSeverite();

		/**
		 * The meta object literal for the '{@link cm.enspd.phishguard.Action <em>Action</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cm.enspd.phishguard.Action
		 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getAction()
		 * @generated
		 */
		EEnum ACTION = eINSTANCE.getAction();

		/**
		 * The meta object literal for the '{@link cm.enspd.phishguard.SourceListe <em>Source Liste</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cm.enspd.phishguard.SourceListe
		 * @see cm.enspd.phishguard.impl.PhishguardPackageImpl#getSourceListe()
		 * @generated
		 */
		EEnum SOURCE_LISTE = eINSTANCE.getSourceListe();

	}

} //PhishguardPackage
