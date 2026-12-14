/**
 */
package cm.enspd.phishguard;

import org.eclipse.emf.ecore.EFactory;

/**
 * <!-- begin-user-doc -->
 * The <b>Factory</b> for the model.
 * It provides a create method for each non-abstract class of the model.
 * <!-- end-user-doc -->
 * @see cm.enspd.phishguard.PhishguardPackage
 * @generated
 */
public interface PhishguardFactory extends EFactory {
	/**
	 * The singleton instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	PhishguardFactory eINSTANCE = cm.enspd.phishguard.impl.PhishguardFactoryImpl.init();

	/**
	 * Returns a new object of class '<em>Politique Detection</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Politique Detection</em>'.
	 * @generated
	 */
	PolitiqueDetection createPolitiqueDetection();

	/**
	 * Returns a new object of class '<em>Marque</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Marque</em>'.
	 * @generated
	 */
	Marque createMarque();

	/**
	 * Returns a new object of class '<em>Liste Mots</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Liste Mots</em>'.
	 * @generated
	 */
	ListeMots createListeMots();

	/**
	 * Returns a new object of class '<em>Regle</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Regle</em>'.
	 * @generated
	 */
	Regle createRegle();

	/**
	 * Returns a new object of class '<em>Imitation Marque</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Imitation Marque</em>'.
	 * @generated
	 */
	ImitationMarque createImitationMarque();

	/**
	 * Returns a new object of class '<em>Age Domaine</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Age Domaine</em>'.
	 * @generated
	 */
	AgeDomaine createAgeDomaine();

	/**
	 * Returns a new object of class '<em>Extension Suspecte</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Extension Suspecte</em>'.
	 * @generated
	 */
	ExtensionSuspecte createExtensionSuspecte();

	/**
	 * Returns a new object of class '<em>Mots Dans Url</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Mots Dans Url</em>'.
	 * @generated
	 */
	MotsDansUrl createMotsDansUrl();

	/**
	 * Returns a new object of class '<em>Sans Https</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Sans Https</em>'.
	 * @generated
	 */
	SansHttps createSansHttps();

	/**
	 * Returns a new object of class '<em>Adresse IP</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Adresse IP</em>'.
	 * @generated
	 */
	AdresseIP createAdresseIP();

	/**
	 * Returns a new object of class '<em>Longueur Url</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Longueur Url</em>'.
	 * @generated
	 */
	LongueurUrl createLongueurUrl();

	/**
	 * Returns a new object of class '<em>Raccourcisseur</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Raccourcisseur</em>'.
	 * @generated
	 */
	Raccourcisseur createRaccourcisseur();

	/**
	 * Returns a new object of class '<em>Liste Noire</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Liste Noire</em>'.
	 * @generated
	 */
	ListeNoire createListeNoire();

	/**
	 * Returns the package supported by this factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the package supported by this factory.
	 * @generated
	 */
	PhishguardPackage getPhishguardPackage();

} //PhishguardFactory
