/**
 */
package cm.enspd.phishguard;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Extension Suspecte</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cm.enspd.phishguard.ExtensionSuspecte#getExtensions <em>Extensions</em>}</li>
 * </ul>
 *
 * @see cm.enspd.phishguard.PhishguardPackage#getExtensionSuspecte()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='extensionsCommencentParPoint'"
 * @generated
 */
public interface ExtensionSuspecte extends Condition {
	/**
	 * Returns the value of the '<em><b>Extensions</b></em>' attribute list.
	 * The list contents are of type {@link java.lang.String}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Extensions</em>' attribute list.
	 * @see cm.enspd.phishguard.PhishguardPackage#getExtensionSuspecte_Extensions()
	 * @model required="true"
	 * @generated
	 */
	EList<String> getExtensions();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='extensions-&gt;forAll(e | e.startsWith(\'.\') and e.size() &gt;= 2)'"
	 * @generated
	 */
	boolean extensionsCommencentParPoint(DiagnosticChain diagnostics, Map<Object, Object> context);

} // ExtensionSuspecte
