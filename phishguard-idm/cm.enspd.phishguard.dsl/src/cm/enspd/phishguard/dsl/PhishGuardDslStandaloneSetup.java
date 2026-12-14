/*
 * Généré par Xtext 2.31.0
 */
package cm.enspd.phishguard.dsl;


/**
 * Initialization support for running Xtext languages without Equinox extension registry.
 */
public class PhishGuardDslStandaloneSetup extends PhishGuardDslStandaloneSetupGenerated {

	public static void doSetup() {
		new PhishGuardDslStandaloneSetup().createInjectorAndDoEMFRegistration();
	}
}
