/*
 * Généré par Xtext 2.31.0
 */
grammar InternalPhishGuardDsl;

options {
	superClass=AbstractInternalAntlrParser;
}

@lexer::header {
package cm.enspd.phishguard.dsl.parser.antlr.internal;

// Hack: Use our own Lexer superclass by means of import. 
// Currently there is no other way to specify the superclass for the lexer.
import org.eclipse.xtext.parser.antlr.Lexer;
}

@parser::header {
package cm.enspd.phishguard.dsl.parser.antlr.internal;

import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.common.util.Enumerator;
import org.eclipse.xtext.parser.antlr.AbstractInternalAntlrParser;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.parser.antlr.AntlrDatatypeRuleToken;
import cm.enspd.phishguard.dsl.services.PhishGuardDslGrammarAccess;

}

@parser::members {

 	private PhishGuardDslGrammarAccess grammarAccess;

    public InternalPhishGuardDslParser(TokenStream input, PhishGuardDslGrammarAccess grammarAccess) {
        this(input);
        this.grammarAccess = grammarAccess;
        registerRules(grammarAccess.getGrammar());
    }

    @Override
    protected String getFirstRuleName() {
    	return "PolitiqueDetection";
   	}

   	@Override
   	protected PhishGuardDslGrammarAccess getGrammarAccess() {
   		return grammarAccess;
   	}

}

@rulecatch {
    catch (RecognitionException re) {
        recover(input,re);
        appendSkippedTokens();
    }
}

// Entry rule entryRulePolitiqueDetection
entryRulePolitiqueDetection returns [EObject current=null]:
	{ newCompositeNode(grammarAccess.getPolitiqueDetectionRule()); }
	iv_rulePolitiqueDetection=rulePolitiqueDetection
	{ $current=$iv_rulePolitiqueDetection.current; }
	EOF;

// Rule PolitiqueDetection
rulePolitiqueDetection returns [EObject current=null]
@init {
	enterRule();
}
@after {
	leaveRule();
}:
	(
		otherlv_0='politique'
		{
			newLeafNode(otherlv_0, grammarAccess.getPolitiqueDetectionAccess().getPolitiqueKeyword_0());
		}
		(
			(
				lv_name_1_0=RULE_ID
				{
					newLeafNode(lv_name_1_0, grammarAccess.getPolitiqueDetectionAccess().getNameIDTerminalRuleCall_1_0());
				}
				{
					if ($current==null) {
						$current = createModelElement(grammarAccess.getPolitiqueDetectionRule());
					}
					setWithLastConsumed(
						$current,
						"name",
						lv_name_1_0,
						"org.eclipse.xtext.common.Terminals.ID");
				}
			)
		)
		otherlv_2='{'
		{
			newLeafNode(otherlv_2, grammarAccess.getPolitiqueDetectionAccess().getLeftCurlyBracketKeyword_2());
		}
		otherlv_3='seuils'
		{
			newLeafNode(otherlv_3, grammarAccess.getPolitiqueDetectionAccess().getSeuilsKeyword_3());
		}
		otherlv_4='suspect'
		{
			newLeafNode(otherlv_4, grammarAccess.getPolitiqueDetectionAccess().getSuspectKeyword_4());
		}
		(
			(
				lv_seuilSuspect_5_0=RULE_INT
				{
					newLeafNode(lv_seuilSuspect_5_0, grammarAccess.getPolitiqueDetectionAccess().getSeuilSuspectINTTerminalRuleCall_5_0());
				}
				{
					if ($current==null) {
						$current = createModelElement(grammarAccess.getPolitiqueDetectionRule());
					}
					setWithLastConsumed(
						$current,
						"seuilSuspect",
						lv_seuilSuspect_5_0,
						"org.eclipse.xtext.common.Terminals.INT");
				}
			)
		)
		otherlv_6='dangereux'
		{
			newLeafNode(otherlv_6, grammarAccess.getPolitiqueDetectionAccess().getDangereuxKeyword_6());
		}
		(
			(
				lv_seuilDangereux_7_0=RULE_INT
				{
					newLeafNode(lv_seuilDangereux_7_0, grammarAccess.getPolitiqueDetectionAccess().getSeuilDangereuxINTTerminalRuleCall_7_0());
				}
				{
					if ($current==null) {
						$current = createModelElement(grammarAccess.getPolitiqueDetectionRule());
					}
					setWithLastConsumed(
						$current,
						"seuilDangereux",
						lv_seuilDangereux_7_0,
						"org.eclipse.xtext.common.Terminals.INT");
				}
			)
		)
		(
			(
				(
					{
						newCompositeNode(grammarAccess.getPolitiqueDetectionAccess().getMarquesMarqueParserRuleCall_8_0_0());
					}
					lv_marques_8_0=ruleMarque
					{
						if ($current==null) {
							$current = createModelElementForParent(grammarAccess.getPolitiqueDetectionRule());
						}
						add(
							$current,
							"marques",
							lv_marques_8_0,
							"cm.enspd.phishguard.dsl.PhishGuardDsl.Marque");
						afterParserOrEnumRuleCall();
					}
				)
			)
			    |
			(
				(
					{
						newCompositeNode(grammarAccess.getPolitiqueDetectionAccess().getListesListeMotsParserRuleCall_8_1_0());
					}
					lv_listes_9_0=ruleListeMots
					{
						if ($current==null) {
							$current = createModelElementForParent(grammarAccess.getPolitiqueDetectionRule());
						}
						add(
							$current,
							"listes",
							lv_listes_9_0,
							"cm.enspd.phishguard.dsl.PhishGuardDsl.ListeMots");
						afterParserOrEnumRuleCall();
					}
				)
			)
		)*
		(
			(
				{
					newCompositeNode(grammarAccess.getPolitiqueDetectionAccess().getReglesRegleParserRuleCall_9_0());
				}
				lv_regles_10_0=ruleRegle
				{
					if ($current==null) {
						$current = createModelElementForParent(grammarAccess.getPolitiqueDetectionRule());
					}
					add(
						$current,
						"regles",
						lv_regles_10_0,
						"cm.enspd.phishguard.dsl.PhishGuardDsl.Regle");
					afterParserOrEnumRuleCall();
				}
			)
		)+
		otherlv_11='}'
		{
			newLeafNode(otherlv_11, grammarAccess.getPolitiqueDetectionAccess().getRightCurlyBracketKeyword_10());
		}
	)
