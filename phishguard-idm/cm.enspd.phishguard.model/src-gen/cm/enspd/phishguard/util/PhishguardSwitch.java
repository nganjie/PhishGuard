/**
 */
package cm.enspd.phishguard.util;

import cm.enspd.phishguard.*;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.Switch;

/**
 * <!-- begin-user-doc -->
 * The <b>Switch</b> for the model's inheritance hierarchy.
 * It supports the call {@link #doSwitch(EObject) doSwitch(object)}
 * to invoke the <code>caseXXX</code> method for each class of the model,
 * starting with the actual class of the object
 * and proceeding up the inheritance hierarchy
 * until a non-null result is returned,
 * which is the result of the switch.
 * <!-- end-user-doc -->
 * @see cm.enspd.phishguard.PhishguardPackage
 * @generated
 */
public class PhishguardSwitch<T> extends Switch<T> {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static PhishguardPackage modelPackage;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public PhishguardSwitch() {
		if (modelPackage == null) {
			modelPackage = PhishguardPackage.eINSTANCE;
		}
	}

	/**
	 * Checks whether this is a switch for the given package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param ePackage the package in question.
	 * @return whether this is a switch for the given package.
	 * @generated
	 */
	@Override
	protected boolean isSwitchFor(EPackage ePackage) {
		return ePackage == modelPackage;
	}

	/**
	 * Calls <code>caseXXX</code> for each class of the model until one returns a non null result; it yields that result.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the first non-null result returned by a <code>caseXXX</code> call.
	 * @generated
	 */
	@Override
	protected T doSwitch(int classifierID, EObject theEObject) {
		switch (classifierID) {
			case PhishguardPackage.POLITIQUE_DETECTION: {
				PolitiqueDetection politiqueDetection = (PolitiqueDetection)theEObject;
				T result = casePolitiqueDetection(politiqueDetection);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PhishguardPackage.MARQUE: {
				Marque marque = (Marque)theEObject;
				T result = caseMarque(marque);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PhishguardPackage.LISTE_MOTS: {
				ListeMots listeMots = (ListeMots)theEObject;
				T result = caseListeMots(listeMots);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PhishguardPackage.REGLE: {
				Regle regle = (Regle)theEObject;
				T result = caseRegle(regle);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PhishguardPackage.CONDITION: {
				Condition condition = (Condition)theEObject;
				T result = caseCondition(condition);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PhishguardPackage.IMITATION_MARQUE: {
				ImitationMarque imitationMarque = (ImitationMarque)theEObject;
				T result = caseImitationMarque(imitationMarque);
				if (result == null) result = caseCondition(imitationMarque);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PhishguardPackage.AGE_DOMAINE: {
				AgeDomaine ageDomaine = (AgeDomaine)theEObject;
				T result = caseAgeDomaine(ageDomaine);
				if (result == null) result = caseCondition(ageDomaine);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PhishguardPackage.EXTENSION_SUSPECTE: {
				ExtensionSuspecte extensionSuspecte = (ExtensionSuspecte)theEObject;
				T result = caseExtensionSuspecte(extensionSuspecte);
				if (result == null) result = caseCondition(extensionSuspecte);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PhishguardPackage.MOTS_DANS_URL: {
				MotsDansUrl motsDansUrl = (MotsDansUrl)theEObject;
				T result = caseMotsDansUrl(motsDansUrl);
				if (result == null) result = caseCondition(motsDansUrl);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PhishguardPackage.SANS_HTTPS: {
				SansHttps sansHttps = (SansHttps)theEObject;
				T result = caseSansHttps(sansHttps);
				if (result == null) result = caseCondition(sansHttps);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PhishguardPackage.ADRESSE_IP: {
				AdresseIP adresseIP = (AdresseIP)theEObject;
				T result = caseAdresseIP(adresseIP);
				if (result == null) result = caseCondition(adresseIP);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PhishguardPackage.LONGUEUR_URL: {
				LongueurUrl longueurUrl = (LongueurUrl)theEObject;
				T result = caseLongueurUrl(longueurUrl);
				if (result == null) result = caseCondition(longueurUrl);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PhishguardPackage.RACCOURCISSEUR: {
				Raccourcisseur raccourcisseur = (Raccourcisseur)theEObject;
				T result = caseRaccourcisseur(raccourcisseur);
				if (result == null) result = caseCondition(raccourcisseur);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PhishguardPackage.LISTE_NOIRE: {
				ListeNoire listeNoire = (ListeNoire)theEObject;
				T result = caseListeNoire(listeNoire);
				if (result == null) result = caseCondition(listeNoire);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			default: return defaultCase(theEObject);
		}
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Politique Detection</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Politique Detection</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T casePolitiqueDetection(PolitiqueDetection object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Marque</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Marque</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseMarque(Marque object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Liste Mots</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Liste Mots</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseListeMots(ListeMots object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Regle</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Regle</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseRegle(Regle object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Condition</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Condition</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseCondition(Condition object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Imitation Marque</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Imitation Marque</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseImitationMarque(ImitationMarque object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Age Domaine</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Age Domaine</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAgeDomaine(AgeDomaine object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Extension Suspecte</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Extension Suspecte</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseExtensionSuspecte(ExtensionSuspecte object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Mots Dans Url</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Mots Dans Url</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseMotsDansUrl(MotsDansUrl object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Sans Https</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Sans Https</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSansHttps(SansHttps object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Adresse IP</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Adresse IP</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAdresseIP(AdresseIP object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Longueur Url</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Longueur Url</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseLongueurUrl(LongueurUrl object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Raccourcisseur</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Raccourcisseur</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseRaccourcisseur(Raccourcisseur object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Liste Noire</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Liste Noire</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseListeNoire(ListeNoire object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>EObject</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch, but this is the last case anyway.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>EObject</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject)
	 * @generated
	 */
	@Override
	public T defaultCase(EObject object) {
		return null;
	}

} //PhishguardSwitch
