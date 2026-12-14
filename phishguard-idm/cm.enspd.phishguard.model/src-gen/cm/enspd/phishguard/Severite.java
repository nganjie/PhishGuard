/**
 */
package cm.enspd.phishguard;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>Severite</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * @see cm.enspd.phishguard.PhishguardPackage#getSeverite()
 * @model
 * @generated
 */
public enum Severite implements Enumerator {
	/**
	 * The '<em><b>FAIBLE</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #FAIBLE_VALUE
	 * @generated
	 * @ordered
	 */
	FAIBLE(0, "FAIBLE", "FAIBLE"),

	/**
	 * The '<em><b>MOYENNE</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #MOYENNE_VALUE
	 * @generated
	 * @ordered
	 */
	MOYENNE(1, "MOYENNE", "MOYENNE"),

	/**
	 * The '<em><b>ELEVEE</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #ELEVEE_VALUE
	 * @generated
	 * @ordered
	 */
	ELEVEE(2, "ELEVEE", "ELEVEE"),

	/**
	 * The '<em><b>CRITIQUE</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #CRITIQUE_VALUE
	 * @generated
	 * @ordered
	 */
	CRITIQUE(3, "CRITIQUE", "CRITIQUE");

	/**
	 * The '<em><b>FAIBLE</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #FAIBLE
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int FAIBLE_VALUE = 0;

	/**
	 * The '<em><b>MOYENNE</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #MOYENNE
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int MOYENNE_VALUE = 1;

	/**
	 * The '<em><b>ELEVEE</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #ELEVEE
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int ELEVEE_VALUE = 2;

	/**
	 * The '<em><b>CRITIQUE</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #CRITIQUE
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int CRITIQUE_VALUE = 3;

	/**
	 * An array of all the '<em><b>Severite</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final Severite[] VALUES_ARRAY =
		new Severite[] {
			FAIBLE,
			MOYENNE,
			ELEVEE,
			CRITIQUE,
		};

	/**
	 * A public read-only list of all the '<em><b>Severite</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<Severite> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>Severite</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static Severite get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			Severite result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Severite</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static Severite getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			Severite result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Severite</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static Severite get(int value) {
		switch (value) {
			case FAIBLE_VALUE: return FAIBLE;
			case MOYENNE_VALUE: return MOYENNE;
			case ELEVEE_VALUE: return ELEVEE;
			case CRITIQUE_VALUE: return CRITIQUE;
		}
		return null;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final int value;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final String name;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final String literal;

	/**
	 * Only this class can construct instances.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private Severite(int value, String name, String literal) {
		this.value = value;
		this.name = name;
		this.literal = literal;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getValue() {
	  return value;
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
	public String getLiteral() {
	  return literal;
	}

	/**
	 * Returns the literal value of the enumerator, which is its string representation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		return literal;
	}
	
} //Severite
