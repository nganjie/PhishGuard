/**
 */
package cm.enspd.phishguard.impl;

import cm.enspd.phishguard.*;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EDataType;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.impl.EFactoryImpl;

import org.eclipse.emf.ecore.plugin.EcorePlugin;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Factory</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class PhishguardFactoryImpl extends EFactoryImpl implements PhishguardFactory {
	/**
	 * Creates the default factory implementation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static PhishguardFactory init() {
		try {
			PhishguardFactory thePhishguardFactory = (PhishguardFactory)EPackage.Registry.INSTANCE.getEFactory(PhishguardPackage.eNS_URI);
			if (thePhishguardFactory != null) {
				return thePhishguardFactory;
			}
		}
		catch (Exception exception) {
			EcorePlugin.INSTANCE.log(exception);
		}
		return new PhishguardFactoryImpl();
	}

	/**
	 * Creates an instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public PhishguardFactoryImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EObject create(EClass eClass) {
		switch (eClass.getClassifierID()) {
			case PhishguardPackage.POLITIQUE_DETECTION: return createPolitiqueDetection();
			case PhishguardPackage.MARQUE: return createMarque();
			case PhishguardPackage.LISTE_MOTS: return createListeMots();
			case PhishguardPackage.REGLE: return createRegle();
			case PhishguardPackage.IMITATION_MARQUE: return createImitationMarque();
			case PhishguardPackage.AGE_DOMAINE: return createAgeDomaine();
			case PhishguardPackage.EXTENSION_SUSPECTE: return createExtensionSuspecte();
			case PhishguardPackage.MOTS_DANS_URL: return createMotsDansUrl();
			case PhishguardPackage.SANS_HTTPS: return createSansHttps();
			case PhishguardPackage.ADRESSE_IP: return createAdresseIP();
			case PhishguardPackage.LONGUEUR_URL: return createLongueurUrl();
			case PhishguardPackage.RACCOURCISSEUR: return createRaccourcisseur();
			case PhishguardPackage.LISTE_NOIRE: return createListeNoire();
			default:
				throw new IllegalArgumentException("The class '" + eClass.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object createFromString(EDataType eDataType, String initialValue) {
		switch (eDataType.getClassifierID()) {
			case PhishguardPackage.OPERATEUR:
				return createOperateurFromString(eDataType, initialValue);
			case PhishguardPackage.SEVERITE:
				return createSeveriteFromString(eDataType, initialValue);
			case PhishguardPackage.ACTION:
				return createActionFromString(eDataType, initialValue);
			case PhishguardPackage.SOURCE_LISTE:
				return createSourceListeFromString(eDataType, initialValue);
			default:
				throw new IllegalArgumentException("The datatype '" + eDataType.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String convertToString(EDataType eDataType, Object instanceValue) {
		switch (eDataType.getClassifierID()) {
			case PhishguardPackage.OPERATEUR:
				return convertOperateurToString(eDataType, instanceValue);
			case PhishguardPackage.SEVERITE:
				return convertSeveriteToString(eDataType, instanceValue);
			case PhishguardPackage.ACTION:
				return convertActionToString(eDataType, instanceValue);
			case PhishguardPackage.SOURCE_LISTE:
				return convertSourceListeToString(eDataType, instanceValue);
			default:
				throw new IllegalArgumentException("The datatype '" + eDataType.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public PolitiqueDetection createPolitiqueDetection() {
		PolitiqueDetectionImpl politiqueDetection = new PolitiqueDetectionImpl();
		return politiqueDetection;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Marque createMarque() {
		MarqueImpl marque = new MarqueImpl();
		return marque;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ListeMots createListeMots() {
		ListeMotsImpl listeMots = new ListeMotsImpl();
		return listeMots;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Regle createRegle() {
		RegleImpl regle = new RegleImpl();
		return regle;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ImitationMarque createImitationMarque() {
		ImitationMarqueImpl imitationMarque = new ImitationMarqueImpl();
		return imitationMarque;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public AgeDomaine createAgeDomaine() {
		AgeDomaineImpl ageDomaine = new AgeDomaineImpl();
		return ageDomaine;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ExtensionSuspecte createExtensionSuspecte() {
		ExtensionSuspecteImpl extensionSuspecte = new ExtensionSuspecteImpl();
		return extensionSuspecte;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public MotsDansUrl createMotsDansUrl() {
		MotsDansUrlImpl motsDansUrl = new MotsDansUrlImpl();
		return motsDansUrl;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public SansHttps createSansHttps() {
		SansHttpsImpl sansHttps = new SansHttpsImpl();
		return sansHttps;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public AdresseIP createAdresseIP() {
		AdresseIPImpl adresseIP = new AdresseIPImpl();
		return adresseIP;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public LongueurUrl createLongueurUrl() {
		LongueurUrlImpl longueurUrl = new LongueurUrlImpl();
		return longueurUrl;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Raccourcisseur createRaccourcisseur() {
		RaccourcisseurImpl raccourcisseur = new RaccourcisseurImpl();
		return raccourcisseur;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ListeNoire createListeNoire() {
		ListeNoireImpl listeNoire = new ListeNoireImpl();
		return listeNoire;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Operateur createOperateurFromString(EDataType eDataType, String initialValue) {
		Operateur result = Operateur.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertOperateurToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Severite createSeveriteFromString(EDataType eDataType, String initialValue) {
		Severite result = Severite.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertSeveriteToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Action createActionFromString(EDataType eDataType, String initialValue) {
		Action result = Action.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertActionToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public SourceListe createSourceListeFromString(EDataType eDataType, String initialValue) {
		SourceListe result = SourceListe.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertSourceListeToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public PhishguardPackage getPhishguardPackage() {
		return (PhishguardPackage)getEPackage();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @deprecated
	 * @generated
	 */
	@Deprecated
	public static PhishguardPackage getPackage() {
		return PhishguardPackage.eINSTANCE;
	}

} //PhishguardFactoryImpl
