/**
 */
package cm.enspd.phishguard.impl;

import cm.enspd.phishguard.ImitationMarque;
import cm.enspd.phishguard.Marque;
import cm.enspd.phishguard.PhishguardPackage;
import cm.enspd.phishguard.PhishguardTables;

import java.lang.reflect.InvocationTargetException;

import java.util.Map;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.eclipse.ocl.pivot.evaluation.Executor;

import org.eclipse.ocl.pivot.ids.TypeId;

import org.eclipse.ocl.pivot.library.oclany.OclComparableGreaterThanEqualOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanEqualOperation;

import org.eclipse.ocl.pivot.library.string.CGStringGetSeverityOperation;
import org.eclipse.ocl.pivot.library.string.CGStringLogDiagnosticOperation;

import org.eclipse.ocl.pivot.utilities.PivotUtil;
import org.eclipse.ocl.pivot.utilities.ValueUtil;

import org.eclipse.ocl.pivot.values.IntegerValue;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Imitation Marque</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link cm.enspd.phishguard.impl.ImitationMarqueImpl#getMarque <em>Marque</em>}</li>
 *   <li>{@link cm.enspd.phishguard.impl.ImitationMarqueImpl#getDistanceMax <em>Distance Max</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ImitationMarqueImpl extends ConditionImpl implements ImitationMarque {
	/**
	 * The cached value of the '{@link #getMarque() <em>Marque</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMarque()
	 * @generated
	 * @ordered
	 */
	protected Marque marque;

	/**
	 * The default value of the '{@link #getDistanceMax() <em>Distance Max</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDistanceMax()
	 * @generated
	 * @ordered
	 */
	protected static final int DISTANCE_MAX_EDEFAULT = 2;

	/**
	 * The cached value of the '{@link #getDistanceMax() <em>Distance Max</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDistanceMax()
	 * @generated
	 * @ordered
	 */
	protected int distanceMax = DISTANCE_MAX_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ImitationMarqueImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return PhishguardPackage.Literals.IMITATION_MARQUE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Marque getMarque() {
		if (marque != null && marque.eIsProxy()) {
			InternalEObject oldMarque = (InternalEObject)marque;
			marque = (Marque)eResolveProxy(oldMarque);
			if (marque != oldMarque) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, PhishguardPackage.IMITATION_MARQUE__MARQUE, oldMarque, marque));
			}
		}
		return marque;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Marque basicGetMarque() {
		return marque;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMarque(Marque newMarque) {
		Marque oldMarque = marque;
		marque = newMarque;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PhishguardPackage.IMITATION_MARQUE__MARQUE, oldMarque, marque));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getDistanceMax() {
		return distanceMax;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDistanceMax(int newDistanceMax) {
		int oldDistanceMax = distanceMax;
		distanceMax = newDistanceMax;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PhishguardPackage.IMITATION_MARQUE__DISTANCE_MAX, oldDistanceMax, distanceMax));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean distanceRaisonnable(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "ImitationMarque::distanceRaisonnable";
		try {
			/**
			 *
			 * inv distanceRaisonnable:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[?] = distanceMax >= 1 and distanceMax <= 3
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, PhishguardPackage.Literals.IMITATION_MARQUE___DISTANCE_RAISONNABLE__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, PhishguardTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_0;
			if (le) {
				local_0 = true;
			}
			else {
				final /*@NonInvalid*/ int distanceMax_0 = this.getDistanceMax();
				final /*@NonInvalid*/ IntegerValue BOXED_distanceMax_0 = ValueUtil.integerValueOf(distanceMax_0);
				final /*@NonInvalid*/ boolean ge = OclComparableGreaterThanEqualOperation.INSTANCE.evaluate(executor, BOXED_distanceMax_0, PhishguardTables.INT_1).booleanValue();
				final /*@NonInvalid*/ Boolean result;
				if (!ge) {
					result = ValueUtil.FALSE_VALUE;
				}
				else {
					final /*@NonInvalid*/ boolean le_0 = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, BOXED_distanceMax_0, PhishguardTables.INT_3).booleanValue();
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
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case PhishguardPackage.IMITATION_MARQUE__MARQUE:
				if (resolve) return getMarque();
				return basicGetMarque();
			case PhishguardPackage.IMITATION_MARQUE__DISTANCE_MAX:
				return getDistanceMax();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case PhishguardPackage.IMITATION_MARQUE__MARQUE:
				setMarque((Marque)newValue);
				return;
			case PhishguardPackage.IMITATION_MARQUE__DISTANCE_MAX:
				setDistanceMax((Integer)newValue);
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
			case PhishguardPackage.IMITATION_MARQUE__MARQUE:
				setMarque((Marque)null);
				return;
			case PhishguardPackage.IMITATION_MARQUE__DISTANCE_MAX:
				setDistanceMax(DISTANCE_MAX_EDEFAULT);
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
			case PhishguardPackage.IMITATION_MARQUE__MARQUE:
				return marque != null;
			case PhishguardPackage.IMITATION_MARQUE__DISTANCE_MAX:
				return distanceMax != DISTANCE_MAX_EDEFAULT;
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
			case PhishguardPackage.IMITATION_MARQUE___DISTANCE_RAISONNABLE__DIAGNOSTICCHAIN_MAP:
				return distanceRaisonnable((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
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
		result.append(" (distanceMax: ");
		result.append(distanceMax);
		result.append(')');
		return result.toString();
	}

} //ImitationMarqueImpl
