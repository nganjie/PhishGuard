/*
 * Généré par Xtext 2.31.0
 */
package cm.enspd.phishguard.dsl.parser.antlr;

import java.io.InputStream;
import org.eclipse.xtext.parser.antlr.IAntlrTokenFileProvider;

public class PhishGuardDslAntlrTokenFileProvider implements IAntlrTokenFileProvider {

	@Override
	public InputStream getAntlrTokenFile() {
		ClassLoader classLoader = getClass().getClassLoader();
		return classLoader.getResourceAsStream("cm/enspd/phishguard/dsl/parser/antlr/internal/InternalPhishGuardDsl.tokens");
	}
}
