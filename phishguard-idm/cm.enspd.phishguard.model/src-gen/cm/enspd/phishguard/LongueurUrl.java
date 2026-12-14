/**
 */
package cm.enspd.phishguard;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Longueur Url</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cm.enspd.phishguard.LongueurUrl#getMax <em>Max</em>}</li>
 * </ul>
 *
 * @see cm.enspd.phishguard.PhishguardPackage#getLongueurUrl()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='longueurPlausible'"
 * @generated
 */
public interface LongueurUrl extends Condition {
	/**
	 * Returns the value of the '<em><b>Max</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Max</em>' attribute.
	 * @see #setMax(int)
	 * @see cm.enspd.phishguard.PhishguardPackage#getLongueurUrl_Max()
	 * @model required="true"
	 * @generated
	 */
	int getMax();

	/**
	 * Sets the value of the '{@link cm.enspd.phishguard.LongueurUrl#getMax <em>Max</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Max</em>' attribute.
	 * @see #getMax()
	 * @generated
	 */
	void setMax(int value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='max &gt;= 30'"
	 * @generated
	 */
	boolean longueurPlausible(DiagnosticChain diagnostics, Map<Object, Object> context);

} // LongueurUrl
