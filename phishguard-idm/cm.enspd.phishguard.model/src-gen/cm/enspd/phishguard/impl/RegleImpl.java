/**
 */
package cm.enspd.phishguard.impl;

import cm.enspd.phishguard.Action;
import cm.enspd.phishguard.Condition;
import cm.enspd.phishguard.Operateur;
import cm.enspd.phishguard.PhishguardPackage;
import cm.enspd.phishguard.PhishguardTables;
import cm.enspd.phishguard.Regle;
import cm.enspd.phishguard.Severite;

import java.lang.reflect.InvocationTargetException;

import java.util.Collection;
import java.util.Map;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

import org.eclipse.ocl.pivot.evaluation.Executor;

import org.eclipse.ocl.pivot.ids.EnumerationLiteralId;
import org.eclipse.ocl.pivot.ids.TypeId;

import org.eclipse.ocl.pivot.library.oclany.OclComparableGreaterThanEqualOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanEqualOperation;

import org.eclipse.ocl.pivot.library.string.CGStringGetSeverityOperation;
import org.eclipse.ocl.pivot.library.string.CGStringLogDiagnosticOperation;

import org.eclipse.ocl.pivot.utilities.ClassUtil;
import org.eclipse.ocl.pivot.utilities.PivotUtil;
import org.eclipse.ocl.pivot.utilities.ValueUtil;

