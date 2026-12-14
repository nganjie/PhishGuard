/*
 * Généré par Xtext 2.31.0
 */
package cm.enspd.phishguard.dsl.services;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.List;
import org.eclipse.xtext.Action;
import org.eclipse.xtext.Alternatives;
import org.eclipse.xtext.Assignment;
import org.eclipse.xtext.CrossReference;
import org.eclipse.xtext.EnumLiteralDeclaration;
import org.eclipse.xtext.EnumRule;
import org.eclipse.xtext.Grammar;
import org.eclipse.xtext.GrammarUtil;
import org.eclipse.xtext.Group;
import org.eclipse.xtext.Keyword;
import org.eclipse.xtext.ParserRule;
import org.eclipse.xtext.RuleCall;
import org.eclipse.xtext.TerminalRule;
import org.eclipse.xtext.common.services.TerminalsGrammarAccess;
import org.eclipse.xtext.service.AbstractElementFinder;
import org.eclipse.xtext.service.GrammarProvider;

@Singleton
public class PhishGuardDslGrammarAccess extends AbstractElementFinder.AbstractGrammarElementFinder {
	
	public class PolitiqueDetectionElements extends AbstractParserRuleElementFinder {
		private final ParserRule rule = (ParserRule) GrammarUtil.findRuleForName(getGrammar(), "cm.enspd.phishguard.dsl.PhishGuardDsl.PolitiqueDetection");
		private final Group cGroup = (Group)rule.eContents().get(1);
		private final Keyword cPolitiqueKeyword_0 = (Keyword)cGroup.eContents().get(0);
		private final Assignment cNameAssignment_1 = (Assignment)cGroup.eContents().get(1);
		private final RuleCall cNameIDTerminalRuleCall_1_0 = (RuleCall)cNameAssignment_1.eContents().get(0);
		private final Keyword cLeftCurlyBracketKeyword_2 = (Keyword)cGroup.eContents().get(2);
		private final Keyword cSeuilsKeyword_3 = (Keyword)cGroup.eContents().get(3);
		private final Keyword cSuspectKeyword_4 = (Keyword)cGroup.eContents().get(4);
		private final Assignment cSeuilSuspectAssignment_5 = (Assignment)cGroup.eContents().get(5);
		private final RuleCall cSeuilSuspectINTTerminalRuleCall_5_0 = (RuleCall)cSeuilSuspectAssignment_5.eContents().get(0);
		private final Keyword cDangereuxKeyword_6 = (Keyword)cGroup.eContents().get(6);
		private final Assignment cSeuilDangereuxAssignment_7 = (Assignment)cGroup.eContents().get(7);
		private final RuleCall cSeuilDangereuxINTTerminalRuleCall_7_0 = (RuleCall)cSeuilDangereuxAssignment_7.eContents().get(0);
		private final Alternatives cAlternatives_8 = (Alternatives)cGroup.eContents().get(8);
		private final Assignment cMarquesAssignment_8_0 = (Assignment)cAlternatives_8.eContents().get(0);
		private final RuleCall cMarquesMarqueParserRuleCall_8_0_0 = (RuleCall)cMarquesAssignment_8_0.eContents().get(0);
		private final Assignment cListesAssignment_8_1 = (Assignment)cAlternatives_8.eContents().get(1);
		private final RuleCall cListesListeMotsParserRuleCall_8_1_0 = (RuleCall)cListesAssignment_8_1.eContents().get(0);
		private final Assignment cReglesAssignment_9 = (Assignment)cGroup.eContents().get(9);
		private final RuleCall cReglesRegleParserRuleCall_9_0 = (RuleCall)cReglesAssignment_9.eContents().get(0);
		private final Keyword cRightCurlyBracketKeyword_10 = (Keyword)cGroup.eContents().get(10);
		
		//// ---------------- Racine ----------------
		//PolitiqueDetection returns PolitiqueDetection:
		//    'politique' name=ID '{'
		//        'seuils' 'suspect' seuilSuspect=INT 'dangereux' seuilDangereux=INT
		//        (marques+=Marque | listes+=ListeMots)*
		//        regles+=Regle+
		//    '}';
		@Override public ParserRule getRule() { return rule; }
		
		//'politique' name=ID '{'
		//    'seuils' 'suspect' seuilSuspect=INT 'dangereux' seuilDangereux=INT
		//    (marques+=Marque | listes+=ListeMots)*
		//    regles+=Regle+
		//'}'
		public Group getGroup() { return cGroup; }
		
		//'politique'
		public Keyword getPolitiqueKeyword_0() { return cPolitiqueKeyword_0; }
		
		//name=ID
		public Assignment getNameAssignment_1() { return cNameAssignment_1; }
		
		//ID
		public RuleCall getNameIDTerminalRuleCall_1_0() { return cNameIDTerminalRuleCall_1_0; }
		
		//'{'
		public Keyword getLeftCurlyBracketKeyword_2() { return cLeftCurlyBracketKeyword_2; }
		
		//'seuils'
		public Keyword getSeuilsKeyword_3() { return cSeuilsKeyword_3; }
		
		//'suspect'
		public Keyword getSuspectKeyword_4() { return cSuspectKeyword_4; }
		
		//seuilSuspect=INT
		public Assignment getSeuilSuspectAssignment_5() { return cSeuilSuspectAssignment_5; }
		
		//INT
		public RuleCall getSeuilSuspectINTTerminalRuleCall_5_0() { return cSeuilSuspectINTTerminalRuleCall_5_0; }
		
		//'dangereux'
		public Keyword getDangereuxKeyword_6() { return cDangereuxKeyword_6; }
		
		//seuilDangereux=INT
		public Assignment getSeuilDangereuxAssignment_7() { return cSeuilDangereuxAssignment_7; }
		
		//INT
		public RuleCall getSeuilDangereuxINTTerminalRuleCall_7_0() { return cSeuilDangereuxINTTerminalRuleCall_7_0; }
		
		//(marques+=Marque | listes+=ListeMots)*
		public Alternatives getAlternatives_8() { return cAlternatives_8; }
		
		//marques+=Marque
		public Assignment getMarquesAssignment_8_0() { return cMarquesAssignment_8_0; }
		
		//Marque
		public RuleCall getMarquesMarqueParserRuleCall_8_0_0() { return cMarquesMarqueParserRuleCall_8_0_0; }
		
		//listes+=ListeMots
		public Assignment getListesAssignment_8_1() { return cListesAssignment_8_1; }
		
		//ListeMots
		public RuleCall getListesListeMotsParserRuleCall_8_1_0() { return cListesListeMotsParserRuleCall_8_1_0; }
		
		//regles+=Regle+
		public Assignment getReglesAssignment_9() { return cReglesAssignment_9; }
		
		//Regle
		public RuleCall getReglesRegleParserRuleCall_9_0() { return cReglesRegleParserRuleCall_9_0; }
		
		//'}'
		public Keyword getRightCurlyBracketKeyword_10() { return cRightCurlyBracketKeyword_10; }
	}
	public class MarqueElements extends AbstractParserRuleElementFinder {
		private final ParserRule rule = (ParserRule) GrammarUtil.findRuleForName(getGrammar(), "cm.enspd.phishguard.dsl.PhishGuardDsl.Marque");
		private final Group cGroup = (Group)rule.eContents().get(1);
		private final Keyword cMarqueKeyword_0 = (Keyword)cGroup.eContents().get(0);
		private final Assignment cNameAssignment_1 = (Assignment)cGroup.eContents().get(1);
		private final RuleCall cNameIDTerminalRuleCall_1_0 = (RuleCall)cNameAssignment_1.eContents().get(0);
		private final Assignment cLibelleAssignment_2 = (Assignment)cGroup.eContents().get(2);
		private final RuleCall cLibelleSTRINGTerminalRuleCall_2_0 = (RuleCall)cLibelleAssignment_2.eContents().get(0);
		private final Keyword cDomainesKeyword_3 = (Keyword)cGroup.eContents().get(3);
		private final Assignment cDomainesOfficielsAssignment_4 = (Assignment)cGroup.eContents().get(4);
		private final RuleCall cDomainesOfficielsSTRINGTerminalRuleCall_4_0 = (RuleCall)cDomainesOfficielsAssignment_4.eContents().get(0);
		private final Group cGroup_5 = (Group)cGroup.eContents().get(5);
		private final Keyword cCommaKeyword_5_0 = (Keyword)cGroup_5.eContents().get(0);
		private final Assignment cDomainesOfficielsAssignment_5_1 = (Assignment)cGroup_5.eContents().get(1);
		private final RuleCall cDomainesOfficielsSTRINGTerminalRuleCall_5_1_0 = (RuleCall)cDomainesOfficielsAssignment_5_1.eContents().get(0);
		