;

// Entry rule entryRuleMarque
entryRuleMarque returns [EObject current=null]:
	{ newCompositeNode(grammarAccess.getMarqueRule()); }
	iv_ruleMarque=ruleMarque
	{ $current=$iv_ruleMarque.current; }
	EOF;

// Rule Marque
ruleMarque returns [EObject current=null]
@init {
	enterRule();
}
@after {
	leaveRule();
}:
	(
		otherlv_0='marque'
		{
			newLeafNode(otherlv_0, grammarAccess.getMarqueAccess().getMarqueKeyword_0());
		}
		(
			(
				lv_name_1_0=RULE_ID
				{
					newLeafNode(lv_name_1_0, grammarAccess.getMarqueAccess().getNameIDTerminalRuleCall_1_0());
				}
				{
					if ($current==null) {
						$current = createModelElement(grammarAccess.getMarqueRule());
					}
					setWithLastConsumed(
						$current,
						"name",
						lv_name_1_0,
						"org.eclipse.xtext.common.Terminals.ID");
				}
			)
		)
		(
			(
				lv_libelle_2_0=RULE_STRING
				{
					newLeafNode(lv_libelle_2_0, grammarAccess.getMarqueAccess().getLibelleSTRINGTerminalRuleCall_2_0());
				}
				{
					if ($current==null) {
						$current = createModelElement(grammarAccess.getMarqueRule());
					}
					setWithLastConsumed(
						$current,
						"libelle",
						lv_libelle_2_0,
						"org.eclipse.xtext.common.Terminals.STRING");
				}
			)
		)?
		otherlv_3='domaines'
		{
			newLeafNode(otherlv_3, grammarAccess.getMarqueAccess().getDomainesKeyword_3());
		}
		(
			(
				lv_domainesOfficiels_4_0=RULE_STRING
				{
					newLeafNode(lv_domainesOfficiels_4_0, grammarAccess.getMarqueAccess().getDomainesOfficielsSTRINGTerminalRuleCall_4_0());
				}
				{
					if ($current==null) {
						$current = createModelElement(grammarAccess.getMarqueRule());
					}
					addWithLastConsumed(
						$current,
						"domainesOfficiels",
						lv_domainesOfficiels_4_0,
						"org.eclipse.xtext.common.Terminals.STRING");
				}
			)
		)
		(
			otherlv_5=','
			{
				newLeafNode(otherlv_5, grammarAccess.getMarqueAccess().getCommaKeyword_5_0());
			}
			(
				(
					lv_domainesOfficiels_6_0=RULE_STRING
					{
						newLeafNode(lv_domainesOfficiels_6_0, grammarAccess.getMarqueAccess().getDomainesOfficielsSTRINGTerminalRuleCall_5_1_0());
					}
					{
						if ($current==null) {
							$current = createModelElement(grammarAccess.getMarqueRule());
						}
						addWithLastConsumed(
							$current,
							"domainesOfficiels",
							lv_domainesOfficiels_6_0,
							"org.eclipse.xtext.common.Terminals.STRING");
					}
				)
			)
		)*
	)
;

