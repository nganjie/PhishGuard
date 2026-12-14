/**
 */
package cm.enspd.phishguard;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Age Domaine</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cm.enspd.phishguard.AgeDomaine#getJoursMax <em>Jours Max</em>}</li>
 * </ul>
 *
 * @see cm.enspd.phishguard.PhishguardPackage#getAgeDomaine()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='joursPositifs'"
 * @generated
 */
public interface AgeDomaine extends Condition {
	/**
	 * Returns the value of the '<em><b>Jours Max</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Jours Max</em>' attribute.
	 * @see #setJoursMax(int)
	 * @see cm.enspd.phishguard.PhishguardPackage#getAgeDomaine_JoursMax()
	 * @model required="true"
	 * @generated
	 */
	int getJoursMax();

	/**
	 * Sets the value of the '{@link cm.enspd.phishguard.AgeDomaine#getJoursMax <em>Jours Max</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Jours Max</em>' attribute.
	 * @see #getJoursMax()
	 * @generated
	 */
	void setJoursMax(int value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='joursMax &gt; 0 and joursMax &lt;= 365'"
	 * @generated
	 */
	boolean joursPositifs(DiagnosticChain diagnostics, Map<Object, Object> context);

} // AgeDomaine