		//// ---------------- Référentiels ----------------
		//Marque returns Marque:
		//    'marque' name=ID (libelle=STRING)?
		//        'domaines' domainesOfficiels+=STRING (',' domainesOfficiels+=STRING)*;
		@Override public ParserRule getRule() { return rule; }
		
		//'marque' name=ID (libelle=STRING)?
		//    'domaines' domainesOfficiels+=STRING (',' domainesOfficiels+=STRING)*
		public Group getGroup() { return cGroup; }
		
		//'marque'
		public Keyword getMarqueKeyword_0() { return cMarqueKeyword_0; }
		
		//name=ID
		public Assignment getNameAssignment_1() { return cNameAssignment_1; }
		
		//ID
		public RuleCall getNameIDTerminalRuleCall_1_0() { return cNameIDTerminalRuleCall_1_0; }
		
		//(libelle=STRING)?
		public Assignment getLibelleAssignment_2() { return cLibelleAssignment_2; }
		
		//STRING
		public RuleCall getLibelleSTRINGTerminalRuleCall_2_0() { return cLibelleSTRINGTerminalRuleCall_2_0; }
		
		//'domaines'
		public Keyword getDomainesKeyword_3() { return cDomainesKeyword_3; }
		
		//domainesOfficiels+=STRING
		public Assignment getDomainesOfficielsAssignment_4() { return cDomainesOfficielsAssignment_4; }
		
		//STRING
		public RuleCall getDomainesOfficielsSTRINGTerminalRuleCall_4_0() { return cDomainesOfficielsSTRINGTerminalRuleCall_4_0; }
		
		//(',' domainesOfficiels+=STRING)*
		public Group getGroup_5() { return cGroup_5; }
		
		//','
		public Keyword getCommaKeyword_5_0() { return cCommaKeyword_5_0; }
		
		//domainesOfficiels+=STRING
		public Assignment getDomainesOfficielsAssignment_5_1() { return cDomainesOfficielsAssignment_5_1; }
		
		//STRING
		public RuleCall getDomainesOfficielsSTRINGTerminalRuleCall_5_1_0() { return cDomainesOfficielsSTRINGTerminalRuleCall_5_1_0; }
	}
	public class ListeMotsElements extends AbstractParserRuleElementFinder {
		private final ParserRule rule = (ParserRule) GrammarUtil.findRuleForName(getGrammar(), "cm.enspd.phishguard.dsl.PhishGuardDsl.ListeMots");
		private final Group cGroup = (Group)rule.eContents().get(1);
		private final Keyword cMotsKeyword_0 = (Keyword)cGroup.eContents().get(0);
		private final Assignment cNameAssignment_1 = (Assignment)cGroup.eContents().get(1);
		private final RuleCall cNameIDTerminalRuleCall_1_0 = (RuleCall)cNameAssignment_1.eContents().get(0);
		private final Keyword cEqualsSignKeyword_2 = (Keyword)cGroup.eContents().get(2);
		private final Keyword cLeftSquareBracketKeyword_3 = (Keyword)cGroup.eContents().get(3);
		private final Assignment cMotsAssignment_4 = (Assignment)cGroup.eContents().get(4);
		private final RuleCall cMotsSTRINGTerminalRuleCall_4_0 = (RuleCall)cMotsAssignment_4.eContents().get(0);
		private final Group cGroup_5 = (Group)cGroup.eContents().get(5);
		private final Keyword cCommaKeyword_5_0 = (Keyword)cGroup_5.eContents().get(0);
		private final Assignment cMotsAssignment_5_1 = (Assignment)cGroup_5.eContents().get(1);
		private final RuleCall cMotsSTRINGTerminalRuleCall_5_1_0 = (RuleCall)cMotsAssignment_5_1.eContents().get(0);
		private final Keyword cRightSquareBracketKeyword_6 = (Keyword)cGroup.eContents().get(6);
		
		//ListeMots returns ListeMots:
		//    'mots' name=ID '=' '[' mots+=STRING (',' mots+=STRING)* ']';
		@Override public ParserRule getRule() { return rule; }
		
		//'mots' name=ID '=' '[' mots+=STRING (',' mots+=STRING)* ']'
		public Group getGroup() { return cGroup; }
		
		//'mots'
		public Keyword getMotsKeyword_0() { return cMotsKeyword_0; }
		
		//name=ID
		public Assignment getNameAssignment_1() { return cNameAssignment_1; }
		
		//ID
		public RuleCall getNameIDTerminalRuleCall_1_0() { return cNameIDTerminalRuleCall_1_0; }
		
		//'='
		public Keyword getEqualsSignKeyword_2() { return cEqualsSignKeyword_2; }
		
		//'['
		public Keyword getLeftSquareBracketKeyword_3() { return cLeftSquareBracketKeyword_3; }
		
		//mots+=STRING
		public Assignment getMotsAssignment_4() { return cMotsAssignment_4; }
		
		//STRING
		public RuleCall getMotsSTRINGTerminalRuleCall_4_0() { return cMotsSTRINGTerminalRuleCall_4_0; }
		
		//(',' mots+=STRING)*
		public Group getGroup_5() { return cGroup_5; }
		
		//','
		public Keyword getCommaKeyword_5_0() { return cCommaKeyword_5_0; }
		
		//mots+=STRING
		public Assignment getMotsAssignment_5_1() { return cMotsAssignment_5_1; }
		
		//STRING
		public RuleCall getMotsSTRINGTerminalRuleCall_5_1_0() { return cMotsSTRINGTerminalRuleCall_5_1_0; }
		