// Entry rule entryRuleListeMots
entryRuleListeMots returns [EObject current=null]:
	{ newCompositeNode(grammarAccess.getListeMotsRule()); }
	iv_ruleListeMots=ruleListeMots
	{ $current=$iv_ruleListeMots.current; }
	EOF;

// Rule ListeMots
ruleListeMots returns [EObject current=null]
@init {
	enterRule();
}
@after {
	leaveRule();
}:
	(
		otherlv_0='mots'
		{
			newLeafNode(otherlv_0, grammarAccess.getListeMotsAccess().getMotsKeyword_0());
		}
		(
			(
				lv_name_1_0=RULE_ID
				{
					newLeafNode(lv_name_1_0, grammarAccess.getListeMotsAccess().getNameIDTerminalRuleCall_1_0());
				}
				{
					if ($current==null) {
						$current = createModelElement(grammarAccess.getListeMotsRule());
					}
					setWithLastConsumed(
						$current,
						"name",
						lv_name_1_0,
						"org.eclipse.xtext.common.Terminals.ID");
				}
			)
		)
		otherlv_2='='
		{
			newLeafNode(otherlv_2, grammarAccess.getListeMotsAccess().getEqualsSignKeyword_2());
		}
		otherlv_3='['
		{
			newLeafNode(otherlv_3, grammarAccess.getListeMotsAccess().getLeftSquareBracketKeyword_3());
		}
		(
			(
				lv_mots_4_0=RULE_STRING
				{
					newLeafNode(lv_mots_4_0, grammarAccess.getListeMotsAccess().getMotsSTRINGTerminalRuleCall_4_0());
				}
				{
					if ($current==null) {
						$current = createModelElement(grammarAccess.getListeMotsRule());
					}
					addWithLastConsumed(
						$current,
						"mots",
						lv_mots_4_0,
						"org.eclipse.xtext.common.Terminals.STRING");
				}
			)
		)
		(
			otherlv_5=','
			{
				newLeafNode(otherlv_5, grammarAccess.getListeMotsAccess().getCommaKeyword_5_0());
			}
			(
				(
					lv_mots_6_0=RULE_STRING
					{
						newLeafNode(lv_mots_6_0, grammarAccess.getListeMotsAccess().getMotsSTRINGTerminalRuleCall_5_1_0());
					}
					{
						if ($current==null) {
							$current = createModelElement(grammarAccess.getListeMotsRule());
						}
						addWithLastConsumed(
							$current,
							"mots",
							lv_mots_6_0,
							"org.eclipse.xtext.common.Terminals.STRING");
					}
				)
			)
		)*
		otherlv_7=']'
		{
			newLeafNode(otherlv_7, grammarAccess.getListeMotsAccess().getRightSquareBracketKeyword_6());
		}
	)
;

// Entry rule entryRuleRegle
entryRuleRegle returns [EObject current=null]:
	{ newCompositeNode(grammarAccess.getRegleRule()); }
	iv_ruleRegle=ruleRegle
	{ $current=$iv_ruleRegle.current; }
	EOF;

