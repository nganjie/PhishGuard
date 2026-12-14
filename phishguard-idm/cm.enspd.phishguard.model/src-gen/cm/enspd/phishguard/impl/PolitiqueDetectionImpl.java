/**
 */
package cm.enspd.phishguard.impl;

import cm.enspd.phishguard.ListeMots;
import cm.enspd.phishguard.Marque;
import cm.enspd.phishguard.PhishguardPackage;
import cm.enspd.phishguard.PhishguardTables;
import cm.enspd.phishguard.PolitiqueDetection;
import cm.enspd.phishguard.Regle;

import java.lang.reflect.InvocationTargetException;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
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

import org.eclipse.ocl.pivot.ids.IdResolver;
import org.eclipse.ocl.pivot.ids.TypeId;

import org.eclipse.ocl.pivot.library.oclany.OclComparableGreaterThanOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanEqualOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanOperation;

import org.eclipse.ocl.pivot.library.string.CGStringGetSeverityOperation;
import org.eclipse.ocl.pivot.library.string.CGStringLogDiagnosticOperation;

import org.eclipse.ocl.pivot.utilities.PivotUtil;
import org.eclipse.ocl.pivot.utilities.ValueUtil;

import org.eclipse.ocl.pivot.values.IntegerValue;
import org.eclipse.ocl.pivot.values.OrderedSetValue;

