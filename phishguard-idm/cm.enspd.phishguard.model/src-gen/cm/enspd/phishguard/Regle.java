/**
 */
package cm.enspd.phishguard;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Regle</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cm.enspd.phishguard.Regle#getName <em>Name</em>}</li>
 *   <li>{@link cm.enspd.phishguard.Regle#getDescription <em>Description</em>}</li>
 *   <li>{@link cm.enspd.phishguard.Regle#isDesactivee <em>Desactivee</em>}</li>
 *   <li>{@link cm.enspd.phishguard.Regle#getOperateur <em>Operateur</em>}</li>
 *   <li>{@link cm.enspd.phishguard.Regle#getScore <em>Score</em>}</li>
 *   <li>{@link cm.enspd.phishguard.Regle#getSeverite <em>Severite</em>}</li>
 *   <li>{@link cm.enspd.phishguard.Regle#getAction <em>Action</em>}</li>
 *   <li>{@link cm.enspd.phishguard.Regle#getConditions <em>Conditions</em>}</li>
 * </ul>
 *
 * @see cm.enspd.phishguard.PhishguardPackage#getRegle()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='blocageReserveAuxMenacesGraves'"
 * @generated
 */
public interface Regle extends EObject {
	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see cm.enspd.phishguard.PhishguardPackage#getRegle_Name()
	 * @model required="true"
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link cm.enspd.phishguard.Regle#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Description</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Description</em>' attribute.
	 * @see #setDescription(String)
	 * @see cm.enspd.phishguard.PhishguardPackage#getRegle_Description()
	 * @model
	 * @generated
	 */
	String getDescription();

	/**
	 * Sets the value of the '{@link cm.enspd.phishguard.Regle#getDescription <em>Description</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Description</em>' attribute.
	 * @see #getDescription()
	 * @generated
	 */
	void setDescription(String value);

	/**
	 * Returns the value of the '<em><b>Desactivee</b></em>' attribute.
	 * The default value is <code>"false"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Desactivee</em>' attribute.
	 * @see #setDesactivee(boolean)
	 * @see cm.enspd.phishguard.PhishguardPackage#getRegle_Desactivee()
	 * @model default="false"
	 * @generated
	 */
	boolean isDesactivee();

	/**
	 * Sets the value of the '{@link cm.enspd.phishguard.Regle#isDesactivee <em>Desactivee</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Desactivee</em>' attribute.
	 * @see #isDesactivee()
	 * @generated
	 */
	void setDesactivee(boolean value);

	/**
	 * Returns the value of the '<em><b>Operateur</b></em>' attribute.
	 * The default value is <code>"ET"</code>.
	 * The literals are from the enumeration {@link cm.enspd.phishguard.Operateur}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Operateur</em>' attribute.
	 * @see cm.enspd.phishguard.Operateur
	 * @see #setOperateur(Operateur)
	 * @see cm.enspd.phishguard.PhishguardPackage#getRegle_Operateur()
	 * @model default="ET" required="true"
	 * @generated
	 */
	Operateur getOperateur();

	/**
	 * Sets the value of the '{@link cm.enspd.phishguard.Regle#getOperateur <em>Operateur</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Operateur</em>' attribute.
	 * @see cm.enspd.phishguard.Operateur
	 * @see #getOperateur()
	 * @generated
	 */
	void setOperateur(Operateur value);

	/**
	 * Returns the value of the '<em><b>Score</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Score</em>' attribute.
	 * @see #setScore(int)
	 * @see cm.enspd.phishguard.PhishguardPackage#getRegle_Score()
	 * @model required="true"
	 * @generated
	 */
	int getScore();

	/**
	 * Sets the value of the '{@link cm.enspd.phishguard.Regle#getScore <em>Score</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Score</em>' attribute.
	 * @see #getScore()
	 * @generated
	 */
	void setScore(int value);

	/**
	 * Returns the value of the '<em><b>Severite</b></em>' attribute.
	 * The literals are from the enumeration {@link cm.enspd.phishguard.Severite}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Severite</em>' attribute.
	 * @see cm.enspd.phishguard.Severite
	 * @see #setSeverite(Severite)
	 * @see cm.enspd.phishguard.PhishguardPackage#getRegle_Severite()
	 * @model required="true"
	 * @generated
	 */
	Severite getSeverite();

	/**
	 * Sets the value of the '{@link cm.enspd.phishguard.Regle#getSeverite <em>Severite</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Severite</em>' attribute.
	 * @see cm.enspd.phishguard.Severite
	 * @see #getSeverite()
	 * @generated
	 */
	void setSeverite(Severite value);

	/**
	 * Returns the value of the '<em><b>Action</b></em>' attribute.
	 * The literals are from the enumeration {@link cm.enspd.phishguard.Action}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Action</em>' attribute.
	 * @see cm.enspd.phishguard.Action
	 * @see #setAction(Action)
	 * @see cm.enspd.phishguard.PhishguardPackage#getRegle_Action()
	 * @model required="true"
	 * @generated
	 */
	Action getAction();

	/**
	 * Sets the value of the '{@link cm.enspd.phishguard.Regle#getAction <em>Action</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Action</em>' attribute.
	 * @see cm.enspd.phishguard.Action
	 * @see #getAction()
	 * @generated
	 */
	void setAction(Action value);

	/**
	 * Returns the value of the '<em><b>Conditions</b></em>' containment reference list.
	 * The list contents are of type {@link cm.enspd.phishguard.Condition}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Conditions</em>' containment reference list.
	 * @see cm.enspd.phishguard.PhishguardPackage#getRegle_Conditions()
	 * @model containment="true" required="true"
	 * @generated
	 */
	EList<Condition> getConditions();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='score &gt;= 1 and score &lt;= 100'"
	 * @generated
	 */
	boolean scoreValide(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='action = Action::BLOQUER implies (severite = Severite::ELEVEE or severite = Severite::CRITIQUE)'"
	 * @generated
	 */
	boolean blocageReserveAuxMenacesGraves(DiagnosticChain diagnostics, Map<Object, Object> context);

} // Regle