		//']'
		public Keyword getRightSquareBracketKeyword_6() { return cRightSquareBracketKeyword_6; }
	}
	public class RegleElements extends AbstractParserRuleElementFinder {
		private final ParserRule rule = (ParserRule) GrammarUtil.findRuleForName(getGrammar(), "cm.enspd.phishguard.dsl.PhishGuardDsl.Regle");
		private final Group cGroup = (Group)rule.eContents().get(1);
		private final Keyword cRegleKeyword_0 = (Keyword)cGroup.eContents().get(0);
		private final Assignment cNameAssignment_1 = (Assignment)cGroup.eContents().get(1);
		private final RuleCall cNameIDTerminalRuleCall_1_0 = (RuleCall)cNameAssignment_1.eContents().get(0);
		private final Assignment cDesactiveeAssignment_2 = (Assignment)cGroup.eContents().get(2);
		private final Keyword cDesactiveeDesactiveeKeyword_2_0 = (Keyword)cDesactiveeAssignment_2.eContents().get(0);
		private final Keyword cLeftCurlyBracketKeyword_3 = (Keyword)cGroup.eContents().get(3);
		private final Group cGroup_4 = (Group)cGroup.eContents().get(4);
		private final Keyword cDescriptionKeyword_4_0 = (Keyword)cGroup_4.eContents().get(0);
		private final Assignment cDescriptionAssignment_4_1 = (Assignment)cGroup_4.eContents().get(1);
		private final RuleCall cDescriptionSTRINGTerminalRuleCall_4_1_0 = (RuleCall)cDescriptionAssignment_4_1.eContents().get(0);
		private final Keyword cSiKeyword_5 = (Keyword)cGroup.eContents().get(5);
		private final Assignment cOperateurAssignment_6 = (Assignment)cGroup.eContents().get(6);
		private final RuleCall cOperateurOperateurEnumRuleCall_6_0 = (RuleCall)cOperateurAssignment_6.eContents().get(0);
		private final Keyword cLeftCurlyBracketKeyword_7 = (Keyword)cGroup.eContents().get(7);
		private final Assignment cConditionsAssignment_8 = (Assignment)cGroup.eContents().get(8);
		private final RuleCall cConditionsConditionParserRuleCall_8_0 = (RuleCall)cConditionsAssignment_8.eContents().get(0);
		private final Keyword cRightCurlyBracketKeyword_9 = (Keyword)cGroup.eContents().get(9);
		private final Keyword cAlorsKeyword_10 = (Keyword)cGroup.eContents().get(10);
		private final Keyword cScoreKeyword_11 = (Keyword)cGroup.eContents().get(11);
		private final Assignment cScoreAssignment_12 = (Assignment)cGroup.eContents().get(12);
		private final RuleCall cScoreINTTerminalRuleCall_12_0 = (RuleCall)cScoreAssignment_12.eContents().get(0);
		private final Keyword cNiveauKeyword_13 = (Keyword)cGroup.eContents().get(13);
		private final Assignment cSeveriteAssignment_14 = (Assignment)cGroup.eContents().get(14);
		private final RuleCall cSeveriteSeveriteEnumRuleCall_14_0 = (RuleCall)cSeveriteAssignment_14.eContents().get(0);
		private final Keyword cActionKeyword_15 = (Keyword)cGroup.eContents().get(15);
		private final Assignment cActionAssignment_16 = (Assignment)cGroup.eContents().get(16);
		private final RuleCall cActionActionEnumRuleCall_16_0 = (RuleCall)cActionAssignment_16.eContents().get(0);
		private final Keyword cRightCurlyBracketKeyword_17 = (Keyword)cGroup.eContents().get(17);
		
		//// ---------------- Règles ----------------
		//Regle returns Regle:
		//    'regle' name=ID (desactivee?='desactivee')? '{'
		//        ('description' description=STRING)?
		//        'si' operateur=Operateur '{'
		//            conditions+=Condition+
		//        '}'
		//        'alors' 'score' score=INT 'niveau' severite=Severite 'action' action=Action
		//    '}';
		@Override public ParserRule getRule() { return rule; }
		
		//'regle' name=ID (desactivee?='desactivee')? '{'
		//    ('description' description=STRING)?
		//    'si' operateur=Operateur '{'
		//        conditions+=Condition+
		//    '}'
		//    'alors' 'score' score=INT 'niveau' severite=Severite 'action' action=Action
		//'}'
		public Group getGroup() { return cGroup; }
		
		//'regle'
		public Keyword getRegleKeyword_0() { return cRegleKeyword_0; }
		
		//name=ID
		public Assignment getNameAssignment_1() { return cNameAssignment_1; }
		
		//ID
		public RuleCall getNameIDTerminalRuleCall_1_0() { return cNameIDTerminalRuleCall_1_0; }
		
		//(desactivee?='desactivee')?
		public Assignment getDesactiveeAssignment_2() { return cDesactiveeAssignment_2; }
		
		//'desactivee'
		public Keyword getDesactiveeDesactiveeKeyword_2_0() { return cDesactiveeDesactiveeKeyword_2_0; }
		
		//'{'
		public Keyword getLeftCurlyBracketKeyword_3() { return cLeftCurlyBracketKeyword_3; }
		
		//('description' description=STRING)?
		public Group getGroup_4() { return cGroup_4; }
		
		//'description'
		public Keyword getDescriptionKeyword_4_0() { return cDescriptionKeyword_4_0; }
		
		//description=STRING
		public Assignment getDescriptionAssignment_4_1() { return cDescriptionAssignment_4_1; }
		
		//STRING
		public RuleCall getDescriptionSTRINGTerminalRuleCall_4_1_0() { return cDescriptionSTRINGTerminalRuleCall_4_1_0; }
		
		//'si'
		public Keyword getSiKeyword_5() { return cSiKeyword_5; }
		
		//operateur=Operateur
		public Assignment getOperateurAssignment_6() { return cOperateurAssignment_6; }
		
		//Operateur
		public RuleCall getOperateurOperateurEnumRuleCall_6_0() { return cOperateurOperateurEnumRuleCall_6_0; }
		
		//'{'
		public Keyword getLeftCurlyBracketKeyword_7() { return cLeftCurlyBracketKeyword_7; }
		
		//conditions+=Condition+
		public Assignment getConditionsAssignment_8() { return cConditionsAssignment_8; }
		
		//Condition
		public RuleCall getConditionsConditionParserRuleCall_8_0() { return cConditionsConditionParserRuleCall_8_0; }
		
		//'}'
		public Keyword getRightCurlyBracketKeyword_9() { return cRightCurlyBracketKeyword_9; }
		
		//'alors'
		public Keyword getAlorsKeyword_10() { return cAlorsKeyword_10; }
		
		//'score'
		public Keyword getScoreKeyword_11() { return cScoreKeyword_11; }
		
		//score=INT
		public Assignment getScoreAssignment_12() { return cScoreAssignment_12; }
		
		//INT
		public RuleCall getScoreINTTerminalRuleCall_12_0() { return cScoreINTTerminalRuleCall_12_0; }
		
		//'niveau'
		public Keyword getNiveauKeyword_13() { return cNiveauKeyword_13; }
		
		//severite=Severite
		public Assignment getSeveriteAssignment_14() { return cSeveriteAssignment_14; }
		
		//Severite
		public RuleCall getSeveriteSeveriteEnumRuleCall_14_0() { return cSeveriteSeveriteEnumRuleCall_14_0; }
		
		//'action'
		public Keyword getActionKeyword_15() { return cActionKeyword_15; }
		
		//action=Action
		public Assignment getActionAssignment_16() { return cActionAssignment_16; }
		
		//Action
		public RuleCall getActionActionEnumRuleCall_16_0() { return cActionActionEnumRuleCall_16_0; }
		
		//'}'
		public Keyword getRightCurlyBracketKeyword_17() { return cRightCurlyBracketKeyword_17; }
	}
	public class ConditionElements extends AbstractParserRuleElementFinder {
		private final ParserRule rule = (ParserRule) GrammarUtil.findRuleForName(getGrammar(), "cm.enspd.phishguard.dsl.PhishGuardDsl.Condition");
		private final Alternatives cAlternatives = (Alternatives)rule.eContents().get(1);
		private final RuleCall cImitationMarqueParserRuleCall_0 = (RuleCall)cAlternatives.eContents().get(0);
		private final RuleCall cAgeDomaineParserRuleCall_1 = (RuleCall)cAlternatives.eContents().get(1);
		private final RuleCall cExtensionSuspecteParserRuleCall_2 = (RuleCall)cAlternatives.eContents().get(2);
		private final RuleCall cMotsDansUrlParserRuleCall_3 = (RuleCall)cAlternatives.eContents().get(3);
		private final RuleCall cSansHttpsParserRuleCall_4 = (RuleCall)cAlternatives.eContents().get(4);
		private final RuleCall cAdresseIPParserRuleCall_5 = (RuleCall)cAlternatives.eContents().get(5);
		private final RuleCall cLongueurUrlParserRuleCall_6 = (RuleCall)cAlternatives.eContents().get(6);
		private final RuleCall cRaccourcisseurParserRuleCall_7 = (RuleCall)cAlternatives.eContents().get(7);
		private final RuleCall cListeNoireParserRuleCall_8 = (RuleCall)cAlternatives.eContents().get(8);
		