import org.eclipse.ocl.pivot.values.SetValue.Accumulator;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Politique Detection</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link cm.enspd.phishguard.impl.PolitiqueDetectionImpl#getName <em>Name</em>}</li>
 *   <li>{@link cm.enspd.phishguard.impl.PolitiqueDetectionImpl#getSeuilSuspect <em>Seuil Suspect</em>}</li>
 *   <li>{@link cm.enspd.phishguard.impl.PolitiqueDetectionImpl#getSeuilDangereux <em>Seuil Dangereux</em>}</li>
 *   <li>{@link cm.enspd.phishguard.impl.PolitiqueDetectionImpl#getMarques <em>Marques</em>}</li>
 *   <li>{@link cm.enspd.phishguard.impl.PolitiqueDetectionImpl#getListes <em>Listes</em>}</li>
 *   <li>{@link cm.enspd.phishguard.impl.PolitiqueDetectionImpl#getRegles <em>Regles</em>}</li>
 * </ul>
 *
 * @generated
 */
public class PolitiqueDetectionImpl extends MinimalEObjectImpl.Container implements PolitiqueDetection {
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
	 * The default value of the '{@link #getSeuilSuspect() <em>Seuil Suspect</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSeuilSuspect()
	 * @generated
	 * @ordered
	 */
	protected static final int SEUIL_SUSPECT_EDEFAULT = 40;

	/**
	 * The cached value of the '{@link #getSeuilSuspect() <em>Seuil Suspect</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSeuilSuspect()
	 * @generated
	 * @ordered
	 */
	protected int seuilSuspect = SEUIL_SUSPECT_EDEFAULT;

	/**
	 * The default value of the '{@link #getSeuilDangereux() <em>Seuil Dangereux</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSeuilDangereux()
	 * @generated
	 * @ordered
	 */
	protected static final int SEUIL_DANGEREUX_EDEFAULT = 70;

	/**
	 * The cached value of the '{@link #getSeuilDangereux() <em>Seuil Dangereux</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSeuilDangereux()
	 * @generated
	 * @ordered
	 */
	protected int seuilDangereux = SEUIL_DANGEREUX_EDEFAULT;

	/**
	 * The cached value of the '{@link #getMarques() <em>Marques</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMarques()
	 * @generated
	 * @ordered
	 */
	protected EList<Marque> marques;

	/**
	 * The cached value of the '{@link #getListes() <em>Listes</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getListes()
	 * @generated
	 * @ordered
	 */
	protected EList<ListeMots> listes;

	/**
	 * The cached value of the '{@link #getRegles() <em>Regles</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRegles()
	 * @generated
	 * @ordered
	 */
	protected EList<Regle> regles;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected PolitiqueDetectionImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return PhishguardPackage.Literals.POLITIQUE_DETECTION;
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
			eNotify(new ENotificationImpl(this, Notification.SET, PhishguardPackage.POLITIQUE_DETECTION__NAME, oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getSeuilSuspect() {
		return seuilSuspect;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSeuilSuspect(int newSeuilSuspect) {
		int oldSeuilSuspect = seuilSuspect;
		seuilSuspect = newSeuilSuspect;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PhishguardPackage.POLITIQUE_DETECTION__SEUIL_SUSPECT, oldSeuilSuspect, seuilSuspect));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getSeuilDangereux() {
		return seuilDangereux;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSeuilDangereux(int newSeuilDangereux) {
		int oldSeuilDangereux = seuilDangereux;
		seuilDangereux = newSeuilDangereux;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PhishguardPackage.POLITIQUE_DETECTION__SEUIL_DANGEREUX, oldSeuilDangereux, seuilDangereux));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Marque> getMarques() {
		if (marques == null) {
			marques = new EObjectContainmentEList<Marque>(Marque.class, this, PhishguardPackage.POLITIQUE_DETECTION__MARQUES);
		}
		return marques;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<ListeMots> getListes() {
		if (listes == null) {
			listes = new EObjectContainmentEList<ListeMots>(ListeMots.class, this, PhishguardPackage.POLITIQUE_DETECTION__LISTES);
		}
		return listes;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Regle> getRegles() {
		if (regles == null) {
			regles = new EObjectContainmentEList<Regle>(Regle.class, this, PhishguardPackage.POLITIQUE_DETECTION__REGLES);
		}
		return regles;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean seuilsCoherents(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "PolitiqueDetection::seuilsCoherents";
		try {
			/**
			 *
			 * inv seuilsCoherents:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[?] = seuilSuspect > 0 and seuilSuspect < seuilDangereux and seuilDangereux <= 100
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, PhishguardPackage.Literals.POLITIQUE_DETECTION___SEUILS_COHERENTS__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, PhishguardTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_0;
			if (le) {
				local_0 = true;
			}
			else {
				/*@Caught*/ Object CAUGHT_result;
				try {
					final /*@NonInvalid*/ int seuilDangereux_0 = this.getSeuilDangereux();
					final /*@NonInvalid*/ int seuilSuspect_0 = this.getSeuilSuspect();
					final /*@NonInvalid*/ IntegerValue BOXED_seuilDangereux_0 = ValueUtil.integerValueOf(seuilDangereux_0);
					final /*@NonInvalid*/ IntegerValue BOXED_seuilSuspect_0 = ValueUtil.integerValueOf(seuilSuspect_0);
					final /*@NonInvalid*/ boolean gt = OclComparableGreaterThanOperation.INSTANCE.evaluate(executor, BOXED_seuilSuspect_0, PhishguardTables.INT_0).booleanValue();
					final /*@NonInvalid*/ Boolean and;
					if (!gt) {
						and = ValueUtil.FALSE_VALUE;
					}
					else {
						final /*@NonInvalid*/ boolean lt = OclComparableLessThanOperation.INSTANCE.evaluate(executor, BOXED_seuilSuspect_0, BOXED_seuilDangereux_0).booleanValue();
						if (!lt) {
							and = ValueUtil.FALSE_VALUE;
						}
						else {
							and = ValueUtil.TRUE_VALUE;
						}
					}
					final /*@Thrown*/ Boolean result;
					if (and == ValueUtil.FALSE_VALUE) {
						result = ValueUtil.FALSE_VALUE;
					}
					else {
						final /*@NonInvalid*/ boolean le_0 = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, BOXED_seuilDangereux_0, PhishguardTables.INT_100).booleanValue();
						if (!le_0) {
							result = ValueUtil.FALSE_VALUE;
						}
						else {
							if (and == null) {
								result = null;
							}
							else {
								result = ValueUtil.TRUE_VALUE;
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
	public boolean nomsMarquesUniques(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "PolitiqueDetection::nomsMarquesUniques";
		try {
			/**
			 *
			 * inv nomsMarquesUniques:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = marques->isUnique(name)
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, PhishguardPackage.Literals.POLITIQUE_DETECTION___NOMS_MARQUES_UNIQUES__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, PhishguardTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_0;
			if (le) {
				local_0 = true;
			}
			else {
				final /*@NonInvalid*/ List<Marque> marques = this.getMarques();
				final /*@NonInvalid*/ OrderedSetValue BOXED_marques = idResolver.createOrderedSetOfAll(PhishguardTables.ORD_CLSSid_Marque, marques);
				/*@Thrown*/ Accumulator accumulator = ValueUtil.createSetAccumulatorValue(PhishguardTables.ORD_CLSSid_Marque);
				Iterator<Object> ITERATOR__1 = BOXED_marques.iterator();
				/*@NonInvalid*/ boolean result;
				while (true) {
					if (!ITERATOR__1.hasNext()) {
						result = true;
						break;
					}
					/*@NonInvalid*/ Marque _1 = (Marque)ITERATOR__1.next();
					/**
					 * name
					 */
					final /*@NonInvalid*/ String name = _1.getName();
					//
					if (accumulator.includes(name) == ValueUtil.TRUE_VALUE) {
						result = false;
						break;			// Abort after second find
					}
					else {
						accumulator.add(name);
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
	public boolean nomsReglesUniques(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "PolitiqueDetection::nomsReglesUniques";
		try {
			/**
			 *
			 * inv nomsReglesUniques:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = regles->isUnique(name)
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, PhishguardPackage.Literals.POLITIQUE_DETECTION___NOMS_REGLES_UNIQUES__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, PhishguardTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_0;
			if (le) {
				local_0 = true;
			}
			else {
				final /*@NonInvalid*/ List<Regle> regles = this.getRegles();
				final /*@NonInvalid*/ OrderedSetValue BOXED_regles = idResolver.createOrderedSetOfAll(PhishguardTables.ORD_CLSSid_Regle, regles);
				/*@Thrown*/ Accumulator accumulator = ValueUtil.createSetAccumulatorValue(PhishguardTables.ORD_CLSSid_Regle);
				Iterator<Object> ITERATOR__1 = BOXED_regles.iterator();
				/*@NonInvalid*/ boolean result;
				while (true) {
					if (!ITERATOR__1.hasNext()) {
						result = true;
						break;
					}
					/*@NonInvalid*/ Regle _1 = (Regle)ITERATOR__1.next();
					/**
					 * name
					 */
					final /*@NonInvalid*/ String name = _1.getName();
					//
					if (accumulator.includes(name) == ValueUtil.TRUE_VALUE) {
						result = false;
						break;			// Abort after second find
					}
					else {
						accumulator.add(name);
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
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case PhishguardPackage.POLITIQUE_DETECTION__MARQUES:
				return ((InternalEList<?>)getMarques()).basicRemove(otherEnd, msgs);
			case PhishguardPackage.POLITIQUE_DETECTION__LISTES:
				return ((InternalEList<?>)getListes()).basicRemove(otherEnd, msgs);
			case PhishguardPackage.POLITIQUE_DETECTION__REGLES:
				return ((InternalEList<?>)getRegles()).basicRemove(otherEnd, msgs);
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
			case PhishguardPackage.POLITIQUE_DETECTION__NAME:
				return getName();
			case PhishguardPackage.POLITIQUE_DETECTION__SEUIL_SUSPECT:
				return getSeuilSuspect();
			case PhishguardPackage.POLITIQUE_DETECTION__SEUIL_DANGEREUX:
				return getSeuilDangereux();
			case PhishguardPackage.POLITIQUE_DETECTION__MARQUES:
				return getMarques();
			case PhishguardPackage.POLITIQUE_DETECTION__LISTES:
				return getListes();
			case PhishguardPackage.POLITIQUE_DETECTION__REGLES:
				return getRegles();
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
			case PhishguardPackage.POLITIQUE_DETECTION__NAME:
				setName((String)newValue);
				return;
			case PhishguardPackage.POLITIQUE_DETECTION__SEUIL_SUSPECT:
				setSeuilSuspect((Integer)newValue);
				return;
			case PhishguardPackage.POLITIQUE_DETECTION__SEUIL_DANGEREUX:
				setSeuilDangereux((Integer)newValue);
				return;
			case PhishguardPackage.POLITIQUE_DETECTION__MARQUES:
				getMarques().clear();
				getMarques().addAll((Collection<? extends Marque>)newValue);
				return;
			case PhishguardPackage.POLITIQUE_DETECTION__LISTES:
				getListes().clear();
				getListes().addAll((Collection<? extends ListeMots>)newValue);
				return;
			case PhishguardPackage.POLITIQUE_DETECTION__REGLES:
				getRegles().clear();
				getRegles().addAll((Collection<? extends Regle>)newValue);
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
			case PhishguardPackage.POLITIQUE_DETECTION__NAME:
				setName(NAME_EDEFAULT);
				return;
			case PhishguardPackage.POLITIQUE_DETECTION__SEUIL_SUSPECT:
				setSeuilSuspect(SEUIL_SUSPECT_EDEFAULT);
				return;
			case PhishguardPackage.POLITIQUE_DETECTION__SEUIL_DANGEREUX:
				setSeuilDangereux(SEUIL_DANGEREUX_EDEFAULT);
				return;
			case PhishguardPackage.POLITIQUE_DETECTION__MARQUES:
				getMarques().clear();
				return;
			case PhishguardPackage.POLITIQUE_DETECTION__LISTES:
				getListes().clear();
				return;
			case PhishguardPackage.POLITIQUE_DETECTION__REGLES:
				getRegles().clear();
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
			case PhishguardPackage.POLITIQUE_DETECTION__NAME:
				return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
			case PhishguardPackage.POLITIQUE_DETECTION__SEUIL_SUSPECT:
				return seuilSuspect != SEUIL_SUSPECT_EDEFAULT;
			case PhishguardPackage.POLITIQUE_DETECTION__SEUIL_DANGEREUX:
				return seuilDangereux != SEUIL_DANGEREUX_EDEFAULT;
			case PhishguardPackage.POLITIQUE_DETECTION__MARQUES:
				return marques != null && !marques.isEmpty();
			case PhishguardPackage.POLITIQUE_DETECTION__LISTES:
				return listes != null && !listes.isEmpty();
			case PhishguardPackage.POLITIQUE_DETECTION__REGLES:
				return regles != null && !regles.isEmpty();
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
			case PhishguardPackage.POLITIQUE_DETECTION___SEUILS_COHERENTS__DIAGNOSTICCHAIN_MAP:
				return seuilsCoherents((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case PhishguardPackage.POLITIQUE_DETECTION___NOMS_MARQUES_UNIQUES__DIAGNOSTICCHAIN_MAP:
				return nomsMarquesUniques((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case PhishguardPackage.POLITIQUE_DETECTION___NOMS_REGLES_UNIQUES__DIAGNOSTICCHAIN_MAP:
				return nomsReglesUniques((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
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
		result.append(", seuilSuspect: ");
		result.append(seuilSuspect);
		result.append(", seuilDangereux: ");
		result.append(seuilDangereux);
		result.append(')');
		return result.toString();
	}

} //PolitiqueDetectionImpl