// Rule Regle
ruleRegle returns [EObject current=null]
@init {
	enterRule();
}
@after {
	leaveRule();
}:
	(
		otherlv_0='regle'
		{
			newLeafNode(otherlv_0, grammarAccess.getRegleAccess().getRegleKeyword_0());
		}
		(
			(
				lv_name_1_0=RULE_ID
				{
					newLeafNode(lv_name_1_0, grammarAccess.getRegleAccess().getNameIDTerminalRuleCall_1_0());
				}
				{
					if ($current==null) {
						$current = createModelElement(grammarAccess.getRegleRule());
					}
					setWithLastConsumed(
						$current,
						"name",
						lv_name_1_0,
						"org.eclipse.xtext.common.Terminals.ID");
				}
			)
		)
		(
			(
				lv_desactivee_2_0='desactivee'
				{
					newLeafNode(lv_desactivee_2_0, grammarAccess.getRegleAccess().getDesactiveeDesactiveeKeyword_2_0());
				}
				{
					if ($current==null) {
						$current = createModelElement(grammarAccess.getRegleRule());
					}
					setWithLastConsumed($current, "desactivee", lv_desactivee_2_0 != null, "desactivee");
				}
			)
		)?
		otherlv_3='{'
		{
			newLeafNode(otherlv_3, grammarAccess.getRegleAccess().getLeftCurlyBracketKeyword_3());
		}
		(
			otherlv_4='description'
			{
				newLeafNode(otherlv_4, grammarAccess.getRegleAccess().getDescriptionKeyword_4_0());
			}
			(
				(
					lv_description_5_0=RULE_STRING
					{
						newLeafNode(lv_description_5_0, grammarAccess.getRegleAccess().getDescriptionSTRINGTerminalRuleCall_4_1_0());
					}
					{
						if ($current==null) {
							$current = createModelElement(grammarAccess.getRegleRule());
						}
						setWithLastConsumed(
							$current,
							"description",
							lv_description_5_0,
							"org.eclipse.xtext.common.Terminals.STRING");
					}
				)
			)
		)?
		otherlv_6='si'
		{
			newLeafNode(otherlv_6, grammarAccess.getRegleAccess().getSiKeyword_5());
		}
		(
			(
				{
					newCompositeNode(grammarAccess.getRegleAccess().getOperateurOperateurEnumRuleCall_6_0());
				}
				lv_operateur_7_0=ruleOperateur
				{
					if ($current==null) {
						$current = createModelElementForParent(grammarAccess.getRegleRule());
					}
					set(
						$current,
						"operateur",
						lv_operateur_7_0,
						"cm.enspd.phishguard.dsl.PhishGuardDsl.Operateur");
					afterParserOrEnumRuleCall();
				}
			)
		)
		otherlv_8='{'
		{
			newLeafNode(otherlv_8, grammarAccess.getRegleAccess().getLeftCurlyBracketKeyword_7());
		}
		(
			(
				{
					newCompositeNode(grammarAccess.getRegleAccess().getConditionsConditionParserRuleCall_8_0());
				}
				lv_conditions_9_0=ruleCondition
				{
					if ($current==null) {
						$current = createModelElementForParent(grammarAccess.getRegleRule());
					}
					add(
						$current,
						"conditions",
						lv_conditions_9_0,
						"cm.enspd.phishguard.dsl.PhishGuardDsl.Condition");
					afterParserOrEnumRuleCall();
				}
			)
		)+
		otherlv_10='}'
		{
			newLeafNode(otherlv_10, grammarAccess.getRegleAccess().getRightCurlyBracketKeyword_9());
		}
		otherlv_11='alors'
		{
			newLeafNode(otherlv_11, grammarAccess.getRegleAccess().getAlorsKeyword_10());
		}
		otherlv_12='score'
		{
			newLeafNode(otherlv_12, grammarAccess.getRegleAccess().getScoreKeyword_11());
		}
		(
			(
				lv_score_13_0=RULE_INT
				{
					newLeafNode(lv_score_13_0, grammarAccess.getRegleAccess().getScoreINTTerminalRuleCall_12_0());
				}
				{
					if ($current==null) {
						$current = createModelElement(grammarAccess.getRegleRule());
					}
					setWithLastConsumed(
						$current,
						"score",
						lv_score_13_0,
						"org.eclipse.xtext.common.Terminals.INT");
				}
			)
		)
		otherlv_14='niveau'
		{
			newLeafNode(otherlv_14, grammarAccess.getRegleAccess().getNiveauKeyword_13());
		}
		(
			(
				{
					newCompositeNode(grammarAccess.getRegleAccess().getSeveriteSeveriteEnumRuleCall_14_0());
				}
				lv_severite_15_0=ruleSeverite
				{
					if ($current==null) {
						$current = createModelElementForParent(grammarAccess.getRegleRule());
					}
					set(
						$current,
						"severite",
						lv_severite_15_0,
						"cm.enspd.phishguard.dsl.PhishGuardDsl.Severite");
					afterParserOrEnumRuleCall();
				}
			)
		)
		otherlv_16='action'
		{
			newLeafNode(otherlv_16, grammarAccess.getRegleAccess().getActionKeyword_15());
		}
		(
			(
				{
					newCompositeNode(grammarAccess.getRegleAccess().getActionActionEnumRuleCall_16_0());
				}
				lv_action_17_0=ruleAction
				{
					if ($current==null) {
						$current = createModelElementForParent(grammarAccess.getRegleRule());
					}
					set(
						$current,
						"action",
						lv_action_17_0,
						"cm.enspd.phishguard.dsl.PhishGuardDsl.Action");
					afterParserOrEnumRuleCall();
				}
			)
		)
		otherlv_18='}'
		{
			newLeafNode(otherlv_18, grammarAccess.getRegleAccess().getRightCurlyBracketKeyword_17());
		}
	)
;

// Entry rule entryRuleCondition
entryRuleCondition returns [EObject current=null]:
	{ newCompositeNode(grammarAccess.getConditionRule()); }
	iv_ruleCondition=ruleCondition
	{ $current=$iv_ruleCondition.current; }
	EOF;