		//// Condition est abstraite : une alternative par sous-classe concrète
		//Condition returns Condition:
		//      ImitationMarque
		//    | AgeDomaine
		//    | ExtensionSuspecte
		//    | MotsDansUrl
		//    | SansHttps
		//    | AdresseIP
		//    | LongueurUrl
		//    | Raccourcisseur
		//    | ListeNoire;
		@Override public ParserRule getRule() { return rule; }
		
		//  ImitationMarque
		//| AgeDomaine
		//| ExtensionSuspecte
		//| MotsDansUrl
		//| SansHttps
		//| AdresseIP
		//| LongueurUrl
		//| Raccourcisseur
		//| ListeNoire
		public Alternatives getAlternatives() { return cAlternatives; }
		
		//ImitationMarque
		public RuleCall getImitationMarqueParserRuleCall_0() { return cImitationMarqueParserRuleCall_0; }
		
		//AgeDomaine
		public RuleCall getAgeDomaineParserRuleCall_1() { return cAgeDomaineParserRuleCall_1; }
		
		//ExtensionSuspecte
		public RuleCall getExtensionSuspecteParserRuleCall_2() { return cExtensionSuspecteParserRuleCall_2; }
		
		//MotsDansUrl
		public RuleCall getMotsDansUrlParserRuleCall_3() { return cMotsDansUrlParserRuleCall_3; }
		
		//SansHttps
		public RuleCall getSansHttpsParserRuleCall_4() { return cSansHttpsParserRuleCall_4; }
		
		//AdresseIP
		public RuleCall getAdresseIPParserRuleCall_5() { return cAdresseIPParserRuleCall_5; }
		
		//LongueurUrl
		public RuleCall getLongueurUrlParserRuleCall_6() { return cLongueurUrlParserRuleCall_6; }
		
		//Raccourcisseur
		public RuleCall getRaccourcisseurParserRuleCall_7() { return cRaccourcisseurParserRuleCall_7; }
		
		//ListeNoire
		public RuleCall getListeNoireParserRuleCall_8() { return cListeNoireParserRuleCall_8; }
	}
	public class ImitationMarqueElements extends AbstractParserRuleElementFinder {
		private final ParserRule rule = (ParserRule) GrammarUtil.findRuleForName(getGrammar(), "cm.enspd.phishguard.dsl.PhishGuardDsl.ImitationMarque");
		private final Group cGroup = (Group)rule.eContents().get(1);
		private final Keyword cImiteKeyword_0 = (Keyword)cGroup.eContents().get(0);
		private final Assignment cMarqueAssignment_1 = (Assignment)cGroup.eContents().get(1);
		private final CrossReference cMarqueMarqueCrossReference_1_0 = (CrossReference)cMarqueAssignment_1.eContents().get(0);
		private final RuleCall cMarqueMarqueIDTerminalRuleCall_1_0_1 = (RuleCall)cMarqueMarqueCrossReference_1_0.eContents().get(1);
		private final Group cGroup_2 = (Group)cGroup.eContents().get(2);
		private final Keyword cDistanceKeyword_2_0 = (Keyword)cGroup_2.eContents().get(0);
		private final Assignment cDistanceMaxAssignment_2_1 = (Assignment)cGroup_2.eContents().get(1);
		private final RuleCall cDistanceMaxINTTerminalRuleCall_2_1_0 = (RuleCall)cDistanceMaxAssignment_2_1.eContents().get(0);
		
		//ImitationMarque returns ImitationMarque:
		//    'imite' marque=[Marque|ID] ('distance' distanceMax=INT)?;
		@Override public ParserRule getRule() { return rule; }
		
		//'imite' marque=[Marque|ID] ('distance' distanceMax=INT)?
		public Group getGroup() { return cGroup; }
		
		//'imite'
		public Keyword getImiteKeyword_0() { return cImiteKeyword_0; }
		
		//marque=[Marque|ID]
		public Assignment getMarqueAssignment_1() { return cMarqueAssignment_1; }
		
		//[Marque|ID]
		public CrossReference getMarqueMarqueCrossReference_1_0() { return cMarqueMarqueCrossReference_1_0; }
		
		//ID
		public RuleCall getMarqueMarqueIDTerminalRuleCall_1_0_1() { return cMarqueMarqueIDTerminalRuleCall_1_0_1; }
		
		//('distance' distanceMax=INT)?
		public Group getGroup_2() { return cGroup_2; }
		
		//'distance'
		public Keyword getDistanceKeyword_2_0() { return cDistanceKeyword_2_0; }
		
		//distanceMax=INT
		public Assignment getDistanceMaxAssignment_2_1() { return cDistanceMaxAssignment_2_1; }
		
		//INT
		public RuleCall getDistanceMaxINTTerminalRuleCall_2_1_0() { return cDistanceMaxINTTerminalRuleCall_2_1_0; }
	}
	public class AgeDomaineElements extends AbstractParserRuleElementFinder {
		private final ParserRule rule = (ParserRule) GrammarUtil.findRuleForName(getGrammar(), "cm.enspd.phishguard.dsl.PhishGuardDsl.AgeDomaine");
		private final Group cGroup = (Group)rule.eContents().get(1);
		private final Keyword cDomaine_recentKeyword_0 = (Keyword)cGroup.eContents().get(0);
		private final Assignment cJoursMaxAssignment_1 = (Assignment)cGroup.eContents().get(1);
		private final RuleCall cJoursMaxINTTerminalRuleCall_1_0 = (RuleCall)cJoursMaxAssignment_1.eContents().get(0);
		private final Keyword cJoursKeyword_2 = (Keyword)cGroup.eContents().get(2);
		
		//AgeDomaine returns AgeDomaine:
		//    'domaine_recent' joursMax=INT 'jours';
		@Override public ParserRule getRule() { return rule; }
		
		//'domaine_recent' joursMax=INT 'jours'
		public Group getGroup() { return cGroup; }
		
		//'domaine_recent'
		public Keyword getDomaine_recentKeyword_0() { return cDomaine_recentKeyword_0; }
		
		//joursMax=INT
		public Assignment getJoursMaxAssignment_1() { return cJoursMaxAssignment_1; }
		
		//INT
		public RuleCall getJoursMaxINTTerminalRuleCall_1_0() { return cJoursMaxINTTerminalRuleCall_1_0; }
		
		//'jours'
		public Keyword getJoursKeyword_2() { return cJoursKeyword_2; }
	}
	public class ExtensionSuspecteElements extends AbstractParserRuleElementFinder {
		private final ParserRule rule = (ParserRule) GrammarUtil.findRuleForName(getGrammar(), "cm.enspd.phishguard.dsl.PhishGuardDsl.ExtensionSuspecte");
		private final Group cGroup = (Group)rule.eContents().get(1);
		private final Keyword cExtension_parmiKeyword_0 = (Keyword)cGroup.eContents().get(0);
		private final Keyword cLeftSquareBracketKeyword_1 = (Keyword)cGroup.eContents().get(1);
		private final Assignment cExtensionsAssignment_2 = (Assignment)cGroup.eContents().get(2);
		private final RuleCall cExtensionsSTRINGTerminalRuleCall_2_0 = (RuleCall)cExtensionsAssignment_2.eContents().get(0);
		private final Group cGroup_3 = (Group)cGroup.eContents().get(3);
		private final Keyword cCommaKeyword_3_0 = (Keyword)cGroup_3.eContents().get(0);
		private final Assignment cExtensionsAssignment_3_1 = (Assignment)cGroup_3.eContents().get(1);
		private final RuleCall cExtensionsSTRINGTerminalRuleCall_3_1_0 = (RuleCall)cExtensionsAssignment_3_1.eContents().get(0);
		private final Keyword cRightSquareBracketKeyword_4 = (Keyword)cGroup.eContents().get(4);
		
		//ExtensionSuspecte returns ExtensionSuspecte:
		//    'extension_parmi' '[' extensions+=STRING (',' extensions+=STRING)* ']';
		@Override public ParserRule getRule() { return rule; }
		
		//'extension_parmi' '[' extensions+=STRING (',' extensions+=STRING)* ']'
		public Group getGroup() { return cGroup; }
		
