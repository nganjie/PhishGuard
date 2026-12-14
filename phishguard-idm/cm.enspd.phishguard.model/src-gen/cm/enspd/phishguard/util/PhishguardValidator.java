/**
 */
package cm.enspd.phishguard.util;

import cm.enspd.phishguard.*;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.ResourceLocator;

import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.EObjectValidator;

/**
 * <!-- begin-user-doc -->
 * The <b>Validator</b> for the model.
 * <!-- end-user-doc -->
 * @see cm.enspd.phishguard.PhishguardPackage
 * @generated
 */
public class PhishguardValidator extends EObjectValidator {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final PhishguardValidator INSTANCE = new PhishguardValidator();

	/**
	 * A constant for the {@link org.eclipse.emf.common.util.Diagnostic#getSource() source} of diagnostic {@link org.eclipse.emf.common.util.Diagnostic#getCode() codes} from this package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.common.util.Diagnostic#getSource()
	 * @see org.eclipse.emf.common.util.Diagnostic#getCode()
	 * @generated
	 */
	public static final String DIAGNOSTIC_SOURCE = "cm.enspd.phishguard";

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Seuils Coherents' of 'Politique Detection'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int POLITIQUE_DETECTION__SEUILS_COHERENTS = 1;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Noms Marques Uniques' of 'Politique Detection'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int POLITIQUE_DETECTION__NOMS_MARQUES_UNIQUES = 2;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Noms Regles Uniques' of 'Politique Detection'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int POLITIQUE_DETECTION__NOMS_REGLES_UNIQUES = 3;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Domaines Valides' of 'Marque'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int MARQUE__DOMAINES_VALIDES = 4;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Mots Non Vides' of 'Liste Mots'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int LISTE_MOTS__MOTS_NON_VIDES = 5;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Score Valide' of 'Regle'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int REGLE__SCORE_VALIDE = 6;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Blocage Reserve Aux Menaces Graves' of 'Regle'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int REGLE__BLOCAGE_RESERVE_AUX_MENACES_GRAVES = 7;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Distance Raisonnable' of 'Imitation Marque'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int IMITATION_MARQUE__DISTANCE_RAISONNABLE = 8;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Jours Positifs' of 'Age Domaine'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int AGE_DOMAINE__JOURS_POSITIFS = 9;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Extensions Commencent Par Point' of 'Extension Suspecte'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int EXTENSION_SUSPECTE__EXTENSIONS_COMMENCENT_PAR_POINT = 10;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Longueur Plausible' of 'Longueur Url'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int LONGUEUR_URL__LONGUEUR_PLAUSIBLE = 11;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final int GENERATED_DIAGNOSTIC_CODE_COUNT = 11;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants in a derived class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final int DIAGNOSTIC_CODE_COUNT = GENERATED_DIAGNOSTIC_CODE_COUNT;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public PhishguardValidator() {
		super();
	}

	/**
	 * Returns the package of this validator switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EPackage getEPackage() {
	  return PhishguardPackage.eINSTANCE;
	}

	/**
	 * Calls <code>validateXXX</code> for the corresponding classifier of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected boolean validate(int classifierID, Object value, DiagnosticChain diagnostics, Map<Object, Object> context) {
		switch (classifierID) {
			case PhishguardPackage.POLITIQUE_DETECTION:
				return validatePolitiqueDetection((PolitiqueDetection)value, diagnostics, context);
			case PhishguardPackage.MARQUE:
				return validateMarque((Marque)value, diagnostics, context);
			case PhishguardPackage.LISTE_MOTS:
				return validateListeMots((ListeMots)value, diagnostics, context);
			case PhishguardPackage.REGLE:
				return validateRegle((Regle)value, diagnostics, context);
			case PhishguardPackage.CONDITION:
				return validateCondition((Condition)value, diagnostics, context);
			case PhishguardPackage.IMITATION_MARQUE:
				return validateImitationMarque((ImitationMarque)value, diagnostics, context);
			case PhishguardPackage.AGE_DOMAINE:
				return validateAgeDomaine((AgeDomaine)value, diagnostics, context);
			case PhishguardPackage.EXTENSION_SUSPECTE:
				return validateExtensionSuspecte((ExtensionSuspecte)value, diagnostics, context);
			case PhishguardPackage.MOTS_DANS_URL:
				return validateMotsDansUrl((MotsDansUrl)value, diagnostics, context);
			case PhishguardPackage.SANS_HTTPS:
				return validateSansHttps((SansHttps)value, diagnostics, context);
			case PhishguardPackage.ADRESSE_IP:
				return validateAdresseIP((AdresseIP)value, diagnostics, context);
			case PhishguardPackage.LONGUEUR_URL:
				return validateLongueurUrl((LongueurUrl)value, diagnostics, context);
			case PhishguardPackage.RACCOURCISSEUR:
				return validateRaccourcisseur((Raccourcisseur)value, diagnostics, context);
			case PhishguardPackage.LISTE_NOIRE:
				return validateListeNoire((ListeNoire)value, diagnostics, context);
			case PhishguardPackage.OPERATEUR:
				return validateOperateur((Operateur)value, diagnostics, context);
			case PhishguardPackage.SEVERITE:
				return validateSeverite((Severite)value, diagnostics, context);
			case PhishguardPackage.ACTION:
				return validateAction((Action)value, diagnostics, context);
			case PhishguardPackage.SOURCE_LISTE:
				return validateSourceListe((SourceListe)value, diagnostics, context);
			default:
				return true;
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validatePolitiqueDetection(PolitiqueDetection politiqueDetection, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(politiqueDetection, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(politiqueDetection, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(politiqueDetection, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(politiqueDetection, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(politiqueDetection, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(politiqueDetection, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(politiqueDetection, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(politiqueDetection, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(politiqueDetection, diagnostics, context);
		if (result || diagnostics != null) result &= validatePolitiqueDetection_nomsReglesUniques(politiqueDetection, diagnostics, context);
		if (result || diagnostics != null) result &= validatePolitiqueDetection_seuilsCoherents(politiqueDetection, diagnostics, context);
		if (result || diagnostics != null) result &= validatePolitiqueDetection_nomsMarquesUniques(politiqueDetection, diagnostics, context);
		return result;
	}

	/**
	 * Validates the nomsReglesUniques constraint of '<em>Politique Detection</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validatePolitiqueDetection_nomsReglesUniques(PolitiqueDetection politiqueDetection, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return politiqueDetection.nomsReglesUniques(diagnostics, context);
	}

	/**
	 * Validates the seuilsCoherents constraint of '<em>Politique Detection</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validatePolitiqueDetection_seuilsCoherents(PolitiqueDetection politiqueDetection, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return politiqueDetection.seuilsCoherents(diagnostics, context);
	}

	/**
	 * Validates the nomsMarquesUniques constraint of '<em>Politique Detection</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validatePolitiqueDetection_nomsMarquesUniques(PolitiqueDetection politiqueDetection, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return politiqueDetection.nomsMarquesUniques(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMarque(Marque marque, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(marque, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(marque, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(marque, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(marque, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(marque, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(marque, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(marque, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(marque, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(marque, diagnostics, context);
		if (result || diagnostics != null) result &= validateMarque_domainesValides(marque, diagnostics, context);
		return result;
	}

	/**
	 * Validates the domainesValides constraint of '<em>Marque</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMarque_domainesValides(Marque marque, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return marque.domainesValides(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateListeMots(ListeMots listeMots, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(listeMots, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(listeMots, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(listeMots, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(listeMots, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(listeMots, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(listeMots, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(listeMots, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(listeMots, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(listeMots, diagnostics, context);
		if (result || diagnostics != null) result &= validateListeMots_motsNonVides(listeMots, diagnostics, context);
		return result;
	}

	/**
	 * Validates the motsNonVides constraint of '<em>Liste Mots</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateListeMots_motsNonVides(ListeMots listeMots, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return listeMots.motsNonVides(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateRegle(Regle regle, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(regle, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(regle, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(regle, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(regle, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(regle, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(regle, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(regle, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(regle, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(regle, diagnostics, context);
		if (result || diagnostics != null) result &= validateRegle_blocageReserveAuxMenacesGraves(regle, diagnostics, context);
		if (result || diagnostics != null) result &= validateRegle_scoreValide(regle, diagnostics, context);
		return result;
	}

	/**
	 * Validates the blocageReserveAuxMenacesGraves constraint of '<em>Regle</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateRegle_blocageReserveAuxMenacesGraves(Regle regle, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return regle.blocageReserveAuxMenacesGraves(diagnostics, context);
	}

	/**
	 * Validates the scoreValide constraint of '<em>Regle</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateRegle_scoreValide(Regle regle, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return regle.scoreValide(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCondition(Condition condition, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(condition, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateImitationMarque(ImitationMarque imitationMarque, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(imitationMarque, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(imitationMarque, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(imitationMarque, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(imitationMarque, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(imitationMarque, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(imitationMarque, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(imitationMarque, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(imitationMarque, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(imitationMarque, diagnostics, context);
		if (result || diagnostics != null) result &= validateImitationMarque_distanceRaisonnable(imitationMarque, diagnostics, context);
		return result;
	}

	/**
	 * Validates the distanceRaisonnable constraint of '<em>Imitation Marque</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateImitationMarque_distanceRaisonnable(ImitationMarque imitationMarque, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return imitationMarque.distanceRaisonnable(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateAgeDomaine(AgeDomaine ageDomaine, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(ageDomaine, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(ageDomaine, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(ageDomaine, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(ageDomaine, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(ageDomaine, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(ageDomaine, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(ageDomaine, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(ageDomaine, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(ageDomaine, diagnostics, context);
		if (result || diagnostics != null) result &= validateAgeDomaine_joursPositifs(ageDomaine, diagnostics, context);
		return result;
	}

	/**
	 * Validates the joursPositifs constraint of '<em>Age Domaine</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateAgeDomaine_joursPositifs(AgeDomaine ageDomaine, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return ageDomaine.joursPositifs(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateExtensionSuspecte(ExtensionSuspecte extensionSuspecte, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(extensionSuspecte, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(extensionSuspecte, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(extensionSuspecte, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(extensionSuspecte, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(extensionSuspecte, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(extensionSuspecte, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(extensionSuspecte, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(extensionSuspecte, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(extensionSuspecte, diagnostics, context);
		if (result || diagnostics != null) result &= validateExtensionSuspecte_extensionsCommencentParPoint(extensionSuspecte, diagnostics, context);
		return result;
	}

	/**
	 * Validates the extensionsCommencentParPoint constraint of '<em>Extension Suspecte</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateExtensionSuspecte_extensionsCommencentParPoint(ExtensionSuspecte extensionSuspecte, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return extensionSuspecte.extensionsCommencentParPoint(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMotsDansUrl(MotsDansUrl motsDansUrl, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(motsDansUrl, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSansHttps(SansHttps sansHttps, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(sansHttps, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateAdresseIP(AdresseIP adresseIP, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(adresseIP, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateLongueurUrl(LongueurUrl longueurUrl, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(longueurUrl, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(longueurUrl, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(longueurUrl, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(longueurUrl, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(longueurUrl, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(longueurUrl, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(longueurUrl, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(longueurUrl, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(longueurUrl, diagnostics, context);
		if (result || diagnostics != null) result &= validateLongueurUrl_longueurPlausible(longueurUrl, diagnostics, context);
		return result;
	}

	/**
	 * Validates the longueurPlausible constraint of '<em>Longueur Url</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateLongueurUrl_longueurPlausible(LongueurUrl longueurUrl, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return longueurUrl.longueurPlausible(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateRaccourcisseur(Raccourcisseur raccourcisseur, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(raccourcisseur, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateListeNoire(ListeNoire listeNoire, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(listeNoire, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateOperateur(Operateur operateur, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSeverite(Severite severite, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateAction(Action action, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSourceListe(SourceListe sourceListe, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return true;
	}

	/**
	 * Returns the resource locator that will be used to fetch messages for this validator's diagnostics.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResourceLocator getResourceLocator() {
		// TODO
		// Specialize this to return a resource locator for messages specific to this validator.
		// Ensure that you remove @generated or mark it @generated NOT
		return super.getResourceLocator();
	}

} //PhishguardValidator
