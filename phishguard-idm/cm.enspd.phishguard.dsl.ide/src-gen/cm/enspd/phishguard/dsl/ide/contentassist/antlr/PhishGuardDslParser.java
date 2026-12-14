/*
 * Généré par Xtext 2.31.0
 */
package cm.enspd.phishguard.dsl.ide.contentassist.antlr;

import cm.enspd.phishguard.dsl.ide.contentassist.antlr.internal.InternalPhishGuardDslParser;
import cm.enspd.phishguard.dsl.services.PhishGuardDslGrammarAccess;
import com.google.common.collect.ImmutableMap;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.Map;
import org.eclipse.xtext.AbstractElement;
import org.eclipse.xtext.ide.editor.contentassist.antlr.AbstractContentAssistParser;

public class PhishGuardDslParser extends AbstractContentAssistParser {

	@Singleton
	public static final class NameMappings {
		
		private final Map<AbstractElement, String> mappings;
		
		@Inject
		public NameMappings(PhishGuardDslGrammarAccess grammarAccess) {
			ImmutableMap.Builder<AbstractElement, String> builder = ImmutableMap.builder();
			init(builder, grammarAccess);
			this.mappings = builder.build();
		}
		
		public String getRuleName(AbstractElement element) {
			return mappings.get(element);
		}
		
