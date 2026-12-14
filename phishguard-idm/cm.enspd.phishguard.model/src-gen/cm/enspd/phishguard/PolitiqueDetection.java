/**
 */
package cm.enspd.phishguard;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Politique Detection</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cm.enspd.phishguard.PolitiqueDetection#getName <em>Name</em>}</li>
 *   <li>{@link cm.enspd.phishguard.PolitiqueDetection#getSeuilSuspect <em>Seuil Suspect</em>}</li>
 *   <li>{@link cm.enspd.phishguard.PolitiqueDetection#getSeuilDangereux <em>Seuil Dangereux</em>}</li>
 *   <li>{@link cm.enspd.phishguard.PolitiqueDetection#getMarques <em>Marques</em>}</li>
 *   <li>{@link cm.enspd.phishguard.PolitiqueDetection#getListes <em>Listes</em>}</li>
 *   <li>{@link cm.enspd.phishguard.PolitiqueDetection#getRegles <em>Regles</em>}</li>
 * </ul>
 *
 * @see cm.enspd.phishguard.PhishguardPackage#getPolitiqueDetection()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='nomsReglesUniques'"
 * @generated
 */
public interface PolitiqueDetection extends EObject {
	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see cm.enspd.phishguard.PhishguardPackage#getPolitiqueDetection_Name()
	 * @model required="true"
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link cm.enspd.phishguard.PolitiqueDetection#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Seuil Suspect</b></em>' attribute.
	 * The default value is <code>"40"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Seuil Suspect</em>' attribute.
	 * @see #setSeuilSuspect(int)
	 * @see cm.enspd.phishguard.PhishguardPackage#getPolitiqueDetection_SeuilSuspect()
	 * @model default="40" required="true"
	 * @generated
	 */
	int getSeuilSuspect();

	/**
	 * Sets the value of the '{@link cm.enspd.phishguard.PolitiqueDetection#getSeuilSuspect <em>Seuil Suspect</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Seuil Suspect</em>' attribute.
	 * @see #getSeuilSuspect()
	 * @generated
	 */
	void setSeuilSuspect(int value);

	/**
	 * Returns the value of the '<em><b>Seuil Dangereux</b></em>' attribute.
	 * The default value is <code>"70"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Seuil Dangereux</em>' attribute.
	 * @see #setSeuilDangereux(int)
	 * @see cm.enspd.phishguard.PhishguardPackage#getPolitiqueDetection_SeuilDangereux()
	 * @model default="70" required="true"
	 * @generated
	 */
	int getSeuilDangereux();

	/**
	 * Sets the value of the '{@link cm.enspd.phishguard.PolitiqueDetection#getSeuilDangereux <em>Seuil Dangereux</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Seuil Dangereux</em>' attribute.
	 * @see #getSeuilDangereux()
	 * @generated
	 */
	void setSeuilDangereux(int value);

	/**
	 * Returns the value of the '<em><b>Marques</b></em>' containment reference list.
	 * The list contents are of type {@link cm.enspd.phishguard.Marque}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Marques</em>' containment reference list.
	 * @see cm.enspd.phishguard.PhishguardPackage#getPolitiqueDetection_Marques()
	 * @model containment="true"
	 * @generated
	 */
	EList<Marque> getMarques();

	/**
	 * Returns the value of the '<em><b>Listes</b></em>' containment reference list.
	 * The list contents are of type {@link cm.enspd.phishguard.ListeMots}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Listes</em>' containment reference list.
	 * @see cm.enspd.phishguard.PhishguardPackage#getPolitiqueDetection_Listes()
	 * @model containment="true"
	 * @generated
	 */
	EList<ListeMots> getListes();

	/**
	 * Returns the value of the '<em><b>Regles</b></em>' containment reference list.
	 * The list contents are of type {@link cm.enspd.phishguard.Regle}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Regles</em>' containment reference list.
	 * @see cm.enspd.phishguard.PhishguardPackage#getPolitiqueDetection_Regles()
	 * @model containment="true" required="true"
	 * @generated
	 */
	EList<Regle> getRegles();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='seuilSuspect &gt; 0 and seuilSuspect &lt; seuilDangereux and seuilDangereux &lt;= 100'"
	 * @generated
	 */
	boolean seuilsCoherents(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='marques-&gt;isUnique(name)'"
	 * @generated
	 */
	boolean nomsMarquesUniques(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='regles-&gt;isUnique(name)'"
	 * @generated
	 */
	boolean nomsReglesUniques(DiagnosticChain diagnostics, Map<Object, Object> context);

} // PolitiqueDetection