// Rule Condition
ruleCondition returns [EObject current=null]
@init {
	enterRule();
}
@after {
	leaveRule();
}:
	(
		{
			newCompositeNode(grammarAccess.getConditionAccess().getImitationMarqueParserRuleCall_0());
		}
		this_ImitationMarque_0=ruleImitationMarque
		{
			$current = $this_ImitationMarque_0.current;
			afterParserOrEnumRuleCall();
		}
		    |
		{
			newCompositeNode(grammarAccess.getConditionAccess().getAgeDomaineParserRuleCall_1());
		}
		this_AgeDomaine_1=ruleAgeDomaine
		{
			$current = $this_AgeDomaine_1.current;
			afterParserOrEnumRuleCall();
		}
		    |
		{
			newCompositeNode(grammarAccess.getConditionAccess().getExtensionSuspecteParserRuleCall_2());
		}
		this_ExtensionSuspecte_2=ruleExtensionSuspecte
		{
			$current = $this_ExtensionSuspecte_2.current;
			afterParserOrEnumRuleCall();
		}
		    |
		{
			newCompositeNode(grammarAccess.getConditionAccess().getMotsDansUrlParserRuleCall_3());
		}
		this_MotsDansUrl_3=ruleMotsDansUrl
		{
			$current = $this_MotsDansUrl_3.current;
			afterParserOrEnumRuleCall();
		}
		    |
		{
			newCompositeNode(grammarAccess.getConditionAccess().getSansHttpsParserRuleCall_4());
		}
		this_SansHttps_4=ruleSansHttps
		{
			$current = $this_SansHttps_4.current;
			afterParserOrEnumRuleCall();
		}
		    |
		{
			newCompositeNode(grammarAccess.getConditionAccess().getAdresseIPParserRuleCall_5());
		}
		this_AdresseIP_5=ruleAdresseIP
		{
			$current = $this_AdresseIP_5.current;
			afterParserOrEnumRuleCall();
		}
		    |
		{
			newCompositeNode(grammarAccess.getConditionAccess().getLongueurUrlParserRuleCall_6());
		}
		this_LongueurUrl_6=ruleLongueurUrl
		{
			$current = $this_LongueurUrl_6.current;
			afterParserOrEnumRuleCall();
		}
		    |
		{
			newCompositeNode(grammarAccess.getConditionAccess().getRaccourcisseurParserRuleCall_7());
		}
		this_Raccourcisseur_7=ruleRaccourcisseur
		{
			$current = $this_Raccourcisseur_7.current;
			afterParserOrEnumRuleCall();
		}
		    |
		{
			newCompositeNode(grammarAccess.getConditionAccess().getListeNoireParserRuleCall_8());
		}
		this_ListeNoire_8=ruleListeNoire
		{
			$current = $this_ListeNoire_8.current;
			afterParserOrEnumRuleCall();
		}
	)
;

// Entry rule entryRuleImitationMarque
entryRuleImitationMarque returns [EObject current=null]:
	{ newCompositeNode(grammarAccess.getImitationMarqueRule()); }
	iv_ruleImitationMarque=ruleImitationMarque
	{ $current=$iv_ruleImitationMarque.current; }
	EOF;

// Rule ImitationMarque
ruleImitationMarque returns [EObject current=null]
@init {
	enterRule();
}
@after {
	leaveRule();
}:
	(
		otherlv_0='imite'
		{
			newLeafNode(otherlv_0, grammarAccess.getImitationMarqueAccess().getImiteKeyword_0());
		}
		(
			(
				{
					if ($current==null) {
						$current = createModelElement(grammarAccess.getImitationMarqueRule());
					}
				}
				otherlv_1=RULE_ID
				{
					newLeafNode(otherlv_1, grammarAccess.getImitationMarqueAccess().getMarqueMarqueCrossReference_1_0());
				}
			)
		)
		(
			otherlv_2='distance'
			{
				newLeafNode(otherlv_2, grammarAccess.getImitationMarqueAccess().getDistanceKeyword_2_0());
			}
			(
				(
					lv_distanceMax_3_0=RULE_INT
					{
						newLeafNode(lv_distanceMax_3_0, grammarAccess.getImitationMarqueAccess().getDistanceMaxINTTerminalRuleCall_2_1_0());
					}
					{
						if ($current==null) {
							$current = createModelElement(grammarAccess.getImitationMarqueRule());
						}
						setWithLastConsumed(
							$current,
							"distanceMax",
							lv_distanceMax_3_0,
							"org.eclipse.xtext.common.Terminals.INT");
					}
				)
			)
		)?
	)
;

// Entry rule entryRuleAgeDomaine
entryRuleAgeDomaine returns [EObject current=null]:
	{ newCompositeNode(grammarAccess.getAgeDomaineRule()); }
	iv_ruleAgeDomaine=ruleAgeDomaine
	{ $current=$iv_ruleAgeDomaine.current; }
	EOF;