		//'extension_parmi'
		public Keyword getExtension_parmiKeyword_0() { return cExtension_parmiKeyword_0; }
		
		//'['
		public Keyword getLeftSquareBracketKeyword_1() { return cLeftSquareBracketKeyword_1; }
		
		//extensions+=STRING
		public Assignment getExtensionsAssignment_2() { return cExtensionsAssignment_2; }
		
		//STRING
		public RuleCall getExtensionsSTRINGTerminalRuleCall_2_0() { return cExtensionsSTRINGTerminalRuleCall_2_0; }
		
		//(',' extensions+=STRING)*
		public Group getGroup_3() { return cGroup_3; }
		
		//','
		public Keyword getCommaKeyword_3_0() { return cCommaKeyword_3_0; }
		
		//extensions+=STRING
		public Assignment getExtensionsAssignment_3_1() { return cExtensionsAssignment_3_1; }
		
		//STRING
		public RuleCall getExtensionsSTRINGTerminalRuleCall_3_1_0() { return cExtensionsSTRINGTerminalRuleCall_3_1_0; }
		
		//']'
		public Keyword getRightSquareBracketKeyword_4() { return cRightSquareBracketKeyword_4; }
	}
	public class MotsDansUrlElements extends AbstractParserRuleElementFinder {
		private final ParserRule rule = (ParserRule) GrammarUtil.findRuleForName(getGrammar(), "cm.enspd.phishguard.dsl.PhishGuardDsl.MotsDansUrl");
		private final Group cGroup = (Group)rule.eContents().get(1);
		private final Keyword cUrl_contientKeyword_0 = (Keyword)cGroup.eContents().get(0);
		private final Assignment cListeAssignment_1 = (Assignment)cGroup.eContents().get(1);
		private final CrossReference cListeListeMotsCrossReference_1_0 = (CrossReference)cListeAssignment_1.eContents().get(0);
		private final RuleCall cListeListeMotsIDTerminalRuleCall_1_0_1 = (RuleCall)cListeListeMotsCrossReference_1_0.eContents().get(1);
		
		//MotsDansUrl returns MotsDansUrl:
		//    'url_contient' liste=[ListeMots|ID];
		@Override public ParserRule getRule() { return rule; }
		
		//'url_contient' liste=[ListeMots|ID]
		public Group getGroup() { return cGroup; }
		
		//'url_contient'
		public Keyword getUrl_contientKeyword_0() { return cUrl_contientKeyword_0; }
		
		//liste=[ListeMots|ID]
		public Assignment getListeAssignment_1() { return cListeAssignment_1; }
		
		//[ListeMots|ID]
		public CrossReference getListeListeMotsCrossReference_1_0() { return cListeListeMotsCrossReference_1_0; }
		
		//ID
		public RuleCall getListeListeMotsIDTerminalRuleCall_1_0_1() { return cListeListeMotsIDTerminalRuleCall_1_0_1; }
	}
	public class SansHttpsElements extends AbstractParserRuleElementFinder {
		private final ParserRule rule = (ParserRule) GrammarUtil.findRuleForName(getGrammar(), "cm.enspd.phishguard.dsl.PhishGuardDsl.SansHttps");
		private final Group cGroup = (Group)rule.eContents().get(1);
		private final Action cSansHttpsAction_0 = (Action)cGroup.eContents().get(0);
		private final Keyword cSans_httpsKeyword_1 = (Keyword)cGroup.eContents().get(1);
		
		//SansHttps returns SansHttps:
		//    {SansHttps} 'sans_https';
		@Override public ParserRule getRule() { return rule; }
		
		//{SansHttps} 'sans_https'
		public Group getGroup() { return cGroup; }
		
		//{SansHttps}
		public Action getSansHttpsAction_0() { return cSansHttpsAction_0; }
		
		//'sans_https'
		public Keyword getSans_httpsKeyword_1() { return cSans_httpsKeyword_1; }
	}
	public class AdresseIPElements extends AbstractParserRuleElementFinder {
		private final ParserRule rule = (ParserRule) GrammarUtil.findRuleForName(getGrammar(), "cm.enspd.phishguard.dsl.PhishGuardDsl.AdresseIP");
		private final Group cGroup = (Group)rule.eContents().get(1);
		private final Action cAdresseIPAction_0 = (Action)cGroup.eContents().get(0);
		private final Keyword cHote_ipKeyword_1 = (Keyword)cGroup.eContents().get(1);
		
		//AdresseIP returns AdresseIP:
		//    {AdresseIP} 'hote_ip';
		@Override public ParserRule getRule() { return rule; }
		
		//{AdresseIP} 'hote_ip'
		public Group getGroup() { return cGroup; }
		
		//{AdresseIP}
		public Action getAdresseIPAction_0() { return cAdresseIPAction_0; }
		
		//'hote_ip'
		public Keyword getHote_ipKeyword_1() { return cHote_ipKeyword_1; }
	}
	public class LongueurUrlElements extends AbstractParserRuleElementFinder {
		private final ParserRule rule = (ParserRule) GrammarUtil.findRuleForName(getGrammar(), "cm.enspd.phishguard.dsl.PhishGuardDsl.LongueurUrl");
		private final Group cGroup = (Group)rule.eContents().get(1);
		private final Keyword cUrl_longueurKeyword_0 = (Keyword)cGroup.eContents().get(0);
		private final Keyword cGreaterThanSignKeyword_1 = (Keyword)cGroup.eContents().get(1);
		private final Assignment cMaxAssignment_2 = (Assignment)cGroup.eContents().get(2);
		private final RuleCall cMaxINTTerminalRuleCall_2_0 = (RuleCall)cMaxAssignment_2.eContents().get(0);
		
		//LongueurUrl returns LongueurUrl:
		//    'url_longueur' '>' max=INT;
		@Override public ParserRule getRule() { return rule; }
		
		//'url_longueur' '>' max=INT
		public Group getGroup() { return cGroup; }
		
		//'url_longueur'
		public Keyword getUrl_longueurKeyword_0() { return cUrl_longueurKeyword_0; }
		
		//'>'
		public Keyword getGreaterThanSignKeyword_1() { return cGreaterThanSignKeyword_1; }
		
		//max=INT
		public Assignment getMaxAssignment_2() { return cMaxAssignment_2; }
		
		//INT
		public RuleCall getMaxINTTerminalRuleCall_2_0() { return cMaxINTTerminalRuleCall_2_0; }
	}
	public class RaccourcisseurElements extends AbstractParserRuleElementFinder {
		private final ParserRule rule = (ParserRule) GrammarUtil.findRuleForName(getGrammar(), "cm.enspd.phishguard.dsl.PhishGuardDsl.Raccourcisseur");
		private final Group cGroup = (Group)rule.eContents().get(1);
		private final Action cRaccourcisseurAction_0 = (Action)cGroup.eContents().get(0);
		private final Keyword cLien_raccourciKeyword_1 = (Keyword)cGroup.eContents().get(1);
		
		//Raccourcisseur returns Raccourcisseur:
		//    {Raccourcisseur} 'lien_raccourci';
		@Override public ParserRule getRule() { return rule; }
		
		//{Raccourcisseur} 'lien_raccourci'
		public Group getGroup() { return cGroup; }
		
		//{Raccourcisseur}
		public Action getRaccourcisseurAction_0() { return cRaccourcisseurAction_0; }
		
		//'lien_raccourci'
		public Keyword getLien_raccourciKeyword_1() { return cLien_raccourciKeyword_1; }
	}
	public class ListeNoireElements extends AbstractParserRuleElementFinder {
		private final ParserRule rule = (ParserRule) GrammarUtil.findRuleForName(getGrammar(), "cm.enspd.phishguard.dsl.PhishGuardDsl.ListeNoire");
		private final Group cGroup = (Group)rule.eContents().get(1);
		private final Keyword cListe_noireKeyword_0 = (Keyword)cGroup.eContents().get(0);
		private final Assignment cSourceAssignment_1 = (Assignment)cGroup.eContents().get(1);
		private final RuleCall cSourceSourceListeEnumRuleCall_1_0 = (RuleCall)cSourceAssignment_1.eContents().get(0);
		
