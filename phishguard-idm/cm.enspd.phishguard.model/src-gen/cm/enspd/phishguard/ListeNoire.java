/**
 */
package cm.enspd.phishguard;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Liste Noire</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cm.enspd.phishguard.ListeNoire#getSource <em>Source</em>}</li>
 * </ul>
 *
 * @see cm.enspd.phishguard.PhishguardPackage#getListeNoire()
 * @model
 * @generated
 */
public interface ListeNoire extends Condition {
	/**
	 * Returns the value of the '<em><b>Source</b></em>' attribute.
	 * The literals are from the enumeration {@link cm.enspd.phishguard.SourceListe}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Source</em>' attribute.
	 * @see cm.enspd.phishguard.SourceListe
	 * @see #setSource(SourceListe)
	 * @see cm.enspd.phishguard.PhishguardPackage#getListeNoire_Source()
	 * @model required="true"
	 * @generated
	 */
	SourceListe getSource();

	/**
	 * Sets the value of the '{@link cm.enspd.phishguard.ListeNoire#getSource <em>Source</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Source</em>' attribute.
	 * @see cm.enspd.phishguard.SourceListe
	 * @see #getSource()
	 * @generated
	 */
	void setSource(SourceListe value);

} // ListeNoire
