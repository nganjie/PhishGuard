/*******************************************************************************
 *************************************************************************
 * This code is 100% auto-generated
 * from:
 *   /cm.enspd.phishguard.model/model/phishguard.ecore
 * using:
 *   /cm.enspd.phishguard.model/model/phishguard.genmodel
 *   org.eclipse.ocl.examples.codegen.oclinecore.OCLinEcoreTables
 *
 * Do not edit it.
 *******************************************************************************/
package cm.enspd.phishguard;

// import cm.enspd.phishguard.PhishguardPackage;
// import cm.enspd.phishguard.PhishguardTables;
import java.lang.String;
import org.eclipse.emf.ecore.EcorePackage;
import org.eclipse.ocl.pivot.ids.ClassId;
import org.eclipse.ocl.pivot.ids.CollectionTypeId;
import org.eclipse.ocl.pivot.ids.DataTypeId;
import org.eclipse.ocl.pivot.ids.EnumerationId;
import org.eclipse.ocl.pivot.ids.EnumerationLiteralId;
import org.eclipse.ocl.pivot.ids.IdManager;
import org.eclipse.ocl.pivot.ids.NsURIPackageId;
import org.eclipse.ocl.pivot.ids.TypeId;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorEnumeration;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorEnumerationLiteral;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorPackage;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorProperty;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorType;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreLibraryOppositeProperty;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorFragment;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorOperation;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorProperty;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorPropertyWithImplementation;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorStandardLibrary;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorType;
import org.eclipse.ocl.pivot.oclstdlib.OCLstdlibTables;
import org.eclipse.ocl.pivot.utilities.AbstractTables;
import org.eclipse.ocl.pivot.utilities.ValueUtil;
import org.eclipse.ocl.pivot.values.IntegerValue;

/**
 * PhishguardTables provides the dispatch tables for the phishguard for use by the OCL dispatcher.
 *
 * In order to ensure correct static initialization, a top level class element must be accessed
 * before any nested class element. Therefore an access to PACKAGE.getClass() is recommended.
 */
public class PhishguardTables extends AbstractTables
{
	static {
		Init.initStart();
	}

	/**
	 *	The package descriptor for the package.
	 */
	public static final EcoreExecutorPackage PACKAGE = new EcoreExecutorPackage(PhishguardPackage.eINSTANCE);

	/**
	 *	The library of all packages and types.
	 */
	public static final ExecutorStandardLibrary LIBRARY = OCLstdlibTables.LIBRARY;