		//ListeNoire returns ListeNoire:
		//    'liste_noire' source=SourceListe;
		@Override public ParserRule getRule() { return rule; }
		
		//'liste_noire' source=SourceListe
		public Group getGroup() { return cGroup; }
		
		//'liste_noire'
		public Keyword getListe_noireKeyword_0() { return cListe_noireKeyword_0; }
		
		//source=SourceListe
		public Assignment getSourceAssignment_1() { return cSourceAssignment_1; }
		
		//SourceListe
		public RuleCall getSourceSourceListeEnumRuleCall_1_0() { return cSourceSourceListeEnumRuleCall_1_0; }
	}
	
	public class OperateurElements extends AbstractElementFinder.AbstractEnumRuleElementFinder {
		private final EnumRule rule = (EnumRule) GrammarUtil.findRuleForName(getGrammar(), "cm.enspd.phishguard.dsl.PhishGuardDsl.Operateur");
		private final Alternatives cAlternatives = (Alternatives)rule.eContents().get(1);
		private final EnumLiteralDeclaration cETEnumLiteralDeclaration_0 = (EnumLiteralDeclaration)cAlternatives.eContents().get(0);
		private final Keyword cETToutesKeyword_0_0 = (Keyword)cETEnumLiteralDeclaration_0.eContents().get(0);
		private final EnumLiteralDeclaration cOUEnumLiteralDeclaration_1 = (EnumLiteralDeclaration)cAlternatives.eContents().get(1);
		private final Keyword cOUAu_moins_uneKeyword_1_0 = (Keyword)cOUEnumLiteralDeclaration_1.eContents().get(0);
		
		//// ---------------- Énumérations (littéraux du métamodèle) ----------------
		//enum Operateur returns Operateur:
		//    ET='toutes' | OU='au_moins_une';
		public EnumRule getRule() { return rule; }
		
		//ET='toutes' | OU='au_moins_une'
		public Alternatives getAlternatives() { return cAlternatives; }
		
		//ET='toutes'
		public EnumLiteralDeclaration getETEnumLiteralDeclaration_0() { return cETEnumLiteralDeclaration_0; }
		
		//'toutes'
		public Keyword getETToutesKeyword_0_0() { return cETToutesKeyword_0_0; }
		
		//OU='au_moins_une'
		public EnumLiteralDeclaration getOUEnumLiteralDeclaration_1() { return cOUEnumLiteralDeclaration_1; }
		
		//'au_moins_une'
		public Keyword getOUAu_moins_uneKeyword_1_0() { return cOUAu_moins_uneKeyword_1_0; }
	}
	public class SeveriteElements extends AbstractElementFinder.AbstractEnumRuleElementFinder {
		private final EnumRule rule = (EnumRule) GrammarUtil.findRuleForName(getGrammar(), "cm.enspd.phishguard.dsl.PhishGuardDsl.Severite");
		private final Alternatives cAlternatives = (Alternatives)rule.eContents().get(1);
		private final EnumLiteralDeclaration cFAIBLEEnumLiteralDeclaration_0 = (EnumLiteralDeclaration)cAlternatives.eContents().get(0);
		private final Keyword cFAIBLEFaibleKeyword_0_0 = (Keyword)cFAIBLEEnumLiteralDeclaration_0.eContents().get(0);
		private final EnumLiteralDeclaration cMOYENNEEnumLiteralDeclaration_1 = (EnumLiteralDeclaration)cAlternatives.eContents().get(1);
		private final Keyword cMOYENNEMoyenneKeyword_1_0 = (Keyword)cMOYENNEEnumLiteralDeclaration_1.eContents().get(0);
		private final EnumLiteralDeclaration cELEVEEEnumLiteralDeclaration_2 = (EnumLiteralDeclaration)cAlternatives.eContents().get(2);
		private final Keyword cELEVEEEleveeKeyword_2_0 = (Keyword)cELEVEEEnumLiteralDeclaration_2.eContents().get(0);
		private final EnumLiteralDeclaration cCRITIQUEEnumLiteralDeclaration_3 = (EnumLiteralDeclaration)cAlternatives.eContents().get(3);
		private final Keyword cCRITIQUECritiqueKeyword_3_0 = (Keyword)cCRITIQUEEnumLiteralDeclaration_3.eContents().get(0);
		
		//enum Severite returns Severite:
		//    FAIBLE='faible' | MOYENNE='moyenne' | ELEVEE='elevee' | CRITIQUE='critique';
		public EnumRule getRule() { return rule; }
		
		//FAIBLE='faible' | MOYENNE='moyenne' | ELEVEE='elevee' | CRITIQUE='critique'
		public Alternatives getAlternatives() { return cAlternatives; }
		
		//FAIBLE='faible'
		public EnumLiteralDeclaration getFAIBLEEnumLiteralDeclaration_0() { return cFAIBLEEnumLiteralDeclaration_0; }
		
		//'faible'
		public Keyword getFAIBLEFaibleKeyword_0_0() { return cFAIBLEFaibleKeyword_0_0; }
		
		//MOYENNE='moyenne'
		public EnumLiteralDeclaration getMOYENNEEnumLiteralDeclaration_1() { return cMOYENNEEnumLiteralDeclaration_1; }
		
		//'moyenne'
		public Keyword getMOYENNEMoyenneKeyword_1_0() { return cMOYENNEMoyenneKeyword_1_0; }
		
		//ELEVEE='elevee'
		public EnumLiteralDeclaration getELEVEEEnumLiteralDeclaration_2() { return cELEVEEEnumLiteralDeclaration_2; }
		
		//'elevee'
		public Keyword getELEVEEEleveeKeyword_2_0() { return cELEVEEEleveeKeyword_2_0; }
		
		//CRITIQUE='critique'
		public EnumLiteralDeclaration getCRITIQUEEnumLiteralDeclaration_3() { return cCRITIQUEEnumLiteralDeclaration_3; }
		
		//'critique'
		public Keyword getCRITIQUECritiqueKeyword_3_0() { return cCRITIQUECritiqueKeyword_3_0; }
	}
	public class ActionElements extends AbstractElementFinder.AbstractEnumRuleElementFinder {
		private final EnumRule rule = (EnumRule) GrammarUtil.findRuleForName(getGrammar(), "cm.enspd.phishguard.dsl.PhishGuardDsl.Action");
		private final Alternatives cAlternatives = (Alternatives)rule.eContents().get(1);
		private final EnumLiteralDeclaration cJOURNALISEREnumLiteralDeclaration_0 = (EnumLiteralDeclaration)cAlternatives.eContents().get(0);
		private final Keyword cJOURNALISERJournaliserKeyword_0_0 = (Keyword)cJOURNALISEREnumLiteralDeclaration_0.eContents().get(0);
		private final EnumLiteralDeclaration cALERTEREnumLiteralDeclaration_1 = (EnumLiteralDeclaration)cAlternatives.eContents().get(1);
		private final Keyword cALERTERAlerterKeyword_1_0 = (Keyword)cALERTEREnumLiteralDeclaration_1.eContents().get(0);
		private final EnumLiteralDeclaration cBLOQUEREnumLiteralDeclaration_2 = (EnumLiteralDeclaration)cAlternatives.eContents().get(2);
		private final Keyword cBLOQUERBloquerKeyword_2_0 = (Keyword)cBLOQUEREnumLiteralDeclaration_2.eContents().get(0);
		
		//enum Action returns Action:
		//    JOURNALISER='journaliser' | ALERTER='alerter' | BLOQUER='bloquer';
		public EnumRule getRule() { return rule; }
		
		//JOURNALISER='journaliser' | ALERTER='alerter' | BLOQUER='bloquer'
		public Alternatives getAlternatives() { return cAlternatives; }
		
