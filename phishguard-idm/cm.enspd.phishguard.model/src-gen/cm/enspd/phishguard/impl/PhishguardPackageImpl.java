/**
 */
package cm.enspd.phishguard.impl;

import cm.enspd.phishguard.Action;
import cm.enspd.phishguard.AdresseIP;
import cm.enspd.phishguard.AgeDomaine;
import cm.enspd.phishguard.Condition;
import cm.enspd.phishguard.ExtensionSuspecte;
import cm.enspd.phishguard.ImitationMarque;
import cm.enspd.phishguard.ListeMots;
import cm.enspd.phishguard.ListeNoire;
import cm.enspd.phishguard.LongueurUrl;
import cm.enspd.phishguard.Marque;
import cm.enspd.phishguard.MotsDansUrl;
import cm.enspd.phishguard.Operateur;
import cm.enspd.phishguard.PhishguardFactory;
import cm.enspd.phishguard.PhishguardPackage;
import cm.enspd.phishguard.PolitiqueDetection;
import cm.enspd.phishguard.Raccourcisseur;
import cm.enspd.phishguard.Regle;
import cm.enspd.phishguard.SansHttps;
import cm.enspd.phishguard.Severite;
import cm.enspd.phishguard.SourceListe;

import cm.enspd.phishguard.util.PhishguardValidator;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EGenericType;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EValidator;