// Rule AgeDomaine
ruleAgeDomaine returns [EObject current=null]
@init {
	enterRule();
}
@after {
	leaveRule();
}:
	(
		otherlv_0='domaine_recent'
		{
			newLeafNode(otherlv_0, grammarAccess.getAgeDomaineAccess().getDomaine_recentKeyword_0());
		}
		(
			(
				lv_joursMax_1_0=RULE_INT
				{
					newLeafNode(lv_joursMax_1_0, grammarAccess.getAgeDomaineAccess().getJoursMaxINTTerminalRuleCall_1_0());
				}
				{
					if ($current==null) {
						$current = createModelElement(grammarAccess.getAgeDomaineRule());
					}
					setWithLastConsumed(
						$current,
						"joursMax",
						lv_joursMax_1_0,
						"org.eclipse.xtext.common.Terminals.INT");
				}
			)
		)
		otherlv_2='jours'
		{
			newLeafNode(otherlv_2, grammarAccess.getAgeDomaineAccess().getJoursKeyword_2());
		}
	)
;

// Entry rule entryRuleExtensionSuspecte
entryRuleExtensionSuspecte returns [EObject current=null]:
	{ newCompositeNode(grammarAccess.getExtensionSuspecteRule()); }
	iv_ruleExtensionSuspecte=ruleExtensionSuspecte
	{ $current=$iv_ruleExtensionSuspecte.current; }
	EOF;

// Rule ExtensionSuspecte
ruleExtensionSuspecte returns [EObject current=null]
@init {
	enterRule();
}
@after {
	leaveRule();
}:
	(
		otherlv_0='extension_parmi'
		{
			newLeafNode(otherlv_0, grammarAccess.getExtensionSuspecteAccess().getExtension_parmiKeyword_0());
		}
		otherlv_1='['
		{
			newLeafNode(otherlv_1, grammarAccess.getExtensionSuspecteAccess().getLeftSquareBracketKeyword_1());
		}
		(
			(
				lv_extensions_2_0=RULE_STRING
				{
					newLeafNode(lv_extensions_2_0, grammarAccess.getExtensionSuspecteAccess().getExtensionsSTRINGTerminalRuleCall_2_0());
				}
				{
					if ($current==null) {
						$current = createModelElement(grammarAccess.getExtensionSuspecteRule());
					}
					addWithLastConsumed(
						$current,
						"extensions",
						lv_extensions_2_0,
						"org.eclipse.xtext.common.Terminals.STRING");
				}
			)
		)
		(
			otherlv_3=','
			{
				newLeafNode(otherlv_3, grammarAccess.getExtensionSuspecteAccess().getCommaKeyword_3_0());
			}
			(
				(
					lv_extensions_4_0=RULE_STRING
					{
						newLeafNode(lv_extensions_4_0, grammarAccess.getExtensionSuspecteAccess().getExtensionsSTRINGTerminalRuleCall_3_1_0());
					}
					{
						if ($current==null) {
							$current = createModelElement(grammarAccess.getExtensionSuspecteRule());
						}
						addWithLastConsumed(
							$current,
							"extensions",
							lv_extensions_4_0,
							"org.eclipse.xtext.common.Terminals.STRING");
					}
				)
			)
		)*
		otherlv_5=']'
		{
			newLeafNode(otherlv_5, grammarAccess.getExtensionSuspecteAccess().getRightSquareBracketKeyword_4());
		}
	)
;

// Entry rule entryRuleMotsDansUrl
entryRuleMotsDansUrl returns [EObject current=null]:
	{ newCompositeNode(grammarAccess.getMotsDansUrlRule()); }
	iv_ruleMotsDansUrl=ruleMotsDansUrl
	{ $current=$iv_ruleMotsDansUrl.current; }
	EOF;

// Rule MotsDansUrl
ruleMotsDansUrl returns [EObject current=null]
@init {
	enterRule();
}
@after {
	leaveRule();
}:
	(
		otherlv_0='url_contient'
		{
			newLeafNode(otherlv_0, grammarAccess.getMotsDansUrlAccess().getUrl_contientKeyword_0());
		}
		(
			(
				{
					if ($current==null) {
						$current = createModelElement(grammarAccess.getMotsDansUrlRule());
					}
				}
				otherlv_1=RULE_ID
				{
					newLeafNode(otherlv_1, grammarAccess.getMotsDansUrlAccess().getListeListeMotsCrossReference_1_0());
				}
			)
		)
	)
;

// Entry rule entryRuleSansHttps
entryRuleSansHttps returns [EObject current=null]:
	{ newCompositeNode(grammarAccess.getSansHttpsRule()); }
	iv_ruleSansHttps=ruleSansHttps
	{ $current=$iv_ruleSansHttps.current; }
	EOF;

// Rule SansHttps
ruleSansHttps returns [EObject current=null]
@init {
	enterRule();
}
@after {
	leaveRule();
}:
	(
		(
			{
				$current = forceCreateModelElement(
					grammarAccess.getSansHttpsAccess().getSansHttpsAction_0(),
					$current);
			}
		)
		otherlv_1='sans_https'
		{
			newLeafNode(otherlv_1, grammarAccess.getSansHttpsAccess().getSans_httpsKeyword_1());
		}
	)
