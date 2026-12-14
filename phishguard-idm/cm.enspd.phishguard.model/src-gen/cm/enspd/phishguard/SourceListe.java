/**
 */
package cm.enspd.phishguard;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>Source Liste</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * @see cm.enspd.phishguard.PhishguardPackage#getSourceListe()
 * @model
 * @generated
 */
public enum SourceListe implements Enumerator {
	/**
	 * The '<em><b>PHISHTANK</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #PHISHTANK_VALUE
	 * @generated
	 * @ordered
	 */
	PHISHTANK(0, "PHISHTANK", "PHISHTANK"),

	/**
	 * The '<em><b>OPENPHISH</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #OPENPHISH_VALUE
	 * @generated
	 * @ordered
	 */
	OPENPHISH(1, "OPENPHISH", "OPENPHISH"),

	/**
	 * The '<em><b>URLHAUS</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #URLHAUS_VALUE
	 * @generated
	 * @ordered
	 */
	URLHAUS(2, "URLHAUS", "URLHAUS"),

	/**
	 * The '<em><b>INTERNE</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #INTERNE_VALUE
	 * @generated
	 * @ordered
	 */
	INTERNE(3, "INTERNE", "INTERNE");

	/**
	 * The '<em><b>PHISHTANK</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #PHISHTANK
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int PHISHTANK_VALUE = 0;

	/**
	 * The '<em><b>OPENPHISH</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #OPENPHISH
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int OPENPHISH_VALUE = 1;

	/**
	 * The '<em><b>URLHAUS</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #URLHAUS
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int URLHAUS_VALUE = 2;

	/**
	 * The '<em><b>INTERNE</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #INTERNE
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int INTERNE_VALUE = 3;

	/**
	 * An array of all the '<em><b>Source Liste</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final SourceListe[] VALUES_ARRAY =
		new SourceListe[] {
			PHISHTANK,
			OPENPHISH,
			URLHAUS,
			INTERNE,
		};

	/**
	 * A public read-only list of all the '<em><b>Source Liste</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<SourceListe> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>Source Liste</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static SourceListe get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			SourceListe result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Source Liste</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static SourceListe getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			SourceListe result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Source Liste</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static SourceListe get(int value) {
		switch (value) {
			case PHISHTANK_VALUE: return PHISHTANK;
			case OPENPHISH_VALUE: return OPENPHISH;
			case URLHAUS_VALUE: return URLHAUS;
			case INTERNE_VALUE: return INTERNE;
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
	private SourceListe(int value, String name, String literal) {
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
	
} //SourceListe
