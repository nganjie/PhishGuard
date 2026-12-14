/**
 */
package cm.enspd.phishguard;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Imitation Marque</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cm.enspd.phishguard.ImitationMarque#getMarque <em>Marque</em>}</li>
 *   <li>{@link cm.enspd.phishguard.ImitationMarque#getDistanceMax <em>Distance Max</em>}</li>
 * </ul>
 *
 * @see cm.enspd.phishguard.PhishguardPackage#getImitationMarque()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='distanceRaisonnable'"
 * @generated
 */
public interface ImitationMarque extends Condition {
	/**
	 * Returns the value of the '<em><b>Marque</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Marque</em>' reference.
	 * @see #setMarque(Marque)
	 * @see cm.enspd.phishguard.PhishguardPackage#getImitationMarque_Marque()
	 * @model required="true"
	 * @generated
	 */
	Marque getMarque();

	/**
	 * Sets the value of the '{@link cm.enspd.phishguard.ImitationMarque#getMarque <em>Marque</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Marque</em>' reference.
	 * @see #getMarque()
	 * @generated
	 */
	void setMarque(Marque value);

	/**
	 * Returns the value of the '<em><b>Distance Max</b></em>' attribute.
	 * The default value is <code>"2"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Distance Max</em>' attribute.
	 * @see #setDistanceMax(int)
	 * @see cm.enspd.phishguard.PhishguardPackage#getImitationMarque_DistanceMax()
	 * @model default="2" required="true"
	 * @generated
	 */
	int getDistanceMax();

	/**
	 * Sets the value of the '{@link cm.enspd.phishguard.ImitationMarque#getDistanceMax <em>Distance Max</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Distance Max</em>' attribute.
	 * @see #getDistanceMax()
	 * @generated
	 */
	void setDistanceMax(int value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='distanceMax &gt;= 1 and distanceMax &lt;= 3'"
	 * @generated
	 */
	boolean distanceRaisonnable(DiagnosticChain diagnostics, Map<Object, Object> context);

} // ImitationMarque
