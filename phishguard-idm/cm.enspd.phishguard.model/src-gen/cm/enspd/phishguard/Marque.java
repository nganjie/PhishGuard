/**
 */
package cm.enspd.phishguard;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Marque</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cm.enspd.phishguard.Marque#getName <em>Name</em>}</li>
 *   <li>{@link cm.enspd.phishguard.Marque#getLibelle <em>Libelle</em>}</li>
 *   <li>{@link cm.enspd.phishguard.Marque#getDomainesOfficiels <em>Domaines Officiels</em>}</li>
 * </ul>
 *
 * @see cm.enspd.phishguard.PhishguardPackage#getMarque()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='domainesValides'"
 * @generated
 */
public interface Marque extends EObject {
	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see cm.enspd.phishguard.PhishguardPackage#getMarque_Name()
	 * @model required="true"
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link cm.enspd.phishguard.Marque#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Libelle</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Libelle</em>' attribute.
	 * @see #setLibelle(String)
	 * @see cm.enspd.phishguard.PhishguardPackage#getMarque_Libelle()
	 * @model
	 * @generated
	 */
	String getLibelle();

	/**
	 * Sets the value of the '{@link cm.enspd.phishguard.Marque#getLibelle <em>Libelle</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Libelle</em>' attribute.
	 * @see #getLibelle()
	 * @generated
	 */
	void setLibelle(String value);

	/**
	 * Returns the value of the '<em><b>Domaines Officiels</b></em>' attribute list.
	 * The list contents are of type {@link java.lang.String}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Domaines Officiels</em>' attribute list.
	 * @see cm.enspd.phishguard.PhishguardPackage#getMarque_DomainesOfficiels()
	 * @model required="true"
	 * @generated
	 */
	EList<String> getDomainesOfficiels();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='domainesOfficiels-&gt;forAll(d | d.indexOf(\'.\') &gt; 1 and d.indexOf(\' \') = 0 and d = d.toLowerCase())'"
	 * @generated
	 */
	boolean domainesValides(DiagnosticChain diagnostics, Map<Object, Object> context);

} // Marque
