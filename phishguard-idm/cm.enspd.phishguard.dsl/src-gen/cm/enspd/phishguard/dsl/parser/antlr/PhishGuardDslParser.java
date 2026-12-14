/*
 * Généré par Xtext 2.31.0
 */
package cm.enspd.phishguard.dsl.parser.antlr;

import cm.enspd.phishguard.dsl.parser.antlr.internal.InternalPhishGuardDslParser;
import cm.enspd.phishguard.dsl.services.PhishGuardDslGrammarAccess;
import com.google.inject.Inject;
import org.eclipse.xtext.parser.antlr.AbstractAntlrParser;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;

public class PhishGuardDslParser extends AbstractAntlrParser {

	@Inject
	private PhishGuardDslGrammarAccess grammarAccess;

	@Override
	protected void setInitialHiddenTokens(XtextTokenStream tokenStream) {
		tokenStream.setInitialHiddenTokens("RULE_WS", "RULE_ML_COMMENT", "RULE_SL_COMMENT");
	}
	

	@Override
	protected InternalPhishGuardDslParser createParser(XtextTokenStream stream) {
		return new InternalPhishGuardDslParser(stream, getGrammarAccess());
	}

	@Override 
	protected String getDefaultRuleName() {
		return "PolitiqueDetection";
	}

	public PhishGuardDslGrammarAccess getGrammarAccess() {
		return this.grammarAccess;
	}

	public void setGrammarAccess(PhishGuardDslGrammarAccess grammarAccess) {
		this.grammarAccess = grammarAccess;
	}
}