	/**
	 *	Constants used by auto-generated code.
	 */
	public static final /*@NonInvalid*/ NsURIPackageId PACKid_http_c_s_s_enspd_cm_s_phishguard = IdManager.getNsURIPackageId("http://enspd.cm/phishguard", null, PhishguardPackage.eINSTANCE);
	public static final /*@NonInvalid*/ NsURIPackageId PACKid_http_c_s_s_www_eclipse_org_s_emf_s_2002_s_Ecore = IdManager.getNsURIPackageId("http://www.eclipse.org/emf/2002/Ecore", null, EcorePackage.eINSTANCE);
	public static final /*@NonInvalid*/ ClassId CLSSid_AgeDomaine = PhishguardTables.PACKid_http_c_s_s_enspd_cm_s_phishguard.getClassId("AgeDomaine", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Condition = PhishguardTables.PACKid_http_c_s_s_enspd_cm_s_phishguard.getClassId("Condition", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_ExtensionSuspecte = PhishguardTables.PACKid_http_c_s_s_enspd_cm_s_phishguard.getClassId("ExtensionSuspecte", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_ImitationMarque = PhishguardTables.PACKid_http_c_s_s_enspd_cm_s_phishguard.getClassId("ImitationMarque", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_ListeMots = PhishguardTables.PACKid_http_c_s_s_enspd_cm_s_phishguard.getClassId("ListeMots", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_LongueurUrl = PhishguardTables.PACKid_http_c_s_s_enspd_cm_s_phishguard.getClassId("LongueurUrl", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Marque = PhishguardTables.PACKid_http_c_s_s_enspd_cm_s_phishguard.getClassId("Marque", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_MotsDansUrl = PhishguardTables.PACKid_http_c_s_s_enspd_cm_s_phishguard.getClassId("MotsDansUrl", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_PolitiqueDetection = PhishguardTables.PACKid_http_c_s_s_enspd_cm_s_phishguard.getClassId("PolitiqueDetection", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Regle = PhishguardTables.PACKid_http_c_s_s_enspd_cm_s_phishguard.getClassId("Regle", 0);
	public static final /*@NonInvalid*/ DataTypeId DATAid_EInt = PhishguardTables.PACKid_http_c_s_s_www_eclipse_org_s_emf_s_2002_s_Ecore.getDataTypeId("EInt", 0);
	public static final /*@NonInvalid*/ EnumerationId ENUMid_Action = PhishguardTables.PACKid_http_c_s_s_enspd_cm_s_phishguard.getEnumerationId("Action");
	public static final /*@NonInvalid*/ EnumerationId ENUMid_Operateur = PhishguardTables.PACKid_http_c_s_s_enspd_cm_s_phishguard.getEnumerationId("Operateur");
	public static final /*@NonInvalid*/ EnumerationId ENUMid_Severite = PhishguardTables.PACKid_http_c_s_s_enspd_cm_s_phishguard.getEnumerationId("Severite");
	public static final /*@NonInvalid*/ EnumerationId ENUMid_SourceListe = PhishguardTables.PACKid_http_c_s_s_enspd_cm_s_phishguard.getEnumerationId("SourceListe");
	public static final /*@NonInvalid*/ IntegerValue INT_0 = ValueUtil.integerValueOf("0");
	public static final /*@NonInvalid*/ IntegerValue INT_1 = ValueUtil.integerValueOf("1");
	public static final /*@NonInvalid*/ IntegerValue INT_100 = ValueUtil.integerValueOf("100");
	public static final /*@NonInvalid*/ IntegerValue INT_2 = ValueUtil.integerValueOf("2");
	public static final /*@NonInvalid*/ IntegerValue INT_3 = ValueUtil.integerValueOf("3");
	public static final /*@NonInvalid*/ IntegerValue INT_30 = ValueUtil.integerValueOf("30");
	public static final /*@NonInvalid*/ IntegerValue INT_365 = ValueUtil.integerValueOf("365");
	public static final /*@NonInvalid*/ CollectionTypeId ORD_PRIMid_String = TypeId.ORDERED_SET.getSpecializedId(TypeId.STRING);
	public static final /*@NonInvalid*/ String STR_ = ".";
	public static final /*@NonInvalid*/ String STR__32 = " ";
	public static final /*@NonInvalid*/ CollectionTypeId BAG_CLSSid_ImitationMarque = TypeId.BAG.getSpecializedId(PhishguardTables.CLSSid_ImitationMarque);
	public static final /*@NonInvalid*/ CollectionTypeId BAG_CLSSid_MotsDansUrl = TypeId.BAG.getSpecializedId(PhishguardTables.CLSSid_MotsDansUrl);
	public static final /*@NonInvalid*/ EnumerationLiteralId ELITid_BLOQUER = PhishguardTables.ENUMid_Action.getEnumerationLiteralId("BLOQUER");
	public static final /*@NonInvalid*/ EnumerationLiteralId ELITid_CRITIQUE = PhishguardTables.ENUMid_Severite.getEnumerationLiteralId("CRITIQUE");
	public static final /*@NonInvalid*/ EnumerationLiteralId ELITid_ELEVEE = PhishguardTables.ENUMid_Severite.getEnumerationLiteralId("ELEVEE");
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Condition = TypeId.ORDERED_SET.getSpecializedId(PhishguardTables.CLSSid_Condition);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_ListeMots = TypeId.ORDERED_SET.getSpecializedId(PhishguardTables.CLSSid_ListeMots);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Marque = TypeId.ORDERED_SET.getSpecializedId(PhishguardTables.CLSSid_Marque);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Regle = TypeId.ORDERED_SET.getSpecializedId(PhishguardTables.CLSSid_Regle);

	/**
	 *	The type parameters for templated types and operations.
	 */
	public static class TypeParameters {
		static {
			Init.initStart();
			PhishguardTables.init();
		}

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of PhishguardTables::TypeParameters and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The type descriptors for each type.
	 */
	public static class Types {
		static {
			Init.initStart();
			TypeParameters.init();
		}

		public static final EcoreExecutorEnumeration _Action = new EcoreExecutorEnumeration(PhishguardPackage.Literals.ACTION, PACKAGE, 0);
		public static final EcoreExecutorType _AdresseIP = new EcoreExecutorType(PhishguardPackage.Literals.ADRESSE_IP, PACKAGE, 0);
		public static final EcoreExecutorType _AgeDomaine = new EcoreExecutorType(PhishguardPackage.Literals.AGE_DOMAINE, PACKAGE, 0);
		public static final EcoreExecutorType _Condition = new EcoreExecutorType(PhishguardPackage.Literals.CONDITION, PACKAGE, 0 | ExecutorType.ABSTRACT);
		public static final EcoreExecutorType _ExtensionSuspecte = new EcoreExecutorType(PhishguardPackage.Literals.EXTENSION_SUSPECTE, PACKAGE, 0);
		public static final EcoreExecutorType _ImitationMarque = new EcoreExecutorType(PhishguardPackage.Literals.IMITATION_MARQUE, PACKAGE, 0);
		public static final EcoreExecutorType _ListeMots = new EcoreExecutorType(PhishguardPackage.Literals.LISTE_MOTS, PACKAGE, 0);
		public static final EcoreExecutorType _ListeNoire = new EcoreExecutorType(PhishguardPackage.Literals.LISTE_NOIRE, PACKAGE, 0);
		public static final EcoreExecutorType _LongueurUrl = new EcoreExecutorType(PhishguardPackage.Literals.LONGUEUR_URL, PACKAGE, 0);
		public static final EcoreExecutorType _Marque = new EcoreExecutorType(PhishguardPackage.Literals.MARQUE, PACKAGE, 0);
		public static final EcoreExecutorType _MotsDansUrl = new EcoreExecutorType(PhishguardPackage.Literals.MOTS_DANS_URL, PACKAGE, 0);
		public static final EcoreExecutorEnumeration _Operateur = new EcoreExecutorEnumeration(PhishguardPackage.Literals.OPERATEUR, PACKAGE, 0);
		public static final EcoreExecutorType _PolitiqueDetection = new EcoreExecutorType(PhishguardPackage.Literals.POLITIQUE_DETECTION, PACKAGE, 0);
		public static final EcoreExecutorType _Raccourcisseur = new EcoreExecutorType(PhishguardPackage.Literals.RACCOURCISSEUR, PACKAGE, 0);
		public static final EcoreExecutorType _Regle = new EcoreExecutorType(PhishguardPackage.Literals.REGLE, PACKAGE, 0);
		public static final EcoreExecutorType _SansHttps = new EcoreExecutorType(PhishguardPackage.Literals.SANS_HTTPS, PACKAGE, 0);
		public static final EcoreExecutorEnumeration _Severite = new EcoreExecutorEnumeration(PhishguardPackage.Literals.SEVERITE, PACKAGE, 0);
		public static final EcoreExecutorEnumeration _SourceListe = new EcoreExecutorEnumeration(PhishguardPackage.Literals.SOURCE_LISTE, PACKAGE, 0);

		private static final EcoreExecutorType /*@NonNull*/ [] types = {
			_Action,
			_AdresseIP,
			_AgeDomaine,
			_Condition,
			_ExtensionSuspecte,
			_ImitationMarque,
			_ListeMots,
			_ListeNoire,
			_LongueurUrl,
			_Marque,
			_MotsDansUrl,
			_Operateur,
			_PolitiqueDetection,
			_Raccourcisseur,
			_Regle,
			_SansHttps,
			_Severite,
			_SourceListe
		};

		/*
		 *	Install the type descriptors in the package descriptor.
		 */
		static {
			PACKAGE.init(LIBRARY, types);
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of PhishguardTables::Types and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The fragment descriptors for the local elements of each type and its supertypes.
	 */
	public static class Fragments {
		static {
			Init.initStart();
			Types.init();
		}

		private static final ExecutorFragment _Action__Action = new ExecutorFragment(Types._Action, PhishguardTables.Types._Action);
		private static final ExecutorFragment _Action__OclAny = new ExecutorFragment(Types._Action, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Action__OclElement = new ExecutorFragment(Types._Action, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _Action__OclEnumeration = new ExecutorFragment(Types._Action, OCLstdlibTables.Types._OclEnumeration);
		private static final ExecutorFragment _Action__OclType = new ExecutorFragment(Types._Action, OCLstdlibTables.Types._OclType);

		private static final ExecutorFragment _AdresseIP__AdresseIP = new ExecutorFragment(Types._AdresseIP, PhishguardTables.Types._AdresseIP);
		private static final ExecutorFragment _AdresseIP__Condition = new ExecutorFragment(Types._AdresseIP, PhishguardTables.Types._Condition);
		private static final ExecutorFragment _AdresseIP__OclAny = new ExecutorFragment(Types._AdresseIP, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _AdresseIP__OclElement = new ExecutorFragment(Types._AdresseIP, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _AgeDomaine__AgeDomaine = new ExecutorFragment(Types._AgeDomaine, PhishguardTables.Types._AgeDomaine);
		private static final ExecutorFragment _AgeDomaine__Condition = new ExecutorFragment(Types._AgeDomaine, PhishguardTables.Types._Condition);
		private static final ExecutorFragment _AgeDomaine__OclAny = new ExecutorFragment(Types._AgeDomaine, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _AgeDomaine__OclElement = new ExecutorFragment(Types._AgeDomaine, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _Condition__Condition = new ExecutorFragment(Types._Condition, PhishguardTables.Types._Condition);
		private static final ExecutorFragment _Condition__OclAny = new ExecutorFragment(Types._Condition, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Condition__OclElement = new ExecutorFragment(Types._Condition, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _ExtensionSuspecte__Condition = new ExecutorFragment(Types._ExtensionSuspecte, PhishguardTables.Types._Condition);
		private static final ExecutorFragment _ExtensionSuspecte__ExtensionSuspecte = new ExecutorFragment(Types._ExtensionSuspecte, PhishguardTables.Types._ExtensionSuspecte);
		private static final ExecutorFragment _ExtensionSuspecte__OclAny = new ExecutorFragment(Types._ExtensionSuspecte, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _ExtensionSuspecte__OclElement = new ExecutorFragment(Types._ExtensionSuspecte, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _ImitationMarque__Condition = new ExecutorFragment(Types._ImitationMarque, PhishguardTables.Types._Condition);
		private static final ExecutorFragment _ImitationMarque__ImitationMarque = new ExecutorFragment(Types._ImitationMarque, PhishguardTables.Types._ImitationMarque);
		private static final ExecutorFragment _ImitationMarque__OclAny = new ExecutorFragment(Types._ImitationMarque, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _ImitationMarque__OclElement = new ExecutorFragment(Types._ImitationMarque, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _ListeMots__ListeMots = new ExecutorFragment(Types._ListeMots, PhishguardTables.Types._ListeMots);
		private static final ExecutorFragment _ListeMots__OclAny = new ExecutorFragment(Types._ListeMots, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _ListeMots__OclElement = new ExecutorFragment(Types._ListeMots, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _ListeNoire__Condition = new ExecutorFragment(Types._ListeNoire, PhishguardTables.Types._Condition);
		private static final ExecutorFragment _ListeNoire__ListeNoire = new ExecutorFragment(Types._ListeNoire, PhishguardTables.Types._ListeNoire);
		private static final ExecutorFragment _ListeNoire__OclAny = new ExecutorFragment(Types._ListeNoire, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _ListeNoire__OclElement = new ExecutorFragment(Types._ListeNoire, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _LongueurUrl__Condition = new ExecutorFragment(Types._LongueurUrl, PhishguardTables.Types._Condition);
		private static final ExecutorFragment _LongueurUrl__LongueurUrl = new ExecutorFragment(Types._LongueurUrl, PhishguardTables.Types._LongueurUrl);
		private static final ExecutorFragment _LongueurUrl__OclAny = new ExecutorFragment(Types._LongueurUrl, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _LongueurUrl__OclElement = new ExecutorFragment(Types._LongueurUrl, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _Marque__Marque = new ExecutorFragment(Types._Marque, PhishguardTables.Types._Marque);
		private static final ExecutorFragment _Marque__OclAny = new ExecutorFragment(Types._Marque, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Marque__OclElement = new ExecutorFragment(Types._Marque, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _MotsDansUrl__Condition = new ExecutorFragment(Types._MotsDansUrl, PhishguardTables.Types._Condition);
		private static final ExecutorFragment _MotsDansUrl__MotsDansUrl = new ExecutorFragment(Types._MotsDansUrl, PhishguardTables.Types._MotsDansUrl);
		private static final ExecutorFragment _MotsDansUrl__OclAny = new ExecutorFragment(Types._MotsDansUrl, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _MotsDansUrl__OclElement = new ExecutorFragment(Types._MotsDansUrl, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _Operateur__OclAny = new ExecutorFragment(Types._Operateur, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Operateur__OclElement = new ExecutorFragment(Types._Operateur, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _Operateur__OclEnumeration = new ExecutorFragment(Types._Operateur, OCLstdlibTables.Types._OclEnumeration);
		private static final ExecutorFragment _Operateur__OclType = new ExecutorFragment(Types._Operateur, OCLstdlibTables.Types._OclType);
		private static final ExecutorFragment _Operateur__Operateur = new ExecutorFragment(Types._Operateur, PhishguardTables.Types._Operateur);

		private static final ExecutorFragment _PolitiqueDetection__OclAny = new ExecutorFragment(Types._PolitiqueDetection, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _PolitiqueDetection__OclElement = new ExecutorFragment(Types._PolitiqueDetection, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _PolitiqueDetection__PolitiqueDetection = new ExecutorFragment(Types._PolitiqueDetection, PhishguardTables.Types._PolitiqueDetection);

		private static final ExecutorFragment _Raccourcisseur__Condition = new ExecutorFragment(Types._Raccourcisseur, PhishguardTables.Types._Condition);
		private static final ExecutorFragment _Raccourcisseur__OclAny = new ExecutorFragment(Types._Raccourcisseur, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Raccourcisseur__OclElement = new ExecutorFragment(Types._Raccourcisseur, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _Raccourcisseur__Raccourcisseur = new ExecutorFragment(Types._Raccourcisseur, PhishguardTables.Types._Raccourcisseur);

		private static final ExecutorFragment _Regle__OclAny = new ExecutorFragment(Types._Regle, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Regle__OclElement = new ExecutorFragment(Types._Regle, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _Regle__Regle = new ExecutorFragment(Types._Regle, PhishguardTables.Types._Regle);

		private static final ExecutorFragment _SansHttps__Condition = new ExecutorFragment(Types._SansHttps, PhishguardTables.Types._Condition);
		private static final ExecutorFragment _SansHttps__OclAny = new ExecutorFragment(Types._SansHttps, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _SansHttps__OclElement = new ExecutorFragment(Types._SansHttps, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _SansHttps__SansHttps = new ExecutorFragment(Types._SansHttps, PhishguardTables.Types._SansHttps);

		private static final ExecutorFragment _Severite__OclAny = new ExecutorFragment(Types._Severite, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Severite__OclElement = new ExecutorFragment(Types._Severite, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _Severite__OclEnumeration = new ExecutorFragment(Types._Severite, OCLstdlibTables.Types._OclEnumeration);
		private static final ExecutorFragment _Severite__OclType = new ExecutorFragment(Types._Severite, OCLstdlibTables.Types._OclType);
		private static final ExecutorFragment _Severite__Severite = new ExecutorFragment(Types._Severite, PhishguardTables.Types._Severite);

		private static final ExecutorFragment _SourceListe__OclAny = new ExecutorFragment(Types._SourceListe, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _SourceListe__OclElement = new ExecutorFragment(Types._SourceListe, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _SourceListe__OclEnumeration = new ExecutorFragment(Types._SourceListe, OCLstdlibTables.Types._OclEnumeration);
		private static final ExecutorFragment _SourceListe__OclType = new ExecutorFragment(Types._SourceListe, OCLstdlibTables.Types._OclType);
		private static final ExecutorFragment _SourceListe__SourceListe = new ExecutorFragment(Types._SourceListe, PhishguardTables.Types._SourceListe);

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of PhishguardTables::Fragments and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The parameter lists shared by operations.
	 *
	 * @noextend This class is not intended to be subclassed by clients.
	 * @noinstantiate This class is not intended to be instantiated by clients.
	 * @noreference This class is not intended to be referenced by clients.
	 */
	public static class Parameters {
		static {
			Init.initStart();
			Fragments.init();
		}


		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of PhishguardTables::Parameters and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The operation descriptors for each operation of each type.
	 *
	 * @noextend This class is not intended to be subclassed by clients.
	 * @noinstantiate This class is not intended to be instantiated by clients.
	 * @noreference This class is not intended to be referenced by clients.
	 */
	public static class Operations {
		static {
			Init.initStart();
			Parameters.init();
		}

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of PhishguardTables::Operations and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The property descriptors for each property of each type.
	 *
	 * @noextend This class is not intended to be subclassed by clients.
	 * @noinstantiate This class is not intended to be instantiated by clients.
	 * @noreference This class is not intended to be referenced by clients.
	 */
	public static class Properties {
		static {
			Init.initStart();
			Operations.init();
		}


		public static final ExecutorProperty _AgeDomaine__joursMax = new EcoreExecutorProperty(PhishguardPackage.Literals.AGE_DOMAINE__JOURS_MAX, Types._AgeDomaine, 0);

		public static final ExecutorProperty _Condition__Regle__conditions = new ExecutorPropertyWithImplementation("Regle", Types._Condition, 0, new EcoreLibraryOppositeProperty(PhishguardPackage.Literals.REGLE__CONDITIONS));

		public static final ExecutorProperty _ExtensionSuspecte__extensions = new EcoreExecutorProperty(PhishguardPackage.Literals.EXTENSION_SUSPECTE__EXTENSIONS, Types._ExtensionSuspecte, 0);

		public static final ExecutorProperty _ImitationMarque__distanceMax = new EcoreExecutorProperty(PhishguardPackage.Literals.IMITATION_MARQUE__DISTANCE_MAX, Types._ImitationMarque, 0);
		public static final ExecutorProperty _ImitationMarque__marque = new EcoreExecutorProperty(PhishguardPackage.Literals.IMITATION_MARQUE__MARQUE, Types._ImitationMarque, 1);

		public static final ExecutorProperty _ListeMots__mots = new EcoreExecutorProperty(PhishguardPackage.Literals.LISTE_MOTS__MOTS, Types._ListeMots, 0);
		public static final ExecutorProperty _ListeMots__name = new EcoreExecutorProperty(PhishguardPackage.Literals.LISTE_MOTS__NAME, Types._ListeMots, 1);
		public static final ExecutorProperty _ListeMots__MotsDansUrl__liste = new ExecutorPropertyWithImplementation("MotsDansUrl", Types._ListeMots, 2, new EcoreLibraryOppositeProperty(PhishguardPackage.Literals.MOTS_DANS_URL__LISTE));
		public static final ExecutorProperty _ListeMots__PolitiqueDetection__listes = new ExecutorPropertyWithImplementation("PolitiqueDetection", Types._ListeMots, 3, new EcoreLibraryOppositeProperty(PhishguardPackage.Literals.POLITIQUE_DETECTION__LISTES));

		public static final ExecutorProperty _ListeNoire__source = new EcoreExecutorProperty(PhishguardPackage.Literals.LISTE_NOIRE__SOURCE, Types._ListeNoire, 0);

		public static final ExecutorProperty _LongueurUrl__max = new EcoreExecutorProperty(PhishguardPackage.Literals.LONGUEUR_URL__MAX, Types._LongueurUrl, 0);

		public static final ExecutorProperty _Marque__domainesOfficiels = new EcoreExecutorProperty(PhishguardPackage.Literals.MARQUE__DOMAINES_OFFICIELS, Types._Marque, 0);
		public static final ExecutorProperty _Marque__libelle = new EcoreExecutorProperty(PhishguardPackage.Literals.MARQUE__LIBELLE, Types._Marque, 1);
		public static final ExecutorProperty _Marque__name = new EcoreExecutorProperty(PhishguardPackage.Literals.MARQUE__NAME, Types._Marque, 2);
		public static final ExecutorProperty _Marque__ImitationMarque__marque = new ExecutorPropertyWithImplementation("ImitationMarque", Types._Marque, 3, new EcoreLibraryOppositeProperty(PhishguardPackage.Literals.IMITATION_MARQUE__MARQUE));
		public static final ExecutorProperty _Marque__PolitiqueDetection__marques = new ExecutorPropertyWithImplementation("PolitiqueDetection", Types._Marque, 4, new EcoreLibraryOppositeProperty(PhishguardPackage.Literals.POLITIQUE_DETECTION__MARQUES));

		public static final ExecutorProperty _MotsDansUrl__liste = new EcoreExecutorProperty(PhishguardPackage.Literals.MOTS_DANS_URL__LISTE, Types._MotsDansUrl, 0);

		public static final ExecutorProperty _PolitiqueDetection__listes = new EcoreExecutorProperty(PhishguardPackage.Literals.POLITIQUE_DETECTION__LISTES, Types._PolitiqueDetection, 0);
		public static final ExecutorProperty _PolitiqueDetection__marques = new EcoreExecutorProperty(PhishguardPackage.Literals.POLITIQUE_DETECTION__MARQUES, Types._PolitiqueDetection, 1);
		public static final ExecutorProperty _PolitiqueDetection__name = new EcoreExecutorProperty(PhishguardPackage.Literals.POLITIQUE_DETECTION__NAME, Types._PolitiqueDetection, 2);
		public static final ExecutorProperty _PolitiqueDetection__regles = new EcoreExecutorProperty(PhishguardPackage.Literals.POLITIQUE_DETECTION__REGLES, Types._PolitiqueDetection, 3);
		public static final ExecutorProperty _PolitiqueDetection__seuilDangereux = new EcoreExecutorProperty(PhishguardPackage.Literals.POLITIQUE_DETECTION__SEUIL_DANGEREUX, Types._PolitiqueDetection, 4);
		public static final ExecutorProperty _PolitiqueDetection__seuilSuspect = new EcoreExecutorProperty(PhishguardPackage.Literals.POLITIQUE_DETECTION__SEUIL_SUSPECT, Types._PolitiqueDetection, 5);

		public static final ExecutorProperty _Regle__action = new EcoreExecutorProperty(PhishguardPackage.Literals.REGLE__ACTION, Types._Regle, 0);
		public static final ExecutorProperty _Regle__conditions = new EcoreExecutorProperty(PhishguardPackage.Literals.REGLE__CONDITIONS, Types._Regle, 1);
		public static final ExecutorProperty _Regle__desactivee = new EcoreExecutorProperty(PhishguardPackage.Literals.REGLE__DESACTIVEE, Types._Regle, 2);
		public static final ExecutorProperty _Regle__description = new EcoreExecutorProperty(PhishguardPackage.Literals.REGLE__DESCRIPTION, Types._Regle, 3);
		public static final ExecutorProperty _Regle__name = new EcoreExecutorProperty(PhishguardPackage.Literals.REGLE__NAME, Types._Regle, 4);
		public static final ExecutorProperty _Regle__operateur = new EcoreExecutorProperty(PhishguardPackage.Literals.REGLE__OPERATEUR, Types._Regle, 5);
		public static final ExecutorProperty _Regle__score = new EcoreExecutorProperty(PhishguardPackage.Literals.REGLE__SCORE, Types._Regle, 6);
		public static final ExecutorProperty _Regle__severite = new EcoreExecutorProperty(PhishguardPackage.Literals.REGLE__SEVERITE, Types._Regle, 7);
		public static final ExecutorProperty _Regle__PolitiqueDetection__regles = new ExecutorPropertyWithImplementation("PolitiqueDetection", Types._Regle, 8, new EcoreLibraryOppositeProperty(PhishguardPackage.Literals.POLITIQUE_DETECTION__REGLES));
		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of PhishguardTables::Properties and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The fragments for all base types in depth order: OclAny first, OclSelf last.
	 */
	public static class TypeFragments {
		static {
			Init.initStart();
			Properties.init();
		}

		private static final ExecutorFragment /*@NonNull*/ [] _Action =
			{
				Fragments._Action__OclAny /* 0 */,
				Fragments._Action__OclElement /* 1 */,
				Fragments._Action__OclType /* 2 */,
				Fragments._Action__OclEnumeration /* 3 */,
				Fragments._Action__Action /* 4 */
			};
		private static final int /*@NonNull*/ [] __Action = { 1,1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _AdresseIP =
			{
				Fragments._AdresseIP__OclAny /* 0 */,
				Fragments._AdresseIP__OclElement /* 1 */,
				Fragments._AdresseIP__Condition /* 2 */,
				Fragments._AdresseIP__AdresseIP /* 3 */
			};
		private static final int /*@NonNull*/ [] __AdresseIP = { 1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _AgeDomaine =
			{
				Fragments._AgeDomaine__OclAny /* 0 */,
				Fragments._AgeDomaine__OclElement /* 1 */,
				Fragments._AgeDomaine__Condition /* 2 */,
				Fragments._AgeDomaine__AgeDomaine /* 3 */
			};
		private static final int /*@NonNull*/ [] __AgeDomaine = { 1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Condition =
			{
				Fragments._Condition__OclAny /* 0 */,
				Fragments._Condition__OclElement /* 1 */,
				Fragments._Condition__Condition /* 2 */
			};
		private static final int /*@NonNull*/ [] __Condition = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _ExtensionSuspecte =
			{
				Fragments._ExtensionSuspecte__OclAny /* 0 */,
				Fragments._ExtensionSuspecte__OclElement /* 1 */,
				Fragments._ExtensionSuspecte__Condition /* 2 */,
				Fragments._ExtensionSuspecte__ExtensionSuspecte /* 3 */
			};
		private static final int /*@NonNull*/ [] __ExtensionSuspecte = { 1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _ImitationMarque =
			{
				Fragments._ImitationMarque__OclAny /* 0 */,
				Fragments._ImitationMarque__OclElement /* 1 */,
				Fragments._ImitationMarque__Condition /* 2 */,
				Fragments._ImitationMarque__ImitationMarque /* 3 */
			};
		private static final int /*@NonNull*/ [] __ImitationMarque = { 1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _ListeMots =
			{
				Fragments._ListeMots__OclAny /* 0 */,
				Fragments._ListeMots__OclElement /* 1 */,
				Fragments._ListeMots__ListeMots /* 2 */
			};
		private static final int /*@NonNull*/ [] __ListeMots = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _ListeNoire =
			{
				Fragments._ListeNoire__OclAny /* 0 */,
				Fragments._ListeNoire__OclElement /* 1 */,
				Fragments._ListeNoire__Condition /* 2 */,
				Fragments._ListeNoire__ListeNoire /* 3 */
			};
		private static final int /*@NonNull*/ [] __ListeNoire = { 1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _LongueurUrl =
			{
				Fragments._LongueurUrl__OclAny /* 0 */,
				Fragments._LongueurUrl__OclElement /* 1 */,
				Fragments._LongueurUrl__Condition /* 2 */,
				Fragments._LongueurUrl__LongueurUrl /* 3 */
			};
		private static final int /*@NonNull*/ [] __LongueurUrl = { 1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Marque =
			{
				Fragments._Marque__OclAny /* 0 */,
				Fragments._Marque__OclElement /* 1 */,
				Fragments._Marque__Marque /* 2 */
			};
		private static final int /*@NonNull*/ [] __Marque = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _MotsDansUrl =
			{
				Fragments._MotsDansUrl__OclAny /* 0 */,
				Fragments._MotsDansUrl__OclElement /* 1 */,
				Fragments._MotsDansUrl__Condition /* 2 */,
				Fragments._MotsDansUrl__MotsDansUrl /* 3 */
			};
		private static final int /*@NonNull*/ [] __MotsDansUrl = { 1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Operateur =
			{
				Fragments._Operateur__OclAny /* 0 */,
				Fragments._Operateur__OclElement /* 1 */,
				Fragments._Operateur__OclType /* 2 */,
				Fragments._Operateur__OclEnumeration /* 3 */,
				Fragments._Operateur__Operateur /* 4 */
			};
		private static final int /*@NonNull*/ [] __Operateur = { 1,1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _PolitiqueDetection =
			{
				Fragments._PolitiqueDetection__OclAny /* 0 */,
				Fragments._PolitiqueDetection__OclElement /* 1 */,
				Fragments._PolitiqueDetection__PolitiqueDetection /* 2 */
			};
		private static final int /*@NonNull*/ [] __PolitiqueDetection = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Raccourcisseur =
			{
				Fragments._Raccourcisseur__OclAny /* 0 */,
				Fragments._Raccourcisseur__OclElement /* 1 */,
				Fragments._Raccourcisseur__Condition /* 2 */,
				Fragments._Raccourcisseur__Raccourcisseur /* 3 */
			};
		private static final int /*@NonNull*/ [] __Raccourcisseur = { 1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Regle =
			{
				Fragments._Regle__OclAny /* 0 */,
				Fragments._Regle__OclElement /* 1 */,
				Fragments._Regle__Regle /* 2 */
			};
		private static final int /*@NonNull*/ [] __Regle = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _SansHttps =
			{
				Fragments._SansHttps__OclAny /* 0 */,
				Fragments._SansHttps__OclElement /* 1 */,
				Fragments._SansHttps__Condition /* 2 */,
				Fragments._SansHttps__SansHttps /* 3 */
			};
		private static final int /*@NonNull*/ [] __SansHttps = { 1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Severite =
			{
				Fragments._Severite__OclAny /* 0 */,
				Fragments._Severite__OclElement /* 1 */,
				Fragments._Severite__OclType /* 2 */,
				Fragments._Severite__OclEnumeration /* 3 */,
				Fragments._Severite__Severite /* 4 */
			};
		private static final int /*@NonNull*/ [] __Severite = { 1,1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _SourceListe =
			{
				Fragments._SourceListe__OclAny /* 0 */,
				Fragments._SourceListe__OclElement /* 1 */,
				Fragments._SourceListe__OclType /* 2 */,
				Fragments._SourceListe__OclEnumeration /* 3 */,
				Fragments._SourceListe__SourceListe /* 4 */
			};
		private static final int /*@NonNull*/ [] __SourceListe = { 1,1,1,1,1 };

		/**
		 *	Install the fragment descriptors in the class descriptors.
		 */
		static {
			Types._Action.initFragments(_Action, __Action);
			Types._AdresseIP.initFragments(_AdresseIP, __AdresseIP);
			Types._AgeDomaine.initFragments(_AgeDomaine, __AgeDomaine);
			Types._Condition.initFragments(_Condition, __Condition);
			Types._ExtensionSuspecte.initFragments(_ExtensionSuspecte, __ExtensionSuspecte);
			Types._ImitationMarque.initFragments(_ImitationMarque, __ImitationMarque);
			Types._ListeMots.initFragments(_ListeMots, __ListeMots);
			Types._ListeNoire.initFragments(_ListeNoire, __ListeNoire);
			Types._LongueurUrl.initFragments(_LongueurUrl, __LongueurUrl);
			Types._Marque.initFragments(_Marque, __Marque);
			Types._MotsDansUrl.initFragments(_MotsDansUrl, __MotsDansUrl);
			Types._Operateur.initFragments(_Operateur, __Operateur);
			Types._PolitiqueDetection.initFragments(_PolitiqueDetection, __PolitiqueDetection);
			Types._Raccourcisseur.initFragments(_Raccourcisseur, __Raccourcisseur);
			Types._Regle.initFragments(_Regle, __Regle);
			Types._SansHttps.initFragments(_SansHttps, __SansHttps);
			Types._Severite.initFragments(_Severite, __Severite);
			Types._SourceListe.initFragments(_SourceListe, __SourceListe);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of PhishguardTables::TypeFragments and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The lists of local operations or local operation overrides for each fragment of each type.
	 */
	public static class FragmentOperations {
		static {
			Init.initStart();
			TypeFragments.init();
		}

		private static final ExecutorOperation /*@NonNull*/ [] _Action__Action = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Action__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Action__OclElement = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances() */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Action__OclEnumeration = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Action__OclType = {
			OCLstdlibTables.Operations._OclType__conformsTo /* conformsTo(OclType[?]) */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _AdresseIP__AdresseIP = {};
		private static final ExecutorOperation /*@NonNull*/ [] _AdresseIP__Condition = {};
		private static final ExecutorOperation /*@NonNull*/ [] _AdresseIP__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _AdresseIP__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances() */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _AgeDomaine__AgeDomaine = {};
		private static final ExecutorOperation /*@NonNull*/ [] _AgeDomaine__Condition = {};
		private static final ExecutorOperation /*@NonNull*/ [] _AgeDomaine__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _AgeDomaine__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances() */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Condition__Condition = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Condition__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Condition__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances() */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _ExtensionSuspecte__ExtensionSuspecte = {};
		private static final ExecutorOperation /*@NonNull*/ [] _ExtensionSuspecte__Condition = {};
		private static final ExecutorOperation /*@NonNull*/ [] _ExtensionSuspecte__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _ExtensionSuspecte__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances() */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _ImitationMarque__ImitationMarque = {};
		private static final ExecutorOperation /*@NonNull*/ [] _ImitationMarque__Condition = {};
		private static final ExecutorOperation /*@NonNull*/ [] _ImitationMarque__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _ImitationMarque__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances() */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _ListeMots__ListeMots = {};
		private static final ExecutorOperation /*@NonNull*/ [] _ListeMots__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _ListeMots__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances() */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _ListeNoire__ListeNoire = {};
		private static final ExecutorOperation /*@NonNull*/ [] _ListeNoire__Condition = {};
		private static final ExecutorOperation /*@NonNull*/ [] _ListeNoire__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _ListeNoire__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances() */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _LongueurUrl__LongueurUrl = {};
		private static final ExecutorOperation /*@NonNull*/ [] _LongueurUrl__Condition = {};
		private static final ExecutorOperation /*@NonNull*/ [] _LongueurUrl__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _LongueurUrl__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances() */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Marque__Marque = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Marque__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Marque__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances() */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _MotsDansUrl__MotsDansUrl = {};
		private static final ExecutorOperation /*@NonNull*/ [] _MotsDansUrl__Condition = {};
		private static final ExecutorOperation /*@NonNull*/ [] _MotsDansUrl__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _MotsDansUrl__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances() */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Operateur__Operateur = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Operateur__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Operateur__OclElement = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances() */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Operateur__OclEnumeration = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Operateur__OclType = {
			OCLstdlibTables.Operations._OclType__conformsTo /* conformsTo(OclType[?]) */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _PolitiqueDetection__PolitiqueDetection = {};
		private static final ExecutorOperation /*@NonNull*/ [] _PolitiqueDetection__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _PolitiqueDetection__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances() */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Raccourcisseur__Raccourcisseur = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Raccourcisseur__Condition = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Raccourcisseur__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Raccourcisseur__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances() */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Regle__Regle = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Regle__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Regle__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances() */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _SansHttps__SansHttps = {};
		private static final ExecutorOperation /*@NonNull*/ [] _SansHttps__Condition = {};
		private static final ExecutorOperation /*@NonNull*/ [] _SansHttps__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _SansHttps__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances() */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Severite__Severite = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Severite__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Severite__OclElement = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances() */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Severite__OclEnumeration = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Severite__OclType = {
			OCLstdlibTables.Operations._OclType__conformsTo /* conformsTo(OclType[?]) */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _SourceListe__SourceListe = {};
		private static final ExecutorOperation /*@NonNull*/ [] _SourceListe__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _SourceListe__OclElement = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances() */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _SourceListe__OclEnumeration = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _SourceListe__OclType = {
			OCLstdlibTables.Operations._OclType__conformsTo /* conformsTo(OclType[?]) */
		};

		/*
		 *	Install the operation descriptors in the fragment descriptors.
		 */
		static {
			Fragments._Action__Action.initOperations(_Action__Action);
			Fragments._Action__OclAny.initOperations(_Action__OclAny);
			Fragments._Action__OclElement.initOperations(_Action__OclElement);
			Fragments._Action__OclEnumeration.initOperations(_Action__OclEnumeration);
			Fragments._Action__OclType.initOperations(_Action__OclType);

			Fragments._AdresseIP__AdresseIP.initOperations(_AdresseIP__AdresseIP);
			Fragments._AdresseIP__Condition.initOperations(_AdresseIP__Condition);
			Fragments._AdresseIP__OclAny.initOperations(_AdresseIP__OclAny);
			Fragments._AdresseIP__OclElement.initOperations(_AdresseIP__OclElement);

			Fragments._AgeDomaine__AgeDomaine.initOperations(_AgeDomaine__AgeDomaine);
			Fragments._AgeDomaine__Condition.initOperations(_AgeDomaine__Condition);
			Fragments._AgeDomaine__OclAny.initOperations(_AgeDomaine__OclAny);
			Fragments._AgeDomaine__OclElement.initOperations(_AgeDomaine__OclElement);

			Fragments._Condition__Condition.initOperations(_Condition__Condition);
			Fragments._Condition__OclAny.initOperations(_Condition__OclAny);
			Fragments._Condition__OclElement.initOperations(_Condition__OclElement);

			Fragments._ExtensionSuspecte__Condition.initOperations(_ExtensionSuspecte__Condition);
			Fragments._ExtensionSuspecte__ExtensionSuspecte.initOperations(_ExtensionSuspecte__ExtensionSuspecte);
			Fragments._ExtensionSuspecte__OclAny.initOperations(_ExtensionSuspecte__OclAny);
			Fragments._ExtensionSuspecte__OclElement.initOperations(_ExtensionSuspecte__OclElement);

			Fragments._ImitationMarque__Condition.initOperations(_ImitationMarque__Condition);
			Fragments._ImitationMarque__ImitationMarque.initOperations(_ImitationMarque__ImitationMarque);
			Fragments._ImitationMarque__OclAny.initOperations(_ImitationMarque__OclAny);
			Fragments._ImitationMarque__OclElement.initOperations(_ImitationMarque__OclElement);

			Fragments._ListeMots__ListeMots.initOperations(_ListeMots__ListeMots);
			Fragments._ListeMots__OclAny.initOperations(_ListeMots__OclAny);
			Fragments._ListeMots__OclElement.initOperations(_ListeMots__OclElement);

			Fragments._ListeNoire__Condition.initOperations(_ListeNoire__Condition);
			Fragments._ListeNoire__ListeNoire.initOperations(_ListeNoire__ListeNoire);
			Fragments._ListeNoire__OclAny.initOperations(_ListeNoire__OclAny);
			Fragments._ListeNoire__OclElement.initOperations(_ListeNoire__OclElement);

			Fragments._LongueurUrl__Condition.initOperations(_LongueurUrl__Condition);
			Fragments._LongueurUrl__LongueurUrl.initOperations(_LongueurUrl__LongueurUrl);
			Fragments._LongueurUrl__OclAny.initOperations(_LongueurUrl__OclAny);
			Fragments._LongueurUrl__OclElement.initOperations(_LongueurUrl__OclElement);

			Fragments._Marque__Marque.initOperations(_Marque__Marque);
			Fragments._Marque__OclAny.initOperations(_Marque__OclAny);
			Fragments._Marque__OclElement.initOperations(_Marque__OclElement);

			Fragments._MotsDansUrl__Condition.initOperations(_MotsDansUrl__Condition);
			Fragments._MotsDansUrl__MotsDansUrl.initOperations(_MotsDansUrl__MotsDansUrl);
			Fragments._MotsDansUrl__OclAny.initOperations(_MotsDansUrl__OclAny);
			Fragments._MotsDansUrl__OclElement.initOperations(_MotsDansUrl__OclElement);

			Fragments._Operateur__OclAny.initOperations(_Operateur__OclAny);
			Fragments._Operateur__OclElement.initOperations(_Operateur__OclElement);
			Fragments._Operateur__OclEnumeration.initOperations(_Operateur__OclEnumeration);
			Fragments._Operateur__OclType.initOperations(_Operateur__OclType);
			Fragments._Operateur__Operateur.initOperations(_Operateur__Operateur);

			Fragments._PolitiqueDetection__OclAny.initOperations(_PolitiqueDetection__OclAny);
			Fragments._PolitiqueDetection__OclElement.initOperations(_PolitiqueDetection__OclElement);
			Fragments._PolitiqueDetection__PolitiqueDetection.initOperations(_PolitiqueDetection__PolitiqueDetection);

			Fragments._Raccourcisseur__Condition.initOperations(_Raccourcisseur__Condition);
			Fragments._Raccourcisseur__OclAny.initOperations(_Raccourcisseur__OclAny);
			Fragments._Raccourcisseur__OclElement.initOperations(_Raccourcisseur__OclElement);
			Fragments._Raccourcisseur__Raccourcisseur.initOperations(_Raccourcisseur__Raccourcisseur);

			Fragments._Regle__OclAny.initOperations(_Regle__OclAny);
			Fragments._Regle__OclElement.initOperations(_Regle__OclElement);
			Fragments._Regle__Regle.initOperations(_Regle__Regle);

			Fragments._SansHttps__Condition.initOperations(_SansHttps__Condition);
			Fragments._SansHttps__OclAny.initOperations(_SansHttps__OclAny);
			Fragments._SansHttps__OclElement.initOperations(_SansHttps__OclElement);
			Fragments._SansHttps__SansHttps.initOperations(_SansHttps__SansHttps);

			Fragments._Severite__OclAny.initOperations(_Severite__OclAny);
			Fragments._Severite__OclElement.initOperations(_Severite__OclElement);
			Fragments._Severite__OclEnumeration.initOperations(_Severite__OclEnumeration);
			Fragments._Severite__OclType.initOperations(_Severite__OclType);
			Fragments._Severite__Severite.initOperations(_Severite__Severite);

			Fragments._SourceListe__OclAny.initOperations(_SourceListe__OclAny);
			Fragments._SourceListe__OclElement.initOperations(_SourceListe__OclElement);
			Fragments._SourceListe__OclEnumeration.initOperations(_SourceListe__OclEnumeration);
			Fragments._SourceListe__OclType.initOperations(_SourceListe__OclType);
			Fragments._SourceListe__SourceListe.initOperations(_SourceListe__SourceListe);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of PhishguardTables::FragmentOperations and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The lists of local properties for the local fragment of each type.
	 */
	public static class FragmentProperties {
		static {
			Init.initStart();
			FragmentOperations.init();
		}

		private static final ExecutorProperty /*@NonNull*/ [] _Action = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _AdresseIP = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _AgeDomaine = {
			PhishguardTables.Properties._AgeDomaine__joursMax,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Condition = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _ExtensionSuspecte = {
			PhishguardTables.Properties._ExtensionSuspecte__extensions,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _ImitationMarque = {
			PhishguardTables.Properties._ImitationMarque__distanceMax,
			PhishguardTables.Properties._ImitationMarque__marque,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _ListeMots = {
			PhishguardTables.Properties._ListeMots__mots,
			PhishguardTables.Properties._ListeMots__name,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _ListeNoire = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			PhishguardTables.Properties._ListeNoire__source
		};

		private static final ExecutorProperty /*@NonNull*/ [] _LongueurUrl = {
			PhishguardTables.Properties._LongueurUrl__max,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Marque = {
			PhishguardTables.Properties._Marque__domainesOfficiels,
			PhishguardTables.Properties._Marque__libelle,
			PhishguardTables.Properties._Marque__name,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _MotsDansUrl = {
			PhishguardTables.Properties._MotsDansUrl__liste,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Operateur = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _PolitiqueDetection = {
			PhishguardTables.Properties._PolitiqueDetection__listes,
			PhishguardTables.Properties._PolitiqueDetection__marques,
			PhishguardTables.Properties._PolitiqueDetection__name,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			PhishguardTables.Properties._PolitiqueDetection__regles,
			PhishguardTables.Properties._PolitiqueDetection__seuilDangereux,
			PhishguardTables.Properties._PolitiqueDetection__seuilSuspect
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Raccourcisseur = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Regle = {
			PhishguardTables.Properties._Regle__action,
			PhishguardTables.Properties._Regle__conditions,
			PhishguardTables.Properties._Regle__desactivee,
			PhishguardTables.Properties._Regle__description,
			PhishguardTables.Properties._Regle__name,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			PhishguardTables.Properties._Regle__operateur,
			PhishguardTables.Properties._Regle__score,
			PhishguardTables.Properties._Regle__severite
		};

		private static final ExecutorProperty /*@NonNull*/ [] _SansHttps = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Severite = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _SourceListe = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		/**
		 *	Install the property descriptors in the fragment descriptors.
		 */
		static {
			Fragments._Action__Action.initProperties(_Action);
			Fragments._AdresseIP__AdresseIP.initProperties(_AdresseIP);
			Fragments._AgeDomaine__AgeDomaine.initProperties(_AgeDomaine);
			Fragments._Condition__Condition.initProperties(_Condition);
			Fragments._ExtensionSuspecte__ExtensionSuspecte.initProperties(_ExtensionSuspecte);
			Fragments._ImitationMarque__ImitationMarque.initProperties(_ImitationMarque);
			Fragments._ListeMots__ListeMots.initProperties(_ListeMots);
			Fragments._ListeNoire__ListeNoire.initProperties(_ListeNoire);
			Fragments._LongueurUrl__LongueurUrl.initProperties(_LongueurUrl);
			Fragments._Marque__Marque.initProperties(_Marque);
			Fragments._MotsDansUrl__MotsDansUrl.initProperties(_MotsDansUrl);
			Fragments._Operateur__Operateur.initProperties(_Operateur);
			Fragments._PolitiqueDetection__PolitiqueDetection.initProperties(_PolitiqueDetection);
			Fragments._Raccourcisseur__Raccourcisseur.initProperties(_Raccourcisseur);
			Fragments._Regle__Regle.initProperties(_Regle);
			Fragments._SansHttps__SansHttps.initProperties(_SansHttps);
			Fragments._Severite__Severite.initProperties(_Severite);
			Fragments._SourceListe__SourceListe.initProperties(_SourceListe);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of PhishguardTables::FragmentProperties and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The lists of enumeration literals for each enumeration.
	 */
	public static class EnumerationLiterals {
		static {
			Init.initStart();
			FragmentProperties.init();
		}

		public static final EcoreExecutorEnumerationLiteral _Action__JOURNALISER = new EcoreExecutorEnumerationLiteral(PhishguardPackage.Literals.ACTION.getEEnumLiteral("JOURNALISER"), Types._Action, 0);
		public static final EcoreExecutorEnumerationLiteral _Action__ALERTER = new EcoreExecutorEnumerationLiteral(PhishguardPackage.Literals.ACTION.getEEnumLiteral("ALERTER"), Types._Action, 1);
		public static final EcoreExecutorEnumerationLiteral _Action__BLOQUER = new EcoreExecutorEnumerationLiteral(PhishguardPackage.Literals.ACTION.getEEnumLiteral("BLOQUER"), Types._Action, 2);
		private static final EcoreExecutorEnumerationLiteral /*@NonNull*/ [] _Action = {
			_Action__JOURNALISER,
			_Action__ALERTER,
			_Action__BLOQUER
		};

		public static final EcoreExecutorEnumerationLiteral _Operateur__ET = new EcoreExecutorEnumerationLiteral(PhishguardPackage.Literals.OPERATEUR.getEEnumLiteral("ET"), Types._Operateur, 0);
		public static final EcoreExecutorEnumerationLiteral _Operateur__OU = new EcoreExecutorEnumerationLiteral(PhishguardPackage.Literals.OPERATEUR.getEEnumLiteral("OU"), Types._Operateur, 1);
		private static final EcoreExecutorEnumerationLiteral /*@NonNull*/ [] _Operateur = {
			_Operateur__ET,
			_Operateur__OU
		};

		public static final EcoreExecutorEnumerationLiteral _Severite__FAIBLE = new EcoreExecutorEnumerationLiteral(PhishguardPackage.Literals.SEVERITE.getEEnumLiteral("FAIBLE"), Types._Severite, 0);
		public static final EcoreExecutorEnumerationLiteral _Severite__MOYENNE = new EcoreExecutorEnumerationLiteral(PhishguardPackage.Literals.SEVERITE.getEEnumLiteral("MOYENNE"), Types._Severite, 1);
		public static final EcoreExecutorEnumerationLiteral _Severite__ELEVEE = new EcoreExecutorEnumerationLiteral(PhishguardPackage.Literals.SEVERITE.getEEnumLiteral("ELEVEE"), Types._Severite, 2);
		public static final EcoreExecutorEnumerationLiteral _Severite__CRITIQUE = new EcoreExecutorEnumerationLiteral(PhishguardPackage.Literals.SEVERITE.getEEnumLiteral("CRITIQUE"), Types._Severite, 3);
		private static final EcoreExecutorEnumerationLiteral /*@NonNull*/ [] _Severite = {
			_Severite__FAIBLE,
			_Severite__MOYENNE,
			_Severite__ELEVEE,
			_Severite__CRITIQUE
		};

		public static final EcoreExecutorEnumerationLiteral _SourceListe__PHISHTANK = new EcoreExecutorEnumerationLiteral(PhishguardPackage.Literals.SOURCE_LISTE.getEEnumLiteral("PHISHTANK"), Types._SourceListe, 0);
		public static final EcoreExecutorEnumerationLiteral _SourceListe__OPENPHISH = new EcoreExecutorEnumerationLiteral(PhishguardPackage.Literals.SOURCE_LISTE.getEEnumLiteral("OPENPHISH"), Types._SourceListe, 1);
		public static final EcoreExecutorEnumerationLiteral _SourceListe__URLHAUS = new EcoreExecutorEnumerationLiteral(PhishguardPackage.Literals.SOURCE_LISTE.getEEnumLiteral("URLHAUS"), Types._SourceListe, 2);
		public static final EcoreExecutorEnumerationLiteral _SourceListe__INTERNE = new EcoreExecutorEnumerationLiteral(PhishguardPackage.Literals.SOURCE_LISTE.getEEnumLiteral("INTERNE"), Types._SourceListe, 3);
		private static final EcoreExecutorEnumerationLiteral /*@NonNull*/ [] _SourceListe = {
			_SourceListe__PHISHTANK,
			_SourceListe__OPENPHISH,
			_SourceListe__URLHAUS,
			_SourceListe__INTERNE
		};

		/**
		 *	Install the enumeration literals in the enumerations.
		 */
		static {
			Types._Action.initLiterals(_Action);
			Types._Operateur.initLiterals(_Operateur);
			Types._Severite.initLiterals(_Severite);
			Types._SourceListe.initLiterals(_SourceListe);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of PhishguardTables::EnumerationLiterals and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 * The multiple packages above avoid problems with the Java 65536 byte limit but introduce a difficulty in ensuring that
	 * static construction occurs in the disciplined order of the packages when construction may start in any of the packages.
	 * The problem is resolved by ensuring that the static construction of each package first initializes its immediate predecessor.
	 * On completion of predecessor initialization, the residual packages are initialized by starting an initialization in the last package.
	 * This class maintains a count so that the various predecessors can distinguish whether they are the starting point and so
	 * ensure that residual construction occurs just once after all predecessors.
	 */
	private static class Init {
		/**
		 * Counter of nested static constructions. On return to zero residual construction starts. -ve once residual construction started.
		 */
		private static int initCount = 0;

		/**
		 * Invoked at the start of a static construction to defer residual construction until primary constructions complete.
		 */
		private static void initStart() {
			if (initCount >= 0) {
				initCount++;
			}
		}

		/**
		 * Invoked at the end of a static construction to activate residual construction once primary constructions complete.
		 */
		private static void initEnd() {
			if (initCount > 0) {
				if (--initCount == 0) {
					initCount = -1;
					EnumerationLiterals.init();
				}
			}
		}
	}

	static {
		Init.initEnd();
	}

	/*
	 * Force initialization of outer fields. Inner fields are lazily initialized.
	 */
	public static void init() {
		new PhishguardTables();
	}

	private PhishguardTables() {
		super(PhishguardPackage.eNS_URI);
	}
}