		//JOURNALISER='journaliser'
		public EnumLiteralDeclaration getJOURNALISEREnumLiteralDeclaration_0() { return cJOURNALISEREnumLiteralDeclaration_0; }
		
		//'journaliser'
		public Keyword getJOURNALISERJournaliserKeyword_0_0() { return cJOURNALISERJournaliserKeyword_0_0; }
		
		//ALERTER='alerter'
		public EnumLiteralDeclaration getALERTEREnumLiteralDeclaration_1() { return cALERTEREnumLiteralDeclaration_1; }
		
		//'alerter'
		public Keyword getALERTERAlerterKeyword_1_0() { return cALERTERAlerterKeyword_1_0; }
		
		//BLOQUER='bloquer'
		public EnumLiteralDeclaration getBLOQUEREnumLiteralDeclaration_2() { return cBLOQUEREnumLiteralDeclaration_2; }
		
		//'bloquer'
		public Keyword getBLOQUERBloquerKeyword_2_0() { return cBLOQUERBloquerKeyword_2_0; }
	}
	public class SourceListeElements extends AbstractElementFinder.AbstractEnumRuleElementFinder {
		private final EnumRule rule = (EnumRule) GrammarUtil.findRuleForName(getGrammar(), "cm.enspd.phishguard.dsl.PhishGuardDsl.SourceListe");
		private final Alternatives cAlternatives = (Alternatives)rule.eContents().get(1);
		private final EnumLiteralDeclaration cPHISHTANKEnumLiteralDeclaration_0 = (EnumLiteralDeclaration)cAlternatives.eContents().get(0);
		private final Keyword cPHISHTANKPhishtankKeyword_0_0 = (Keyword)cPHISHTANKEnumLiteralDeclaration_0.eContents().get(0);
		private final EnumLiteralDeclaration cOPENPHISHEnumLiteralDeclaration_1 = (EnumLiteralDeclaration)cAlternatives.eContents().get(1);
		private final Keyword cOPENPHISHOpenphishKeyword_1_0 = (Keyword)cOPENPHISHEnumLiteralDeclaration_1.eContents().get(0);
		private final EnumLiteralDeclaration cURLHAUSEnumLiteralDeclaration_2 = (EnumLiteralDeclaration)cAlternatives.eContents().get(2);
		private final Keyword cURLHAUSUrlhausKeyword_2_0 = (Keyword)cURLHAUSEnumLiteralDeclaration_2.eContents().get(0);
		private final EnumLiteralDeclaration cINTERNEEnumLiteralDeclaration_3 = (EnumLiteralDeclaration)cAlternatives.eContents().get(3);
		private final Keyword cINTERNEInterneKeyword_3_0 = (Keyword)cINTERNEEnumLiteralDeclaration_3.eContents().get(0);
		
		//enum SourceListe returns SourceListe:
		//    PHISHTANK='phishtank' | OPENPHISH='openphish' | URLHAUS='urlhaus' | INTERNE='interne';
		public EnumRule getRule() { return rule; }
		
		//PHISHTANK='phishtank' | OPENPHISH='openphish' | URLHAUS='urlhaus' | INTERNE='interne'
		public Alternatives getAlternatives() { return cAlternatives; }
		
		//PHISHTANK='phishtank'
		public EnumLiteralDeclaration getPHISHTANKEnumLiteralDeclaration_0() { return cPHISHTANKEnumLiteralDeclaration_0; }
		
		//'phishtank'
		public Keyword getPHISHTANKPhishtankKeyword_0_0() { return cPHISHTANKPhishtankKeyword_0_0; }
		
		//OPENPHISH='openphish'
		public EnumLiteralDeclaration getOPENPHISHEnumLiteralDeclaration_1() { return cOPENPHISHEnumLiteralDeclaration_1; }
		
		//'openphish'
		public Keyword getOPENPHISHOpenphishKeyword_1_0() { return cOPENPHISHOpenphishKeyword_1_0; }
		
		//URLHAUS='urlhaus'
		public EnumLiteralDeclaration getURLHAUSEnumLiteralDeclaration_2() { return cURLHAUSEnumLiteralDeclaration_2; }
		
		//'urlhaus'
		public Keyword getURLHAUSUrlhausKeyword_2_0() { return cURLHAUSUrlhausKeyword_2_0; }
		
		//INTERNE='interne'
		public EnumLiteralDeclaration getINTERNEEnumLiteralDeclaration_3() { return cINTERNEEnumLiteralDeclaration_3; }
		
		//'interne'
		public Keyword getINTERNEInterneKeyword_3_0() { return cINTERNEInterneKeyword_3_0; }
	}
	
	private final PolitiqueDetectionElements pPolitiqueDetection;
	private final MarqueElements pMarque;
	private final ListeMotsElements pListeMots;
	private final RegleElements pRegle;
	private final ConditionElements pCondition;
	private final ImitationMarqueElements pImitationMarque;
	private final AgeDomaineElements pAgeDomaine;
	private final ExtensionSuspecteElements pExtensionSuspecte;
	private final MotsDansUrlElements pMotsDansUrl;
	private final SansHttpsElements pSansHttps;
	private final AdresseIPElements pAdresseIP;
	private final LongueurUrlElements pLongueurUrl;
	private final RaccourcisseurElements pRaccourcisseur;
	private final ListeNoireElements pListeNoire;
	private final OperateurElements eOperateur;
	private final SeveriteElements eSeverite;
	private final ActionElements eAction;
	private final SourceListeElements eSourceListe;
	
	private final Grammar grammar;
	
	private final TerminalsGrammarAccess gaTerminals;

	@Inject
	public PhishGuardDslGrammarAccess(GrammarProvider grammarProvider,
			TerminalsGrammarAccess gaTerminals) {
		this.grammar = internalFindGrammar(grammarProvider);
		this.gaTerminals = gaTerminals;
		this.pPolitiqueDetection = new PolitiqueDetectionElements();
		this.pMarque = new MarqueElements();
		this.pListeMots = new ListeMotsElements();
		this.pRegle = new RegleElements();
		this.pCondition = new ConditionElements();
		this.pImitationMarque = new ImitationMarqueElements();
		this.pAgeDomaine = new AgeDomaineElements();
		this.pExtensionSuspecte = new ExtensionSuspecteElements();
		this.pMotsDansUrl = new MotsDansUrlElements();
		this.pSansHttps = new SansHttpsElements();
		this.pAdresseIP = new AdresseIPElements();
		this.pLongueurUrl = new LongueurUrlElements();
		this.pRaccourcisseur = new RaccourcisseurElements();
		this.pListeNoire = new ListeNoireElements();
		this.eOperateur = new OperateurElements();
		this.eSeverite = new SeveriteElements();
		this.eAction = new ActionElements();
		this.eSourceListe = new SourceListeElements();
	}
	
	protected Grammar internalFindGrammar(GrammarProvider grammarProvider) {
		Grammar grammar = grammarProvider.getGrammar(this);
		while (grammar != null) {
			if ("cm.enspd.phishguard.dsl.PhishGuardDsl".equals(grammar.getName())) {
				return grammar;
			}
			List<Grammar> grammars = grammar.getUsedGrammars();
			if (!grammars.isEmpty()) {
				grammar = grammars.iterator().next();
			} else {
				return null;
			}
		}
		return grammar;
	}
	
	@Override
	public Grammar getGrammar() {
		return grammar;
	}
	
	
	public TerminalsGrammarAccess getTerminalsGrammarAccess() {
		return gaTerminals;
	}

	
	//// ---------------- Racine ----------------
	//PolitiqueDetection returns PolitiqueDetection:
	//    'politique' name=ID '{'
	//        'seuils' 'suspect' seuilSuspect=INT 'dangereux' seuilDangereux=INT
	//        (marques+=Marque | listes+=ListeMots)*
	//        regles+=Regle+
	//    '}';
	public PolitiqueDetectionElements getPolitiqueDetectionAccess() {
		return pPolitiqueDetection;
	}
	