		private static void init(ImmutableMap.Builder<AbstractElement, String> builder, PhishGuardDslGrammarAccess grammarAccess) {
			builder.put(grammarAccess.getPolitiqueDetectionAccess().getAlternatives_8(), "rule__PolitiqueDetection__Alternatives_8");
			builder.put(grammarAccess.getConditionAccess().getAlternatives(), "rule__Condition__Alternatives");
			builder.put(grammarAccess.getOperateurAccess().getAlternatives(), "rule__Operateur__Alternatives");
			builder.put(grammarAccess.getSeveriteAccess().getAlternatives(), "rule__Severite__Alternatives");
			builder.put(grammarAccess.getActionAccess().getAlternatives(), "rule__Action__Alternatives");
			builder.put(grammarAccess.getSourceListeAccess().getAlternatives(), "rule__SourceListe__Alternatives");
			builder.put(grammarAccess.getPolitiqueDetectionAccess().getGroup(), "rule__PolitiqueDetection__Group__0");
			builder.put(grammarAccess.getMarqueAccess().getGroup(), "rule__Marque__Group__0");
			builder.put(grammarAccess.getMarqueAccess().getGroup_5(), "rule__Marque__Group_5__0");
			builder.put(grammarAccess.getListeMotsAccess().getGroup(), "rule__ListeMots__Group__0");
			builder.put(grammarAccess.getListeMotsAccess().getGroup_5(), "rule__ListeMots__Group_5__0");
			builder.put(grammarAccess.getRegleAccess().getGroup(), "rule__Regle__Group__0");
			builder.put(grammarAccess.getRegleAccess().getGroup_4(), "rule__Regle__Group_4__0");
			builder.put(grammarAccess.getImitationMarqueAccess().getGroup(), "rule__ImitationMarque__Group__0");
			builder.put(grammarAccess.getImitationMarqueAccess().getGroup_2(), "rule__ImitationMarque__Group_2__0");
			builder.put(grammarAccess.getAgeDomaineAccess().getGroup(), "rule__AgeDomaine__Group__0");
			builder.put(grammarAccess.getExtensionSuspecteAccess().getGroup(), "rule__ExtensionSuspecte__Group__0");
			builder.put(grammarAccess.getExtensionSuspecteAccess().getGroup_3(), "rule__ExtensionSuspecte__Group_3__0");
			builder.put(grammarAccess.getMotsDansUrlAccess().getGroup(), "rule__MotsDansUrl__Group__0");
			builder.put(grammarAccess.getSansHttpsAccess().getGroup(), "rule__SansHttps__Group__0");
			builder.put(grammarAccess.getAdresseIPAccess().getGroup(), "rule__AdresseIP__Group__0");
			builder.put(grammarAccess.getLongueurUrlAccess().getGroup(), "rule__LongueurUrl__Group__0");
			builder.put(grammarAccess.getRaccourcisseurAccess().getGroup(), "rule__Raccourcisseur__Group__0");
			builder.put(grammarAccess.getListeNoireAccess().getGroup(), "rule__ListeNoire__Group__0");
			builder.put(grammarAccess.getPolitiqueDetectionAccess().getNameAssignment_1(), "rule__PolitiqueDetection__NameAssignment_1");
			builder.put(grammarAccess.getPolitiqueDetectionAccess().getSeuilSuspectAssignment_5(), "rule__PolitiqueDetection__SeuilSuspectAssignment_5");
			builder.put(grammarAccess.getPolitiqueDetectionAccess().getSeuilDangereuxAssignment_7(), "rule__PolitiqueDetection__SeuilDangereuxAssignment_7");
			builder.put(grammarAccess.getPolitiqueDetectionAccess().getMarquesAssignment_8_0(), "rule__PolitiqueDetection__MarquesAssignment_8_0");
			builder.put(grammarAccess.getPolitiqueDetectionAccess().getListesAssignment_8_1(), "rule__PolitiqueDetection__ListesAssignment_8_1");
			builder.put(grammarAccess.getPolitiqueDetectionAccess().getReglesAssignment_9(), "rule__PolitiqueDetection__ReglesAssignment_9");
			builder.put(grammarAccess.getMarqueAccess().getNameAssignment_1(), "rule__Marque__NameAssignment_1");
			builder.put(grammarAccess.getMarqueAccess().getLibelleAssignment_2(), "rule__Marque__LibelleAssignment_2");
			builder.put(grammarAccess.getMarqueAccess().getDomainesOfficielsAssignment_4(), "rule__Marque__DomainesOfficielsAssignment_4");
			builder.put(grammarAccess.getMarqueAccess().getDomainesOfficielsAssignment_5_1(), "rule__Marque__DomainesOfficielsAssignment_5_1");
			builder.put(grammarAccess.getListeMotsAccess().getNameAssignment_1(), "rule__ListeMots__NameAssignment_1");
			builder.put(grammarAccess.getListeMotsAccess().getMotsAssignment_4(), "rule__ListeMots__MotsAssignment_4");
			builder.put(grammarAccess.getListeMotsAccess().getMotsAssignment_5_1(), "rule__ListeMots__MotsAssignment_5_1");
			builder.put(grammarAccess.getRegleAccess().getNameAssignment_1(), "rule__Regle__NameAssignment_1");
			builder.put(grammarAccess.getRegleAccess().getDesactiveeAssignment_2(), "rule__Regle__DesactiveeAssignment_2");
			builder.put(grammarAccess.getRegleAccess().getDescriptionAssignment_4_1(), "rule__Regle__DescriptionAssignment_4_1");
			builder.put(grammarAccess.getRegleAccess().getOperateurAssignment_6(), "rule__Regle__OperateurAssignment_6");
			builder.put(grammarAccess.getRegleAccess().getConditionsAssignment_8(), "rule__Regle__ConditionsAssignment_8");
			builder.put(grammarAccess.getRegleAccess().getScoreAssignment_12(), "rule__Regle__ScoreAssignment_12");
			builder.put(grammarAccess.getRegleAccess().getSeveriteAssignment_14(), "rule__Regle__SeveriteAssignment_14");
			builder.put(grammarAccess.getRegleAccess().getActionAssignment_16(), "rule__Regle__ActionAssignment_16");
			builder.put(grammarAccess.getImitationMarqueAccess().getMarqueAssignment_1(), "rule__ImitationMarque__MarqueAssignment_1");
			builder.put(grammarAccess.getImitationMarqueAccess().getDistanceMaxAssignment_2_1(), "rule__ImitationMarque__DistanceMaxAssignment_2_1");
			builder.put(grammarAccess.getAgeDomaineAccess().getJoursMaxAssignment_1(), "rule__AgeDomaine__JoursMaxAssignment_1");
			builder.put(grammarAccess.getExtensionSuspecteAccess().getExtensionsAssignment_2(), "rule__ExtensionSuspecte__ExtensionsAssignment_2");
			builder.put(grammarAccess.getExtensionSuspecteAccess().getExtensionsAssignment_3_1(), "rule__ExtensionSuspecte__ExtensionsAssignment_3_1");
			builder.put(grammarAccess.getMotsDansUrlAccess().getListeAssignment_1(), "rule__MotsDansUrl__ListeAssignment_1");
			builder.put(grammarAccess.getLongueurUrlAccess().getMaxAssignment_2(), "rule__LongueurUrl__MaxAssignment_2");
			builder.put(grammarAccess.getListeNoireAccess().getSourceAssignment_1(), "rule__ListeNoire__SourceAssignment_1");
		}
	}
	
	@Inject
	private NameMappings nameMappings;

	@Inject
	private PhishGuardDslGrammarAccess grammarAccess;

	@Override
	protected InternalPhishGuardDslParser createParser() {
		InternalPhishGuardDslParser result = new InternalPhishGuardDslParser(null);
		result.setGrammarAccess(grammarAccess);
		return result;
	}

	@Override
	protected String getRuleName(AbstractElement element) {
		return nameMappings.getRuleName(element);
	}

	@Override
	protected String[] getInitialHiddenTokens() {
		return new String[] { "RULE_WS", "RULE_ML_COMMENT", "RULE_SL_COMMENT" };
	}

	public PhishGuardDslGrammarAccess getGrammarAccess() {
		return this.grammarAccess;
	}

	public void setGrammarAccess(PhishGuardDslGrammarAccess grammarAccess) {
		this.grammarAccess = grammarAccess;
	}
	
	public NameMappings getNameMappings() {
		return nameMappings;
	}
	
	public void setNameMappings(NameMappings nameMappings) {
		this.nameMappings = nameMappings;
	}
}
