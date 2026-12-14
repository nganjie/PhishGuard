/**
 */
package cm.enspd.phishguard.util;

import cm.enspd.phishguard.*;

import org.eclipse.emf.common.notify.Adapter;
import org.eclipse.emf.common.notify.Notifier;

import org.eclipse.emf.common.notify.impl.AdapterFactoryImpl;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * The <b>Adapter Factory</b> for the model.
 * It provides an adapter <code>createXXX</code> method for each class of the model.
 * <!-- end-user-doc -->
 * @see cm.enspd.phishguard.PhishguardPackage
 * @generated
 */
public class PhishguardAdapterFactory extends AdapterFactoryImpl {
	/**
	 * The cached model package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static PhishguardPackage modelPackage;

	/**
	 * Creates an instance of the adapter factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public PhishguardAdapterFactory() {
		if (modelPackage == null) {
			modelPackage = PhishguardPackage.eINSTANCE;
		}
	}

	/**
	 * Returns whether this factory is applicable for the type of the object.
	 * <!-- begin-user-doc -->
	 * This implementation returns <code>true</code> if the object is either the model's package or is an instance object of the model.
	 * <!-- end-user-doc -->
	 * @return whether this factory is applicable for the type of the object.
	 * @generated
	 */
	@Override
	public boolean isFactoryForType(Object object) {
		if (object == modelPackage) {
			return true;
		}
		if (object instanceof EObject) {
			return ((EObject)object).eClass().getEPackage() == modelPackage;
		}
		return false;
	}

	/**
	 * The switch that delegates to the <code>createXXX</code> methods.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected PhishguardSwitch<Adapter> modelSwitch =
		new PhishguardSwitch<Adapter>() {
			@Override
			public Adapter casePolitiqueDetection(PolitiqueDetection object) {
				return createPolitiqueDetectionAdapter();
			}
			@Override
			public Adapter caseMarque(Marque object) {
				return createMarqueAdapter();
			}
			@Override
			public Adapter caseListeMots(ListeMots object) {
				return createListeMotsAdapter();
			}
			@Override
			public Adapter caseRegle(Regle object) {
				return createRegleAdapter();
			}
			@Override
			public Adapter caseCondition(Condition object) {
				return createConditionAdapter();
			}
			@Override
			public Adapter caseImitationMarque(ImitationMarque object) {
				return createImitationMarqueAdapter();
			}
			@Override
			public Adapter caseAgeDomaine(AgeDomaine object) {
				return createAgeDomaineAdapter();
			}
			@Override
			public Adapter caseExtensionSuspecte(ExtensionSuspecte object) {
				return createExtensionSuspecteAdapter();
			}
			@Override
			public Adapter caseMotsDansUrl(MotsDansUrl object) {
				return createMotsDansUrlAdapter();
			}
			@Override
			public Adapter caseSansHttps(SansHttps object) {
				return createSansHttpsAdapter();
			}
			@Override
			public Adapter caseAdresseIP(AdresseIP object) {
				return createAdresseIPAdapter();
			}
			@Override
			public Adapter caseLongueurUrl(LongueurUrl object) {
				return createLongueurUrlAdapter();
			}
			@Override
			public Adapter caseRaccourcisseur(Raccourcisseur object) {
				return createRaccourcisseurAdapter();
			}
			@Override
			public Adapter caseListeNoire(ListeNoire object) {
				return createListeNoireAdapter();
			}
			@Override
			public Adapter defaultCase(EObject object) {
				return createEObjectAdapter();
			}
		};

	/**
	 * Creates an adapter for the <code>target</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param target the object to adapt.
	 * @return the adapter for the <code>target</code>.
	 * @generated
	 */
	@Override
	public Adapter createAdapter(Notifier target) {
		return modelSwitch.doSwitch((EObject)target);
	}


	/**
	 * Creates a new adapter for an object of class '{@link cm.enspd.phishguard.PolitiqueDetection <em>Politique Detection</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see cm.enspd.phishguard.PolitiqueDetection
	 * @generated
	 */
	public Adapter createPolitiqueDetectionAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link cm.enspd.phishguard.Marque <em>Marque</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see cm.enspd.phishguard.Marque
	 * @generated
	 */
	public Adapter createMarqueAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link cm.enspd.phishguard.ListeMots <em>Liste Mots</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see cm.enspd.phishguard.ListeMots
	 * @generated
	 */
	public Adapter createListeMotsAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link cm.enspd.phishguard.Regle <em>Regle</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see cm.enspd.phishguard.Regle
	 * @generated
	 */
	public Adapter createRegleAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link cm.enspd.phishguard.Condition <em>Condition</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see cm.enspd.phishguard.Condition
	 * @generated
	 */
	public Adapter createConditionAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link cm.enspd.phishguard.ImitationMarque <em>Imitation Marque</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see cm.enspd.phishguard.ImitationMarque
	 * @generated
	 */
	public Adapter createImitationMarqueAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link cm.enspd.phishguard.AgeDomaine <em>Age Domaine</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see cm.enspd.phishguard.AgeDomaine
	 * @generated
	 */
	public Adapter createAgeDomaineAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link cm.enspd.phishguard.ExtensionSuspecte <em>Extension Suspecte</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see cm.enspd.phishguard.ExtensionSuspecte
	 * @generated
	 */
	public Adapter createExtensionSuspecteAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link cm.enspd.phishguard.MotsDansUrl <em>Mots Dans Url</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see cm.enspd.phishguard.MotsDansUrl
	 * @generated
	 */
	public Adapter createMotsDansUrlAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link cm.enspd.phishguard.SansHttps <em>Sans Https</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see cm.enspd.phishguard.SansHttps
	 * @generated
	 */
	public Adapter createSansHttpsAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link cm.enspd.phishguard.AdresseIP <em>Adresse IP</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see cm.enspd.phishguard.AdresseIP
	 * @generated
	 */
	public Adapter createAdresseIPAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link cm.enspd.phishguard.LongueurUrl <em>Longueur Url</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see cm.enspd.phishguard.LongueurUrl
	 * @generated
	 */
	public Adapter createLongueurUrlAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link cm.enspd.phishguard.Raccourcisseur <em>Raccourcisseur</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see cm.enspd.phishguard.Raccourcisseur
	 * @generated
	 */
	public Adapter createRaccourcisseurAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link cm.enspd.phishguard.ListeNoire <em>Liste Noire</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see cm.enspd.phishguard.ListeNoire
	 * @generated
	 */
	public Adapter createListeNoireAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for the default case.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @generated
	 */
	public Adapter createEObjectAdapter() {
		return null;
	}

} //PhishguardAdapterFactory