;

// Entry rule entryRuleAdresseIP
entryRuleAdresseIP returns [EObject current=null]:
	{ newCompositeNode(grammarAccess.getAdresseIPRule()); }
	iv_ruleAdresseIP=ruleAdresseIP
	{ $current=$iv_ruleAdresseIP.current; }
	EOF;

// Rule AdresseIP
ruleAdresseIP returns [EObject current=null]
@init {
	enterRule();
}
@after {
	leaveRule();
}:
	(
		(
			{
				$current = forceCreateModelElement(
					grammarAccess.getAdresseIPAccess().getAdresseIPAction_0(),
					$current);
			}
		)
		otherlv_1='hote_ip'
		{
			newLeafNode(otherlv_1, grammarAccess.getAdresseIPAccess().getHote_ipKeyword_1());
		}
	)
;

// Entry rule entryRuleLongueurUrl
entryRuleLongueurUrl returns [EObject current=null]:
	{ newCompositeNode(grammarAccess.getLongueurUrlRule()); }
	iv_ruleLongueurUrl=ruleLongueurUrl
	{ $current=$iv_ruleLongueurUrl.current; }
	EOF;

// Rule LongueurUrl
ruleLongueurUrl returns [EObject current=null]
@init {
	enterRule();
}
@after {
	leaveRule();
}:
	(
		otherlv_0='url_longueur'
		{
			newLeafNode(otherlv_0, grammarAccess.getLongueurUrlAccess().getUrl_longueurKeyword_0());
		}
		otherlv_1='>'
		{
			newLeafNode(otherlv_1, grammarAccess.getLongueurUrlAccess().getGreaterThanSignKeyword_1());
		}
		(
			(
				lv_max_2_0=RULE_INT
				{
					newLeafNode(lv_max_2_0, grammarAccess.getLongueurUrlAccess().getMaxINTTerminalRuleCall_2_0());
				}
				{
					if ($current==null) {
						$current = createModelElement(grammarAccess.getLongueurUrlRule());
					}
					setWithLastConsumed(
						$current,
						"max",
						lv_max_2_0,
						"org.eclipse.xtext.common.Terminals.INT");
				}
			)
		)
	)
;

// Entry rule entryRuleRaccourcisseur
entryRuleRaccourcisseur returns [EObject current=null]:
	{ newCompositeNode(grammarAccess.getRaccourcisseurRule()); }
	iv_ruleRaccourcisseur=ruleRaccourcisseur
	{ $current=$iv_ruleRaccourcisseur.current; }
	EOF;

// Rule Raccourcisseur
ruleRaccourcisseur returns [EObject current=null]
@init {
	enterRule();
}
@after {
	leaveRule();
}:
	(
		(
			{
				$current = forceCreateModelElement(
					grammarAccess.getRaccourcisseurAccess().getRaccourcisseurAction_0(),
					$current);
			}
		)
		otherlv_1='lien_raccourci'
		{
			newLeafNode(otherlv_1, grammarAccess.getRaccourcisseurAccess().getLien_raccourciKeyword_1());
		}
	)
;

// Entry rule entryRuleListeNoire
entryRuleListeNoire returns [EObject current=null]:
	{ newCompositeNode(grammarAccess.getListeNoireRule()); }
	iv_ruleListeNoire=ruleListeNoire
	{ $current=$iv_ruleListeNoire.current; }
	EOF;

// Rule ListeNoire
ruleListeNoire returns [EObject current=null]
@init {
	enterRule();
}
@after {
	leaveRule();
}:
	(
		otherlv_0='liste_noire'
		{
			newLeafNode(otherlv_0, grammarAccess.getListeNoireAccess().getListe_noireKeyword_0());
		}
		(
			(
				{
					newCompositeNode(grammarAccess.getListeNoireAccess().getSourceSourceListeEnumRuleCall_1_0());
				}
				lv_source_1_0=ruleSourceListe
				{
					if ($current==null) {
						$current = createModelElementForParent(grammarAccess.getListeNoireRule());
					}
					set(
						$current,
						"source",
						lv_source_1_0,
						"cm.enspd.phishguard.dsl.PhishGuardDsl.SourceListe");
					afterParserOrEnumRuleCall();
				}
			)
		)
	)
;

// Rule Operateur
ruleOperateur returns [Enumerator current=null]
@init {
	enterRule();
}
@after {
	leaveRule();
}:
	(
		(
			enumLiteral_0='toutes'
			{
				$current = grammarAccess.getOperateurAccess().getETEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
				newLeafNode(enumLiteral_0, grammarAccess.getOperateurAccess().getETEnumLiteralDeclaration_0());
			}
		)
		    |
		(
			enumLiteral_1='au_moins_une'
			{
				$current = grammarAccess.getOperateurAccess().getOUEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
				newLeafNode(enumLiteral_1, grammarAccess.getOperateurAccess().getOUEnumLiteralDeclaration_1());
			}
		)
	)