	public ParserRule getPolitiqueDetectionRule() {
		return getPolitiqueDetectionAccess().getRule();
	}
	
	//// ---------------- Référentiels ----------------
	//Marque returns Marque:
	//    'marque' name=ID (libelle=STRING)?
	//        'domaines' domainesOfficiels+=STRING (',' domainesOfficiels+=STRING)*;
	public MarqueElements getMarqueAccess() {
		return pMarque;
	}
	
	public ParserRule getMarqueRule() {
		return getMarqueAccess().getRule();
	}
	
	//ListeMots returns ListeMots:
	//    'mots' name=ID '=' '[' mots+=STRING (',' mots+=STRING)* ']';
	public ListeMotsElements getListeMotsAccess() {
		return pListeMots;
	}
	
	public ParserRule getListeMotsRule() {
		return getListeMotsAccess().getRule();
	}
	
	//// ---------------- Règles ----------------
	//Regle returns Regle:
	//    'regle' name=ID (desactivee?='desactivee')? '{'
	//        ('description' description=STRING)?
	//        'si' operateur=Operateur '{'
	//            conditions+=Condition+
	//        '}'
	//        'alors' 'score' score=INT 'niveau' severite=Severite 'action' action=Action
	//    '}';
	public RegleElements getRegleAccess() {
		return pRegle;
	}
	
	public ParserRule getRegleRule() {
		return getRegleAccess().getRule();
	}
	
	//// Condition est abstraite : une alternative par sous-classe concrète
	//Condition returns Condition:
	//      ImitationMarque
	//    | AgeDomaine
	//    | ExtensionSuspecte
	//    | MotsDansUrl
	//    | SansHttps
	//    | AdresseIP
	//    | LongueurUrl
	//    | Raccourcisseur
	//    | ListeNoire;
	public ConditionElements getConditionAccess() {
		return pCondition;
	}
	
	public ParserRule getConditionRule() {
		return getConditionAccess().getRule();
	}
	
	//ImitationMarque returns ImitationMarque:
	//    'imite' marque=[Marque|ID] ('distance' distanceMax=INT)?;
	public ImitationMarqueElements getImitationMarqueAccess() {
		return pImitationMarque;
	}
	
	public ParserRule getImitationMarqueRule() {
		return getImitationMarqueAccess().getRule();
	}
	
	//AgeDomaine returns AgeDomaine:
	//    'domaine_recent' joursMax=INT 'jours';
	public AgeDomaineElements getAgeDomaineAccess() {
		return pAgeDomaine;
	}
	
	public ParserRule getAgeDomaineRule() {
		return getAgeDomaineAccess().getRule();
	}
	
	//ExtensionSuspecte returns ExtensionSuspecte:
	//    'extension_parmi' '[' extensions+=STRING (',' extensions+=STRING)* ']';
	public ExtensionSuspecteElements getExtensionSuspecteAccess() {
		return pExtensionSuspecte;
	}
	
	public ParserRule getExtensionSuspecteRule() {
		return getExtensionSuspecteAccess().getRule();
	}
	
	//MotsDansUrl returns MotsDansUrl:
	//    'url_contient' liste=[ListeMots|ID];
	public MotsDansUrlElements getMotsDansUrlAccess() {
		return pMotsDansUrl;
	}
	
	public ParserRule getMotsDansUrlRule() {
		return getMotsDansUrlAccess().getRule();
	}
	
	//SansHttps returns SansHttps:
	//    {SansHttps} 'sans_https';
	public SansHttpsElements getSansHttpsAccess() {
		return pSansHttps;
	}
	
	public ParserRule getSansHttpsRule() {
		return getSansHttpsAccess().getRule();
	}
	
	//AdresseIP returns AdresseIP:
	//    {AdresseIP} 'hote_ip';
	public AdresseIPElements getAdresseIPAccess() {
		return pAdresseIP;
	}
	
	public ParserRule getAdresseIPRule() {
		return getAdresseIPAccess().getRule();
	}
	
	//LongueurUrl returns LongueurUrl:
	//    'url_longueur' '>' max=INT;
	public LongueurUrlElements getLongueurUrlAccess() {
		return pLongueurUrl;
	}
	
	public ParserRule getLongueurUrlRule() {
		return getLongueurUrlAccess().getRule();
	}
	
	//Raccourcisseur returns Raccourcisseur:
	//    {Raccourcisseur} 'lien_raccourci';
	public RaccourcisseurElements getRaccourcisseurAccess() {
		return pRaccourcisseur;
	}
	
	public ParserRule getRaccourcisseurRule() {
		return getRaccourcisseurAccess().getRule();
	}
	
	//ListeNoire returns ListeNoire:
	//    'liste_noire' source=SourceListe;
	public ListeNoireElements getListeNoireAccess() {
		return pListeNoire;
	}
	
	public ParserRule getListeNoireRule() {
		return getListeNoireAccess().getRule();
	}
	
	//// ---------------- Énumérations (littéraux du métamodèle) ----------------
	//enum Operateur returns Operateur:
	//    ET='toutes' | OU='au_moins_une';
	public OperateurElements getOperateurAccess() {
		return eOperateur;
	}
	
	public EnumRule getOperateurRule() {
		return getOperateurAccess().getRule();
	}
	
	//enum Severite returns Severite:
	//    FAIBLE='faible' | MOYENNE='moyenne' | ELEVEE='elevee' | CRITIQUE='critique';
	public SeveriteElements getSeveriteAccess() {
		return eSeverite;
	}
	
	public EnumRule getSeveriteRule() {
		return getSeveriteAccess().getRule();
	}
	
	//enum Action returns Action:
	//    JOURNALISER='journaliser' | ALERTER='alerter' | BLOQUER='bloquer';
	public ActionElements getActionAccess() {
		return eAction;
	}
	
	public EnumRule getActionRule() {
		return getActionAccess().getRule();
	}
	
	//enum SourceListe returns SourceListe:
	//    PHISHTANK='phishtank' | OPENPHISH='openphish' | URLHAUS='urlhaus' | INTERNE='interne';
	public SourceListeElements getSourceListeAccess() {
		return eSourceListe;
	}
	
	public EnumRule getSourceListeRule() {
		return getSourceListeAccess().getRule();
	}
	
	//terminal ID: '^'?('a'..'z'|'A'..'Z'|'_') ('a'..'z'|'A'..'Z'|'_'|'0'..'9')*;
	public TerminalRule getIDRule() {
		return gaTerminals.getIDRule();
	}
	
	//terminal INT returns ecore::EInt: ('0'..'9')+;
	public TerminalRule getINTRule() {
		return gaTerminals.getINTRule();
	}
	
	//terminal STRING:
	//            '"' ( '\\' . /* 'b'|'t'|'n'|'f'|'r'|'u'|'"'|"'"|'\\' */ | !('\\'|'"') )* '"' |
	//            "'" ( '\\' . /* 'b'|'t'|'n'|'f'|'r'|'u'|'"'|"'"|'\\' */ | !('\\'|"'") )* "'"
	//        ;
	public TerminalRule getSTRINGRule() {
		return gaTerminals.getSTRINGRule();
	}
	
	//terminal ML_COMMENT : '/*' -> '*/';
	public TerminalRule getML_COMMENTRule() {
		return gaTerminals.getML_COMMENTRule();
	}
	
	//terminal SL_COMMENT : '//' !('\n'|'\r')* ('\r'? '\n')?;
	public TerminalRule getSL_COMMENTRule() {
		return gaTerminals.getSL_COMMENTRule();
	}
	
	//terminal WS         : (' '|'\t'|'\r'|'\n')+;
	public TerminalRule getWSRule() {
		return gaTerminals.getWSRule();
	}
	
	//terminal ANY_OTHER: .;
	public TerminalRule getANY_OTHERRule() {
		return gaTerminals.getANY_OTHERRule();
	}
}
