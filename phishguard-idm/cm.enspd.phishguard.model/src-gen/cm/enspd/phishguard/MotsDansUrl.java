/**
 */
package cm.enspd.phishguard;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Mots Dans Url</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cm.enspd.phishguard.MotsDansUrl#getListe <em>Liste</em>}</li>
 * </ul>
 *
 * @see cm.enspd.phishguard.PhishguardPackage#getMotsDansUrl()
 * @model
 * @generated
 */
public interface MotsDansUrl extends Condition {
	/**
	 * Returns the value of the '<em><b>Liste</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Liste</em>' reference.
	 * @see #setListe(ListeMots)
	 * @see cm.enspd.phishguard.PhishguardPackage#getMotsDansUrl_Liste()
	 * @model required="true"
	 * @generated
	 */
	ListeMots getListe();

	/**
	 * Sets the value of the '{@link cm.enspd.phishguard.MotsDansUrl#getListe <em>Liste</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Liste</em>' reference.
	 * @see #getListe()
	 * @generated
	 */
	void setListe(ListeMots value);

} // MotsDansUrl