;

// Rule Severite
ruleSeverite returns [Enumerator current=null]
@init {
	enterRule();
}
@after {
	leaveRule();
}:
	(
		(
			enumLiteral_0='faible'
			{
				$current = grammarAccess.getSeveriteAccess().getFAIBLEEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
				newLeafNode(enumLiteral_0, grammarAccess.getSeveriteAccess().getFAIBLEEnumLiteralDeclaration_0());
			}
		)
		    |
		(
			enumLiteral_1='moyenne'
			{
				$current = grammarAccess.getSeveriteAccess().getMOYENNEEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
				newLeafNode(enumLiteral_1, grammarAccess.getSeveriteAccess().getMOYENNEEnumLiteralDeclaration_1());
			}
		)
		    |
		(
			enumLiteral_2='elevee'
			{
				$current = grammarAccess.getSeveriteAccess().getELEVEEEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
				newLeafNode(enumLiteral_2, grammarAccess.getSeveriteAccess().getELEVEEEnumLiteralDeclaration_2());
			}
		)
		    |
		(
			enumLiteral_3='critique'
			{
				$current = grammarAccess.getSeveriteAccess().getCRITIQUEEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
				newLeafNode(enumLiteral_3, grammarAccess.getSeveriteAccess().getCRITIQUEEnumLiteralDeclaration_3());
			}
		)
	)
;

// Rule Action
ruleAction returns [Enumerator current=null]
@init {
	enterRule();
}
@after {
	leaveRule();
}:
	(
		(
			enumLiteral_0='journaliser'
			{
				$current = grammarAccess.getActionAccess().getJOURNALISEREnumLiteralDeclaration_0().getEnumLiteral().getInstance();
				newLeafNode(enumLiteral_0, grammarAccess.getActionAccess().getJOURNALISEREnumLiteralDeclaration_0());
			}
		)
		    |
		(
			enumLiteral_1='alerter'
			{
				$current = grammarAccess.getActionAccess().getALERTEREnumLiteralDeclaration_1().getEnumLiteral().getInstance();
				newLeafNode(enumLiteral_1, grammarAccess.getActionAccess().getALERTEREnumLiteralDeclaration_1());
			}
		)
		    |
		(
			enumLiteral_2='bloquer'
			{
				$current = grammarAccess.getActionAccess().getBLOQUEREnumLiteralDeclaration_2().getEnumLiteral().getInstance();
				newLeafNode(enumLiteral_2, grammarAccess.getActionAccess().getBLOQUEREnumLiteralDeclaration_2());
			}
		)
	)
;

// Rule SourceListe
ruleSourceListe returns [Enumerator current=null]
@init {
	enterRule();
}
@after {
	leaveRule();
}:
	(
		(
			enumLiteral_0='phishtank'
			{
				$current = grammarAccess.getSourceListeAccess().getPHISHTANKEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
				newLeafNode(enumLiteral_0, grammarAccess.getSourceListeAccess().getPHISHTANKEnumLiteralDeclaration_0());
			}
		)
		    |
		(
			enumLiteral_1='openphish'
			{
				$current = grammarAccess.getSourceListeAccess().getOPENPHISHEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
				newLeafNode(enumLiteral_1, grammarAccess.getSourceListeAccess().getOPENPHISHEnumLiteralDeclaration_1());
			}
		)
		    |
		(
			enumLiteral_2='urlhaus'
			{
				$current = grammarAccess.getSourceListeAccess().getURLHAUSEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
				newLeafNode(enumLiteral_2, grammarAccess.getSourceListeAccess().getURLHAUSEnumLiteralDeclaration_2());
			}
		)
		    |
		(
			enumLiteral_3='interne'
			{
				$current = grammarAccess.getSourceListeAccess().getINTERNEEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
				newLeafNode(enumLiteral_3, grammarAccess.getSourceListeAccess().getINTERNEEnumLiteralDeclaration_3());
			}
		)
	)
;

RULE_ID : '^'? ('a'..'z'|'A'..'Z'|'_') ('a'..'z'|'A'..'Z'|'_'|'0'..'9')*;

RULE_INT : ('0'..'9')+;

RULE_STRING : ('"' ('\\' .|~(('\\'|'"')))* '"'|'\'' ('\\' .|~(('\\'|'\'')))* '\'');

RULE_ML_COMMENT : '/*' ( options {greedy=false;} : . )*'*/';

RULE_SL_COMMENT : '//' ~(('\n'|'\r'))* ('\r'? '\n')?;

RULE_WS : (' '|'\t'|'\r'|'\n')+;

RULE_ANY_OTHER : .;