import org.eclipse.emf.ecore.impl.EPackageImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class PhishguardPackageImpl extends EPackageImpl implements PhishguardPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass politiqueDetectionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass marqueEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass listeMotsEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass regleEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass conditionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass imitationMarqueEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass ageDomaineEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass extensionSuspecteEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass motsDansUrlEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass sansHttpsEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass adresseIPEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass longueurUrlEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass raccourcisseurEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass listeNoireEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum operateurEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum severiteEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum actionEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum sourceListeEEnum = null;

	/**
	 * Creates an instance of the model <b>Package</b>, registered with
	 * {@link org.eclipse.emf.ecore.EPackage.Registry EPackage.Registry} by the package
	 * package URI value.
	 * <p>Note: the correct way to create the package is via the static
	 * factory method {@link #init init()}, which also performs
	 * initialization of the package, or returns the registered package,
	 * if one already exists.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.ecore.EPackage.Registry
	 * @see cm.enspd.phishguard.PhishguardPackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private PhishguardPackageImpl() {
		super(eNS_URI, PhishguardFactory.eINSTANCE);
	}
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static boolean isInited = false;

	/**
	 * Creates, registers, and initializes the <b>Package</b> for this model, and for any others upon which it depends.
	 *
	 * <p>This method is used to initialize {@link PhishguardPackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static PhishguardPackage init() {
		if (isInited) return (PhishguardPackage)EPackage.Registry.INSTANCE.getEPackage(PhishguardPackage.eNS_URI);

		// Obtain or create and register package
		Object registeredPhishguardPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		PhishguardPackageImpl thePhishguardPackage = registeredPhishguardPackage instanceof PhishguardPackageImpl ? (PhishguardPackageImpl)registeredPhishguardPackage : new PhishguardPackageImpl();

		isInited = true;

		// Create package meta-data objects
		thePhishguardPackage.createPackageContents();

		// Initialize created meta-data
		thePhishguardPackage.initializePackageContents();

		// Register package validator
		EValidator.Registry.INSTANCE.put
			(thePhishguardPackage,
			 new EValidator.Descriptor() {
				 @Override
				 public EValidator getEValidator() {
					 return PhishguardValidator.INSTANCE;
				 }
			 });

		// Mark meta-data to indicate it can't be changed
		thePhishguardPackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(PhishguardPackage.eNS_URI, thePhishguardPackage);
		return thePhishguardPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getPolitiqueDetection() {
		return politiqueDetectionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getPolitiqueDetection_Name() {
		return (EAttribute)politiqueDetectionEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getPolitiqueDetection_SeuilSuspect() {
		return (EAttribute)politiqueDetectionEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getPolitiqueDetection_SeuilDangereux() {
		return (EAttribute)politiqueDetectionEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getPolitiqueDetection_Marques() {
		return (EReference)politiqueDetectionEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getPolitiqueDetection_Listes() {
		return (EReference)politiqueDetectionEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getPolitiqueDetection_Regles() {
		return (EReference)politiqueDetectionEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getPolitiqueDetection__SeuilsCoherents__DiagnosticChain_Map() {
		return politiqueDetectionEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getPolitiqueDetection__NomsMarquesUniques__DiagnosticChain_Map() {
		return politiqueDetectionEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getPolitiqueDetection__NomsReglesUniques__DiagnosticChain_Map() {
		return politiqueDetectionEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getMarque() {
		return marqueEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMarque_Name() {
		return (EAttribute)marqueEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMarque_Libelle() {
		return (EAttribute)marqueEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMarque_DomainesOfficiels() {
		return (EAttribute)marqueEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getMarque__DomainesValides__DiagnosticChain_Map() {
		return marqueEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getListeMots() {
		return listeMotsEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getListeMots_Name() {
		return (EAttribute)listeMotsEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getListeMots_Mots() {
		return (EAttribute)listeMotsEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getListeMots__MotsNonVides__DiagnosticChain_Map() {
		return listeMotsEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getRegle() {
		return regleEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRegle_Name() {
		return (EAttribute)regleEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRegle_Description() {
		return (EAttribute)regleEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRegle_Desactivee() {
		return (EAttribute)regleEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRegle_Operateur() {
		return (EAttribute)regleEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRegle_Score() {
		return (EAttribute)regleEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRegle_Severite() {
		return (EAttribute)regleEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRegle_Action() {
		return (EAttribute)regleEClass.getEStructuralFeatures().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getRegle_Conditions() {
		return (EReference)regleEClass.getEStructuralFeatures().get(7);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getRegle__ScoreValide__DiagnosticChain_Map() {
		return regleEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getRegle__BlocageReserveAuxMenacesGraves__DiagnosticChain_Map() {
		return regleEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getCondition() {
		return conditionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getImitationMarque() {
		return imitationMarqueEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getImitationMarque_Marque() {
		return (EReference)imitationMarqueEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getImitationMarque_DistanceMax() {
		return (EAttribute)imitationMarqueEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getImitationMarque__DistanceRaisonnable__DiagnosticChain_Map() {
		return imitationMarqueEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getAgeDomaine() {
		return ageDomaineEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getAgeDomaine_JoursMax() {
		return (EAttribute)ageDomaineEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getAgeDomaine__JoursPositifs__DiagnosticChain_Map() {
		return ageDomaineEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getExtensionSuspecte() {
		return extensionSuspecteEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getExtensionSuspecte_Extensions() {
		return (EAttribute)extensionSuspecteEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getExtensionSuspecte__ExtensionsCommencentParPoint__DiagnosticChain_Map() {
		return extensionSuspecteEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getMotsDansUrl() {
		return motsDansUrlEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getMotsDansUrl_Liste() {
		return (EReference)motsDansUrlEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getSansHttps() {
		return sansHttpsEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getAdresseIP() {
		return adresseIPEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getLongueurUrl() {
		return longueurUrlEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getLongueurUrl_Max() {
		return (EAttribute)longueurUrlEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getLongueurUrl__LongueurPlausible__DiagnosticChain_Map() {
		return longueurUrlEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getRaccourcisseur() {
		return raccourcisseurEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getListeNoire() {
		return listeNoireEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getListeNoire_Source() {
		return (EAttribute)listeNoireEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getOperateur() {
		return operateurEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getSeverite() {
		return severiteEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getAction() {
		return actionEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getSourceListe() {
		return sourceListeEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public PhishguardFactory getPhishguardFactory() {
		return (PhishguardFactory)getEFactoryInstance();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isCreated = false;

	/**
	 * Creates the meta-model objects for the package.  This method is
	 * guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void createPackageContents() {
		if (isCreated) return;
		isCreated = true;

		// Create classes and their features
		politiqueDetectionEClass = createEClass(POLITIQUE_DETECTION);
		createEAttribute(politiqueDetectionEClass, POLITIQUE_DETECTION__NAME);
		createEAttribute(politiqueDetectionEClass, POLITIQUE_DETECTION__SEUIL_SUSPECT);
		createEAttribute(politiqueDetectionEClass, POLITIQUE_DETECTION__SEUIL_DANGEREUX);
		createEReference(politiqueDetectionEClass, POLITIQUE_DETECTION__MARQUES);
		createEReference(politiqueDetectionEClass, POLITIQUE_DETECTION__LISTES);
		createEReference(politiqueDetectionEClass, POLITIQUE_DETECTION__REGLES);
		createEOperation(politiqueDetectionEClass, POLITIQUE_DETECTION___SEUILS_COHERENTS__DIAGNOSTICCHAIN_MAP);
		createEOperation(politiqueDetectionEClass, POLITIQUE_DETECTION___NOMS_MARQUES_UNIQUES__DIAGNOSTICCHAIN_MAP);
		createEOperation(politiqueDetectionEClass, POLITIQUE_DETECTION___NOMS_REGLES_UNIQUES__DIAGNOSTICCHAIN_MAP);

		marqueEClass = createEClass(MARQUE);
		createEAttribute(marqueEClass, MARQUE__NAME);
		createEAttribute(marqueEClass, MARQUE__LIBELLE);
		createEAttribute(marqueEClass, MARQUE__DOMAINES_OFFICIELS);
		createEOperation(marqueEClass, MARQUE___DOMAINES_VALIDES__DIAGNOSTICCHAIN_MAP);

		listeMotsEClass = createEClass(LISTE_MOTS);
		createEAttribute(listeMotsEClass, LISTE_MOTS__NAME);
		createEAttribute(listeMotsEClass, LISTE_MOTS__MOTS);
		createEOperation(listeMotsEClass, LISTE_MOTS___MOTS_NON_VIDES__DIAGNOSTICCHAIN_MAP);

		regleEClass = createEClass(REGLE);
		createEAttribute(regleEClass, REGLE__NAME);
		createEAttribute(regleEClass, REGLE__DESCRIPTION);
		createEAttribute(regleEClass, REGLE__DESACTIVEE);
		createEAttribute(regleEClass, REGLE__OPERATEUR);
		createEAttribute(regleEClass, REGLE__SCORE);
		createEAttribute(regleEClass, REGLE__SEVERITE);
		createEAttribute(regleEClass, REGLE__ACTION);
		createEReference(regleEClass, REGLE__CONDITIONS);
		createEOperation(regleEClass, REGLE___SCORE_VALIDE__DIAGNOSTICCHAIN_MAP);
		createEOperation(regleEClass, REGLE___BLOCAGE_RESERVE_AUX_MENACES_GRAVES__DIAGNOSTICCHAIN_MAP);

		conditionEClass = createEClass(CONDITION);

		imitationMarqueEClass = createEClass(IMITATION_MARQUE);
		createEReference(imitationMarqueEClass, IMITATION_MARQUE__MARQUE);
		createEAttribute(imitationMarqueEClass, IMITATION_MARQUE__DISTANCE_MAX);
		createEOperation(imitationMarqueEClass, IMITATION_MARQUE___DISTANCE_RAISONNABLE__DIAGNOSTICCHAIN_MAP);

		ageDomaineEClass = createEClass(AGE_DOMAINE);
		createEAttribute(ageDomaineEClass, AGE_DOMAINE__JOURS_MAX);
		createEOperation(ageDomaineEClass, AGE_DOMAINE___JOURS_POSITIFS__DIAGNOSTICCHAIN_MAP);

		extensionSuspecteEClass = createEClass(EXTENSION_SUSPECTE);
		createEAttribute(extensionSuspecteEClass, EXTENSION_SUSPECTE__EXTENSIONS);
		createEOperation(extensionSuspecteEClass, EXTENSION_SUSPECTE___EXTENSIONS_COMMENCENT_PAR_POINT__DIAGNOSTICCHAIN_MAP);

		motsDansUrlEClass = createEClass(MOTS_DANS_URL);
		createEReference(motsDansUrlEClass, MOTS_DANS_URL__LISTE);

		sansHttpsEClass = createEClass(SANS_HTTPS);

		adresseIPEClass = createEClass(ADRESSE_IP);

		longueurUrlEClass = createEClass(LONGUEUR_URL);
		createEAttribute(longueurUrlEClass, LONGUEUR_URL__MAX);
		createEOperation(longueurUrlEClass, LONGUEUR_URL___LONGUEUR_PLAUSIBLE__DIAGNOSTICCHAIN_MAP);

		raccourcisseurEClass = createEClass(RACCOURCISSEUR);

		listeNoireEClass = createEClass(LISTE_NOIRE);
		createEAttribute(listeNoireEClass, LISTE_NOIRE__SOURCE);

		// Create enums
		operateurEEnum = createEEnum(OPERATEUR);
		severiteEEnum = createEEnum(SEVERITE);
		actionEEnum = createEEnum(ACTION);
		sourceListeEEnum = createEEnum(SOURCE_LISTE);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isInitialized = false;

	/**
	 * Complete the initialization of the package and its meta-model.  This
	 * method is guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void initializePackageContents() {
		if (isInitialized) return;
		isInitialized = true;

		// Initialize package
		setName(eNAME);
		setNsPrefix(eNS_PREFIX);
		setNsURI(eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		imitationMarqueEClass.getESuperTypes().add(this.getCondition());
		ageDomaineEClass.getESuperTypes().add(this.getCondition());
		extensionSuspecteEClass.getESuperTypes().add(this.getCondition());
		motsDansUrlEClass.getESuperTypes().add(this.getCondition());
		sansHttpsEClass.getESuperTypes().add(this.getCondition());
		adresseIPEClass.getESuperTypes().add(this.getCondition());
		longueurUrlEClass.getESuperTypes().add(this.getCondition());
		raccourcisseurEClass.getESuperTypes().add(this.getCondition());
		listeNoireEClass.getESuperTypes().add(this.getCondition());

		// Initialize classes, features, and operations; add parameters
		initEClass(politiqueDetectionEClass, PolitiqueDetection.class, "PolitiqueDetection", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getPolitiqueDetection_Name(), ecorePackage.getEString(), "name", null, 1, 1, PolitiqueDetection.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getPolitiqueDetection_SeuilSuspect(), ecorePackage.getEInt(), "seuilSuspect", "40", 1, 1, PolitiqueDetection.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getPolitiqueDetection_SeuilDangereux(), ecorePackage.getEInt(), "seuilDangereux", "70", 1, 1, PolitiqueDetection.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPolitiqueDetection_Marques(), this.getMarque(), null, "marques", null, 0, -1, PolitiqueDetection.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPolitiqueDetection_Listes(), this.getListeMots(), null, "listes", null, 0, -1, PolitiqueDetection.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPolitiqueDetection_Regles(), this.getRegle(), null, "regles", null, 1, -1, PolitiqueDetection.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		EOperation op = initEOperation(getPolitiqueDetection__SeuilsCoherents__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "seuilsCoherents", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		EGenericType g1 = createEGenericType(ecorePackage.getEMap());
		EGenericType g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getPolitiqueDetection__NomsMarquesUniques__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "nomsMarquesUniques", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getPolitiqueDetection__NomsReglesUniques__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "nomsReglesUniques", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(marqueEClass, Marque.class, "Marque", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getMarque_Name(), ecorePackage.getEString(), "name", null, 1, 1, Marque.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMarque_Libelle(), ecorePackage.getEString(), "libelle", null, 0, 1, Marque.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMarque_DomainesOfficiels(), ecorePackage.getEString(), "domainesOfficiels", null, 1, -1, Marque.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getMarque__DomainesValides__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "domainesValides", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(listeMotsEClass, ListeMots.class, "ListeMots", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getListeMots_Name(), ecorePackage.getEString(), "name", null, 1, 1, ListeMots.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getListeMots_Mots(), ecorePackage.getEString(), "mots", null, 1, -1, ListeMots.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getListeMots__MotsNonVides__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "motsNonVides", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(regleEClass, Regle.class, "Regle", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getRegle_Name(), ecorePackage.getEString(), "name", null, 1, 1, Regle.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getRegle_Description(), ecorePackage.getEString(), "description", null, 0, 1, Regle.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getRegle_Desactivee(), ecorePackage.getEBoolean(), "desactivee", "false", 0, 1, Regle.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getRegle_Operateur(), this.getOperateur(), "operateur", "ET", 1, 1, Regle.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getRegle_Score(), ecorePackage.getEInt(), "score", null, 1, 1, Regle.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getRegle_Severite(), this.getSeverite(), "severite", null, 1, 1, Regle.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getRegle_Action(), this.getAction(), "action", null, 1, 1, Regle.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getRegle_Conditions(), this.getCondition(), null, "conditions", null, 1, -1, Regle.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getRegle__ScoreValide__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "scoreValide", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getRegle__BlocageReserveAuxMenacesGraves__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "blocageReserveAuxMenacesGraves", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(conditionEClass, Condition.class, "Condition", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(imitationMarqueEClass, ImitationMarque.class, "ImitationMarque", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getImitationMarque_Marque(), this.getMarque(), null, "marque", null, 1, 1, ImitationMarque.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getImitationMarque_DistanceMax(), ecorePackage.getEInt(), "distanceMax", "2", 1, 1, ImitationMarque.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getImitationMarque__DistanceRaisonnable__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "distanceRaisonnable", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(ageDomaineEClass, AgeDomaine.class, "AgeDomaine", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getAgeDomaine_JoursMax(), ecorePackage.getEInt(), "joursMax", null, 1, 1, AgeDomaine.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getAgeDomaine__JoursPositifs__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "joursPositifs", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(extensionSuspecteEClass, ExtensionSuspecte.class, "ExtensionSuspecte", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getExtensionSuspecte_Extensions(), ecorePackage.getEString(), "extensions", null, 1, -1, ExtensionSuspecte.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getExtensionSuspecte__ExtensionsCommencentParPoint__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "extensionsCommencentParPoint", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(motsDansUrlEClass, MotsDansUrl.class, "MotsDansUrl", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getMotsDansUrl_Liste(), this.getListeMots(), null, "liste", null, 1, 1, MotsDansUrl.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(sansHttpsEClass, SansHttps.class, "SansHttps", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(adresseIPEClass, AdresseIP.class, "AdresseIP", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(longueurUrlEClass, LongueurUrl.class, "LongueurUrl", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getLongueurUrl_Max(), ecorePackage.getEInt(), "max", null, 1, 1, LongueurUrl.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getLongueurUrl__LongueurPlausible__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "longueurPlausible", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(raccourcisseurEClass, Raccourcisseur.class, "Raccourcisseur", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(listeNoireEClass, ListeNoire.class, "ListeNoire", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getListeNoire_Source(), this.getSourceListe(), "source", null, 1, 1, ListeNoire.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		// Initialize enums and add enum literals
		initEEnum(operateurEEnum, Operateur.class, "Operateur");
		addEEnumLiteral(operateurEEnum, Operateur.ET);
		addEEnumLiteral(operateurEEnum, Operateur.OU);

		initEEnum(severiteEEnum, Severite.class, "Severite");
		addEEnumLiteral(severiteEEnum, Severite.FAIBLE);
		addEEnumLiteral(severiteEEnum, Severite.MOYENNE);
		addEEnumLiteral(severiteEEnum, Severite.ELEVEE);
		addEEnumLiteral(severiteEEnum, Severite.CRITIQUE);

		initEEnum(actionEEnum, Action.class, "Action");
		addEEnumLiteral(actionEEnum, Action.JOURNALISER);
		addEEnumLiteral(actionEEnum, Action.ALERTER);
		addEEnumLiteral(actionEEnum, Action.BLOQUER);

		initEEnum(sourceListeEEnum, SourceListe.class, "SourceListe");
		addEEnumLiteral(sourceListeEEnum, SourceListe.PHISHTANK);
		addEEnumLiteral(sourceListeEEnum, SourceListe.OPENPHISH);
		addEEnumLiteral(sourceListeEEnum, SourceListe.URLHAUS);
		addEEnumLiteral(sourceListeEEnum, SourceListe.INTERNE);

		// Create resource
		createResource(eNS_URI);

		// Create annotations
		// http://www.eclipse.org/emf/2002/Ecore
		createEcoreAnnotations();
		// http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot
		createPivotAnnotations();
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/emf/2002/Ecore</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createEcoreAnnotations() {
		String source = "http://www.eclipse.org/emf/2002/Ecore";
		addAnnotation
		  (this,
		   source,
		   new String[] {
		   });
		addAnnotation
		  (politiqueDetectionEClass,
		   source,
		   new String[] {
			   "constraints", "nomsReglesUniques"
		   });
		addAnnotation
		  (marqueEClass,
		   source,
		   new String[] {
			   "constraints", "domainesValides"
		   });
		addAnnotation
		  (listeMotsEClass,
		   source,
		   new String[] {
			   "constraints", "motsNonVides"
		   });
		addAnnotation
		  (regleEClass,
		   source,
		   new String[] {
			   "constraints", "blocageReserveAuxMenacesGraves"
		   });
		addAnnotation
		  (imitationMarqueEClass,
		   source,
		   new String[] {
			   "constraints", "distanceRaisonnable"
		   });
		addAnnotation
		  (ageDomaineEClass,
		   source,
		   new String[] {
			   "constraints", "joursPositifs"
		   });
		addAnnotation
		  (extensionSuspecteEClass,
		   source,
		   new String[] {
			   "constraints", "extensionsCommencentParPoint"
		   });
		addAnnotation
		  (longueurUrlEClass,
		   source,
		   new String[] {
			   "constraints", "longueurPlausible"
		   });
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createPivotAnnotations() {
		String source = "http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot";
		addAnnotation
		  (getPolitiqueDetection__SeuilsCoherents__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "seuilSuspect > 0 and seuilSuspect < seuilDangereux and seuilDangereux <= 100"
		   });
		addAnnotation
		  (getPolitiqueDetection__NomsMarquesUniques__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "marques->isUnique(name)"
		   });
		addAnnotation
		  (getPolitiqueDetection__NomsReglesUniques__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "regles->isUnique(name)"
		   });
		addAnnotation
		  (getMarque__DomainesValides__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "domainesOfficiels->forAll(d | d.indexOf(\'.\') > 1 and d.indexOf(\' \') = 0 and d = d.toLowerCase())"
		   });
		addAnnotation
		  (getListeMots__MotsNonVides__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "mots->forAll(m | m.size() >= 3)"
		   });
		addAnnotation
		  (getRegle__ScoreValide__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "score >= 1 and score <= 100"
		   });
		addAnnotation
		  (getRegle__BlocageReserveAuxMenacesGraves__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "action = Action::BLOQUER implies (severite = Severite::ELEVEE or severite = Severite::CRITIQUE)"
		   });
		addAnnotation
		  (getImitationMarque__DistanceRaisonnable__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "distanceMax >= 1 and distanceMax <= 3"
		   });
		addAnnotation
		  (getAgeDomaine__JoursPositifs__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "joursMax > 0 and joursMax <= 365"
		   });
		addAnnotation
		  (getExtensionSuspecte__ExtensionsCommencentParPoint__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "extensions->forAll(e | e.startsWith(\'.\') and e.size() >= 2)"
		   });
		addAnnotation
		  (getLongueurUrl__LongueurPlausible__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "max >= 30"
		   });
	}

} //PhishguardPackageImpl
