/**
 */
package cm.enspd.phishguard.impl;

import cm.enspd.phishguard.Marque;
import cm.enspd.phishguard.PhishguardPackage;
import cm.enspd.phishguard.PhishguardTables;

import java.lang.reflect.InvocationTargetException;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EDataTypeUniqueEList;

import org.eclipse.ocl.pivot.evaluation.Executor;

import org.eclipse.ocl.pivot.ids.IdResolver;
import org.eclipse.ocl.pivot.ids.TypeId;

import org.eclipse.ocl.pivot.library.oclany.OclComparableGreaterThanOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanEqualOperation;

import org.eclipse.ocl.pivot.library.string.CGStringGetSeverityOperation;
import org.eclipse.ocl.pivot.library.string.CGStringLogDiagnosticOperation;
import org.eclipse.ocl.pivot.library.string.StringIndexOfOperation;
import org.eclipse.ocl.pivot.library.string.StringToLowerCaseOperation;

import org.eclipse.ocl.pivot.messages.PivotMessages;

import org.eclipse.ocl.pivot.utilities.PivotUtil;
import org.eclipse.ocl.pivot.utilities.ValueUtil;

import org.eclipse.ocl.pivot.values.IntegerValue;
import org.eclipse.ocl.pivot.values.InvalidValueException;
import org.eclipse.ocl.pivot.values.OrderedSetValue;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Marque</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link cm.enspd.phishguard.impl.MarqueImpl#getName <em>Name</em>}</li>
 *   <li>{@link cm.enspd.phishguard.impl.MarqueImpl#getLibelle <em>Libelle</em>}</li>
 *   <li>{@link cm.enspd.phishguard.impl.MarqueImpl#getDomainesOfficiels <em>Domaines Officiels</em>}</li>
 * </ul>
 *
 * @generated
 */
public class MarqueImpl extends MinimalEObjectImpl.Container implements Marque {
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
	 * The default value of the '{@link #getLibelle() <em>Libelle</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLibelle()
	 * @generated
	 * @ordered
	 */
	protected static final String LIBELLE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getLibelle() <em>Libelle</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLibelle()
	 * @generated
	 * @ordered
	 */
	protected String libelle = LIBELLE_EDEFAULT;

	/**
	 * The cached value of the '{@link #getDomainesOfficiels() <em>Domaines Officiels</em>}' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDomainesOfficiels()
	 * @generated
	 * @ordered
	 */
	protected EList<String> domainesOfficiels;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected MarqueImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return PhishguardPackage.Literals.MARQUE;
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
			eNotify(new ENotificationImpl(this, Notification.SET, PhishguardPackage.MARQUE__NAME, oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getLibelle() {
		return libelle;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setLibelle(String newLibelle) {
		String oldLibelle = libelle;
		libelle = newLibelle;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PhishguardPackage.MARQUE__LIBELLE, oldLibelle, libelle));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<String> getDomainesOfficiels() {
		if (domainesOfficiels == null) {
			domainesOfficiels = new EDataTypeUniqueEList<String>(String.class, this, PhishguardPackage.MARQUE__DOMAINES_OFFICIELS);
		}
		return domainesOfficiels;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean domainesValides(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Marque::domainesValides";
		try {
			/**
			 *
			 * inv domainesValides:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : Boolean[?] = domainesOfficiels->forAll(d |
			 *           d.indexOf('.') > 1 and
			 *           d.indexOf(' ') = 0 and d =
			 *           d.toLowerCase())
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this, context);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, PhishguardPackage.Literals.MARQUE___DOMAINES_VALIDES__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, PhishguardTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean local_0;
			if (le) {
				local_0 = true;
			}
			else {
				/*@Caught*/ Object CAUGHT_result;
				try {
					final /*@NonInvalid*/ List<String> domainesOfficiels = this.getDomainesOfficiels();
					final /*@NonInvalid*/ OrderedSetValue BOXED_domainesOfficiels = idResolver.createOrderedSetOfAll(PhishguardTables.ORD_PRIMid_String, domainesOfficiels);
					/*@Thrown*/ Object accumulator = ValueUtil.TRUE_VALUE;
					Iterator<Object> ITERATOR_d = BOXED_domainesOfficiels.iterator();
					/*@Thrown*/ Boolean result;
					while (true) {
						if (!ITERATOR_d.hasNext()) {
							if (accumulator == null) {
								result = null;
							}
							else if (accumulator == ValueUtil.TRUE_VALUE) {
								result = ValueUtil.TRUE_VALUE;
							}
							else {
								throw (InvalidValueException)accumulator;
							}
							break;
						}
						/*@NonInvalid*/ String d = (String)ITERATOR_d.next();
						/**
						 * d.indexOf('.') > 1 and d.indexOf(' ') = 0 and d = d.toLowerCase()
						 */
						/*@Caught*/ Object CAUGHT_and_0;
						try {
							final /*@NonInvalid*/ IntegerValue indexOf = StringIndexOfOperation.INSTANCE.evaluate(d, PhishguardTables.STR_);
							final /*@NonInvalid*/ boolean gt = OclComparableGreaterThanOperation.INSTANCE.evaluate(executor, indexOf, PhishguardTables.INT_1).booleanValue();
							final /*@NonInvalid*/ Boolean and;
							if (!gt) {
								and = ValueUtil.FALSE_VALUE;
							}
							else {
								final /*@NonInvalid*/ IntegerValue indexOf_0 = StringIndexOfOperation.INSTANCE.evaluate(d, PhishguardTables.STR__32);
								final /*@NonInvalid*/ boolean eq = indexOf_0.equals(PhishguardTables.INT_0);
								if (!eq) {
									and = ValueUtil.FALSE_VALUE;
								}
								else {
									and = ValueUtil.TRUE_VALUE;
								}
							}
							final /*@Thrown*/ Boolean and_0;
							if (and == ValueUtil.FALSE_VALUE) {
								and_0 = ValueUtil.FALSE_VALUE;
							}
							else {
								final /*@NonInvalid*/ String toLowerCase = StringToLowerCaseOperation.INSTANCE.evaluate(d);
								final /*@NonInvalid*/ boolean eq_0 = d.equals(toLowerCase);
								if (!eq_0) {
									and_0 = ValueUtil.FALSE_VALUE;
								}
								else {
									if (and == null) {
										and_0 = null;
									}
									else {
										and_0 = ValueUtil.TRUE_VALUE;
									}
								}
							}
							CAUGHT_and_0 = and_0;
						}
						catch (Exception e) {
							CAUGHT_and_0 = ValueUtil.createInvalidValue(e);
						}
						//
						if (CAUGHT_and_0 == ValueUtil.FALSE_VALUE) {					// Normal unsuccessful body evaluation result
							result = ValueUtil.FALSE_VALUE;
							break;														// Stop immediately
						}
						else if (CAUGHT_and_0 == ValueUtil.TRUE_VALUE) {				// Normal successful body evaluation result
							;															// Carry on
						}
						else if (CAUGHT_and_0 == null) {								// Abnormal null body evaluation result
							if (accumulator == ValueUtil.TRUE_VALUE) {
								accumulator = null;										// Cache a null failure
							}
						}
						else if (CAUGHT_and_0 instanceof InvalidValueException) {		// Abnormal exception evaluation result
							accumulator = CAUGHT_and_0;									// Cache an exception failure
						}
						else {															// Impossible badly typed result
							accumulator = new InvalidValueException(PivotMessages.NonBooleanBody, "forAll");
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
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case PhishguardPackage.MARQUE__NAME:
				return getName();
			case PhishguardPackage.MARQUE__LIBELLE:
				return getLibelle();
			case PhishguardPackage.MARQUE__DOMAINES_OFFICIELS:
				return getDomainesOfficiels();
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
			case PhishguardPackage.MARQUE__NAME:
				setName((String)newValue);
				return;
			case PhishguardPackage.MARQUE__LIBELLE:
				setLibelle((String)newValue);
				return;
			case PhishguardPackage.MARQUE__DOMAINES_OFFICIELS:
				getDomainesOfficiels().clear();
				getDomainesOfficiels().addAll((Collection<? extends String>)newValue);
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
			case PhishguardPackage.MARQUE__NAME:
				setName(NAME_EDEFAULT);
				return;
			case PhishguardPackage.MARQUE__LIBELLE:
				setLibelle(LIBELLE_EDEFAULT);
				return;
			case PhishguardPackage.MARQUE__DOMAINES_OFFICIELS:
				getDomainesOfficiels().clear();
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
			case PhishguardPackage.MARQUE__NAME:
				return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
			case PhishguardPackage.MARQUE__LIBELLE:
				return LIBELLE_EDEFAULT == null ? libelle != null : !LIBELLE_EDEFAULT.equals(libelle);
			case PhishguardPackage.MARQUE__DOMAINES_OFFICIELS:
				return domainesOfficiels != null && !domainesOfficiels.isEmpty();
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
			case PhishguardPackage.MARQUE___DOMAINES_VALIDES__DIAGNOSTICCHAIN_MAP:
				return domainesValides((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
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
		result.append(", libelle: ");
		result.append(libelle);
		result.append(", domainesOfficiels: ");
		result.append(domainesOfficiels);
		result.append(')');
		return result.toString();
	}

} //MarqueImpl
