/*
 * Généré par Xtext 2.31.0
 */
package cm.enspd.phishguard.dsl.ide;

import cm.enspd.phishguard.dsl.PhishGuardDslRuntimeModule;
import cm.enspd.phishguard.dsl.PhishGuardDslStandaloneSetup;
import com.google.inject.Guice;
import com.google.inject.Injector;
import org.eclipse.xtext.util.Modules2;

/**
 * Initialization support for running Xtext languages as language servers.
 */
public class PhishGuardDslIdeSetup extends PhishGuardDslStandaloneSetup {

	@Override
	public Injector createInjector() {
		return Guice.createInjector(Modules2.mixin(new PhishGuardDslRuntimeModule(), new PhishGuardDslIdeModule()));
	}
	
}
