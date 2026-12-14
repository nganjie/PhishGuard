/**
 */
package cm.enspd.phishguard.impl;

import cm.enspd.phishguard.ListeMots;
import cm.enspd.phishguard.MotsDansUrl;
import cm.enspd.phishguard.PhishguardPackage;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Mots Dans Url</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link cm.enspd.phishguard.impl.MotsDansUrlImpl#getListe <em>Liste</em>}</li>
 * </ul>
 *
 * @generated
 */
public class MotsDansUrlImpl extends ConditionImpl implements MotsDansUrl {
	/**
	 * The cached value of the '{@link #getListe() <em>Liste</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getListe()
	 * @generated
	 * @ordered
	 */
	protected ListeMots liste;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected MotsDansUrlImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return PhishguardPackage.Literals.MOTS_DANS_URL;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ListeMots getListe() {
		if (liste != null && liste.eIsProxy()) {
			InternalEObject oldListe = (InternalEObject)liste;
			liste = (ListeMots)eResolveProxy(oldListe);
			if (liste != oldListe) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, PhishguardPackage.MOTS_DANS_URL__LISTE, oldListe, liste));
			}
		}
		return liste;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ListeMots basicGetListe() {
		return liste;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setListe(ListeMots newListe) {
		ListeMots oldListe = liste;
		liste = newListe;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PhishguardPackage.MOTS_DANS_URL__LISTE, oldListe, liste));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case PhishguardPackage.MOTS_DANS_URL__LISTE:
				if (resolve) return getListe();
				return basicGetListe();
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
			case PhishguardPackage.MOTS_DANS_URL__LISTE:
				setListe((ListeMots)newValue);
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
			case PhishguardPackage.MOTS_DANS_URL__LISTE:
				setListe((ListeMots)null);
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
			case PhishguardPackage.MOTS_DANS_URL__LISTE:
				return liste != null;
		}
		return super.eIsSet(featureID);
	}

} //MotsDansUrlImpl