import org.eclipse.ocl.pivot.values.IntegerValue;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Regle</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link cm.enspd.phishguard.impl.RegleImpl#getName <em>Name</em>}</li>
 *   <li>{@link cm.enspd.phishguard.impl.RegleImpl#getDescription <em>Description</em>}</li>
 *   <li>{@link cm.enspd.phishguard.impl.RegleImpl#isDesactivee <em>Desactivee</em>}</li>
 *   <li>{@link cm.enspd.phishguard.impl.RegleImpl#getOperateur <em>Operateur</em>}</li>
 *   <li>{@link cm.enspd.phishguard.impl.RegleImpl#getScore <em>Score</em>}</li>
 *   <li>{@link cm.enspd.phishguard.impl.RegleImpl#getSeverite <em>Severite</em>}</li>
 *   <li>{@link cm.enspd.phishguard.impl.RegleImpl#getAction <em>Action</em>}</li>
 *   <li>{@link cm.enspd.phishguard.impl.RegleImpl#getConditions <em>Conditions</em>}</li>
 * </ul>
 *
 * @generated
 */
public class RegleImpl extends MinimalEObjectImpl.Container implements Regle {
	/**
	 * The default value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected static final String NAME_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected String name = NAME_EDEFAULT;

	/**
	 * The default value of the '{@link #getDescription() <em>Description</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDescription()
	 * @generated
	 * @ordered
	 */
	protected static final String DESCRIPTION_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getDescription() <em>Description</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDescription()
	 * @generated
	 * @ordered
	 */
	protected String description = DESCRIPTION_EDEFAULT;

	/**
	 * The default value of the '{@link #isDesactivee() <em>Desactivee</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isDesactivee()
	 * @generated
	 * @ordered
	 */
	protected static final boolean DESACTIVEE_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isDesactivee() <em>Desactivee</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isDesactivee()
	 * @generated
	 * @ordered
	 */
	protected boolean desactivee = DESACTIVEE_EDEFAULT;

	/**
	 * The default value of the '{@link #getOperateur() <em>Operateur</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOperateur()
	 * @generated
	 * @ordered
	 */
	protected static final Operateur OPERATEUR_EDEFAULT = Operateur.ET;

	/**
	 * The cached value of the '{@link #getOperateur() <em>Operateur</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOperateur()
	 * @generated
	 * @ordered
	 */
	protected Operateur operateur = OPERATEUR_EDEFAULT;

	/**
	 * The default value of the '{@link #getScore() <em>Score</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getScore()
	 * @generated
	 * @ordered
	 */
	protected static final int SCORE_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getScore() <em>Score</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getScore()
	 * @generated
	 * @ordered
	 */
	protected int score = SCORE_EDEFAULT;

	/**
	 * The default value of the '{@link #getSeverite() <em>Severite</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSeverite()
	 * @generated
	 * @ordered
	 */
	protected static final Severite SEVERITE_EDEFAULT = Severite.FAIBLE;

	/**
	 * The cached value of the '{@link #getSeverite() <em>Severite</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSeverite()
	 * @generated
	 * @ordered
	 */
	protected Severite severite = SEVERITE_EDEFAULT;

	/**
	 * The default value of the '{@link #getAction() <em>Action</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAction()
	 * @generated
	 * @ordered
	 */
	protected static final Action ACTION_EDEFAULT = Action.JOURNALISER;

	/**
	 * The cached value of the '{@link #getAction() <em>Action</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAction()
	 * @generated
	 * @ordered
	 */
	protected Action action = ACTION_EDEFAULT;

	/**
	 * The cached value of the '{@link #getConditions() <em>Conditions</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getConditions()
	 * @generated
	 * @ordered
	 */
	protected EList<Condition> conditions;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected RegleImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return PhishguardPackage.Literals.REGLE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getName() {
		return name;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setName(String newName) {
		String oldName = name;
		name = newName;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PhishguardPackage.REGLE__NAME, oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getDescription() {
		return description;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDescription(String newDescription) {
		String oldDescription = description;
		description = newDescription;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PhishguardPackage.REGLE__DESCRIPTION, oldDescription, description));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isDesactivee() {
		return desactivee;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDesactivee(boolean newDesactivee) {
		boolean oldDesactivee = desactivee;
		desactivee = newDesactivee;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PhishguardPackage.REGLE__DESACTIVEE, oldDesactivee, desactivee));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Operateur getOperateur() {
		return operateur;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setOperateur(Operateur newOperateur) {
		Operateur oldOperateur = operateur;
		operateur = newOperateur == null ? OPERATEUR_EDEFAULT : newOperateur;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PhishguardPackage.REGLE__OPERATEUR, oldOperateur, operateur));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getScore() {
		return score;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setScore(int newScore) {
		int oldScore = score;
		score = newScore;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PhishguardPackage.REGLE__SCORE, oldScore, score));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Severite getSeverite() {
		return severite;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSeverite(Severite newSeverite) {
		Severite oldSeverite = severite;
		severite = newSeverite == null ? SEVERITE_EDEFAULT : newSeverite;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PhishguardPackage.REGLE__SEVERITE, oldSeverite, severite));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Action getAction() {
		return action;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setAction(Action newAction) {
		Action oldAction = action;
		action = newAction == null ? ACTION_EDEFAULT : newAction;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PhishguardPackage.REGLE__ACTION, oldAction, action));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Condition> getConditions() {
		if (conditions == null) {
			conditions = new EObjectContainmentEList<Condition>(Condition.class, this, PhishguardPackage.REGLE__CONDITIONS);
		}
		return conditions;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean scoreValide(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Regle::scoreValide";
		try {
			/**
			 *
			 * inv scoreValide:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[?] = score >= 1 and score <= 100
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, PhishguardPackage.Literals.REGLE___SCORE_VALIDE__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, PhishguardTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_0;
			if (le) {
				local_0 = true;
			}
			else {
				final /*@NonInvalid*/ int score_0 = this.getScore();
				final /*@NonInvalid*/ IntegerValue BOXED_score_0 = ValueUtil.integerValueOf(score_0);
				final /*@NonInvalid*/ boolean ge = OclComparableGreaterThanEqualOperation.INSTANCE.evaluate(executor, BOXED_score_0, PhishguardTables.INT_1).booleanValue();
				final /*@NonInvalid*/ Boolean result;
				if (!ge) {
					result = ValueUtil.FALSE_VALUE;
				}
				else {
					final /*@NonInvalid*/ boolean le_0 = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, BOXED_score_0, PhishguardTables.INT_100).booleanValue();
					if (!le_0) {
						result = ValueUtil.FALSE_VALUE;
					}
					else {
						result = ValueUtil.TRUE_VALUE;
					}
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object)null, diagnostics, context, (Object)null, severity_0, result, PhishguardTables.INT_0).booleanValue();
				local_0 = logDiagnostic;
			}
			return local_0;
		}
		catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean blocageReserveAuxMenacesGraves(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Regle::blocageReserveAuxMenacesGraves";
		try {
			/**
			 *
			 * inv blocageReserveAuxMenacesGraves:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[?] = action = Action::BLOQUER implies severite = Severite::ELEVEE or severite = Severite::CRITIQUE
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, PhishguardPackage.Literals.REGLE___BLOCAGE_RESERVE_AUX_MENACES_GRAVES__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, PhishguardTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_0;
			if (le) {
				local_0 = true;
			}
			else {
				/*@Caught*/ Object CAUGHT_result;
				try {
					final /*@NonInvalid*/ Severite severite_0 = this.getSeverite();
					final /*@NonInvalid*/ EnumerationLiteralId BOXED_severite_0 = PhishguardTables.ENUMid_Severite.getEnumerationLiteralId(ClassUtil.nonNullState(severite_0.getName()));
					final /*@NonInvalid*/ Action action = this.getAction();
					final /*@NonInvalid*/ EnumerationLiteralId BOXED_action = PhishguardTables.ENUMid_Action.getEnumerationLiteralId(ClassUtil.nonNullState(action.getName()));
					final /*@NonInvalid*/ boolean eq = BOXED_action == PhishguardTables.ELITid_BLOQUER;
					final /*@Thrown*/ Boolean result;
					if (!eq) {
						result = ValueUtil.TRUE_VALUE;
					}
					else {
						final /*@NonInvalid*/ boolean eq_0 = BOXED_severite_0 == PhishguardTables.ELITid_ELEVEE;
						final /*@NonInvalid*/ Boolean or;
						if (eq_0) {
							or = ValueUtil.TRUE_VALUE;
						}
						else {
							final /*@NonInvalid*/ boolean eq_1 = BOXED_severite_0 == PhishguardTables.ELITid_CRITIQUE;
							if (eq_1) {
								or = ValueUtil.TRUE_VALUE;
							}
							else {
								or = ValueUtil.FALSE_VALUE;
							}
						}
						if (or == ValueUtil.TRUE_VALUE) {
							result = ValueUtil.TRUE_VALUE;
						}
						else {
							if (or == null) {
								result = null;
							}
							else {
								result = ValueUtil.FALSE_VALUE;
							}
						}
					}
					CAUGHT_result = result;
				}
				catch (Exception e) {
					CAUGHT_result = ValueUtil.createInvalidValue(e);
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object)null, diagnostics, context, (Object)null, severity_0, CAUGHT_result, PhishguardTables.INT_0).booleanValue();
				local_0 = logDiagnostic;
			}
			return local_0;
		}
		catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case PhishguardPackage.REGLE__CONDITIONS:
				return ((InternalEList<?>)getConditions()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case PhishguardPackage.REGLE__NAME:
				return getName();
			case PhishguardPackage.REGLE__DESCRIPTION:
				return getDescription();
			case PhishguardPackage.REGLE__DESACTIVEE:
				return isDesactivee();
			case PhishguardPackage.REGLE__OPERATEUR:
				return getOperateur();
			case PhishguardPackage.REGLE__SCORE:
				return getScore();
			case PhishguardPackage.REGLE__SEVERITE:
				return getSeverite();
			case PhishguardPackage.REGLE__ACTION:
				return getAction();
			case PhishguardPackage.REGLE__CONDITIONS:
				return getConditions();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case PhishguardPackage.REGLE__NAME:
				setName((String)newValue);
				return;
			case PhishguardPackage.REGLE__DESCRIPTION:
				setDescription((String)newValue);
				return;
			case PhishguardPackage.REGLE__DESACTIVEE:
				setDesactivee((Boolean)newValue);
				return;
			case PhishguardPackage.REGLE__OPERATEUR:
				setOperateur((Operateur)newValue);
				return;
			case PhishguardPackage.REGLE__SCORE:
				setScore((Integer)newValue);
				return;
			case PhishguardPackage.REGLE__SEVERITE:
				setSeverite((Severite)newValue);
				return;
			case PhishguardPackage.REGLE__ACTION:
				setAction((Action)newValue);
				return;
			case PhishguardPackage.REGLE__CONDITIONS:
				getConditions().clear();
				getConditions().addAll((Collection<? extends Condition>)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case PhishguardPackage.REGLE__NAME:
				setName(NAME_EDEFAULT);
				return;
			case PhishguardPackage.REGLE__DESCRIPTION:
				setDescription(DESCRIPTION_EDEFAULT);
				return;
			case PhishguardPackage.REGLE__DESACTIVEE:
				setDesactivee(DESACTIVEE_EDEFAULT);
				return;
			case PhishguardPackage.REGLE__OPERATEUR:
				setOperateur(OPERATEUR_EDEFAULT);
				return;
			case PhishguardPackage.REGLE__SCORE:
				setScore(SCORE_EDEFAULT);
				return;
			case PhishguardPackage.REGLE__SEVERITE:
				setSeverite(SEVERITE_EDEFAULT);
				return;
			case PhishguardPackage.REGLE__ACTION:
				setAction(ACTION_EDEFAULT);
				return;
			case PhishguardPackage.REGLE__CONDITIONS:
				getConditions().clear();
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case PhishguardPackage.REGLE__NAME:
				return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
			case PhishguardPackage.REGLE__DESCRIPTION:
				return DESCRIPTION_EDEFAULT == null ? description != null : !DESCRIPTION_EDEFAULT.equals(description);
			case PhishguardPackage.REGLE__DESACTIVEE:
				return desactivee != DESACTIVEE_EDEFAULT;
			case PhishguardPackage.REGLE__OPERATEUR:
				return operateur != OPERATEUR_EDEFAULT;
			case PhishguardPackage.REGLE__SCORE:
				return score != SCORE_EDEFAULT;
			case PhishguardPackage.REGLE__SEVERITE:
				return severite != SEVERITE_EDEFAULT;
			case PhishguardPackage.REGLE__ACTION:
				return action != ACTION_EDEFAULT;
			case PhishguardPackage.REGLE__CONDITIONS:
				return conditions != null && !conditions.isEmpty();
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	@SuppressWarnings("unchecked")
	public Object eInvoke(int operationID, EList<?> arguments) throws InvocationTargetException {
		switch (operationID) {
			case PhishguardPackage.REGLE___SCORE_VALIDE__DIAGNOSTICCHAIN_MAP:
				return scoreValide((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case PhishguardPackage.REGLE___BLOCAGE_RESERVE_AUX_MENACES_GRAVES__DIAGNOSTICCHAIN_MAP:
				return blocageReserveAuxMenacesGraves((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
		}
		return super.eInvoke(operationID, arguments);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy()) return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (name: ");
		result.append(name);
		result.append(", description: ");
		result.append(description);
		result.append(", desactivee: ");
		result.append(desactivee);
		result.append(", operateur: ");
		result.append(operateur);
		result.append(", score: ");
		result.append(score);
		result.append(", severite: ");
		result.append(severite);
		result.append(", action: ");
		result.append(action);
		result.append(')');
		return result.toString();
	}

} //RegleImpl
