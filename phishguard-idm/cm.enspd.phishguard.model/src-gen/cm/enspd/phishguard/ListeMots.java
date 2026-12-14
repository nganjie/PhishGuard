/**
 */
package cm.enspd.phishguard;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Liste Mots</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cm.enspd.phishguard.ListeMots#getName <em>Name</em>}</li>
 *   <li>{@link cm.enspd.phishguard.ListeMots#getMots <em>Mots</em>}</li>
 * </ul>
 *
 * @see cm.enspd.phishguard.PhishguardPackage#getListeMots()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='motsNonVides'"
 * @generated
 */
public interface ListeMots extends EObject {
	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see cm.enspd.phishguard.PhishguardPackage#getListeMots_Name()
	 * @model required="true"
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link cm.enspd.phishguard.ListeMots#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Mots</b></em>' attribute list.
	 * The list contents are of type {@link java.lang.String}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Mots</em>' attribute list.
	 * @see cm.enspd.phishguard.PhishguardPackage#getListeMots_Mots()
	 * @model required="true"
	 * @generated
	 */
	EList<String> getMots();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='mots-&gt;forAll(m | m.size() &gt;= 3)'"
	 * @generated
	 */
	boolean motsNonVides(DiagnosticChain diagnostics, Map<Object, Object> context);

} // ListeMots
