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



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalPhishGuardDslParser extends AbstractInternalAntlrParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_ID", "RULE_INT", "RULE_STRING", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'politique'", "'{'", "'seuils'", "'suspect'", "'dangereux'", "'}'", "'marque'", "'domaines'", "','", "'mots'", "'='", "'['", "']'", "'regle'", "'desactivee'", "'description'", "'si'", "'alors'", "'score'", "'niveau'", "'action'", "'imite'", "'distance'", "'domaine_recent'", "'jours'", "'extension_parmi'", "'url_contient'", "'sans_https'", "'hote_ip'", "'url_longueur'", "'>'", "'lien_raccourci'", "'liste_noire'", "'toutes'", "'au_moins_une'", "'faible'", "'moyenne'", "'elevee'", "'critique'", "'journaliser'", "'alerter'", "'bloquer'", "'phishtank'", "'openphish'", "'urlhaus'", "'interne'"
    };
    public static final int T__50=50;
    public static final int T__19=19;
    public static final int T__15=15;
    public static final int T__16=16;
    public static final int T__17=17;
    public static final int T__18=18;
    public static final int T__11=11;
    public static final int T__55=55;
    public static final int T__12=12;
    public static final int T__56=56;
    public static final int T__13=13;
    public static final int T__14=14;
    public static final int T__51=51;
    public static final int T__52=52;
    public static final int T__53=53;
    public static final int T__54=54;
    public static final int RULE_ID=4;
    public static final int T__26=26;
    public static final int T__27=27;
    public static final int T__28=28;
    public static final int RULE_INT=5;
    public static final int T__29=29;
    public static final int T__22=22;
    public static final int RULE_ML_COMMENT=7;
    public static final int T__23=23;
    public static final int T__24=24;
    public static final int T__25=25;
    public static final int T__20=20;
    public static final int T__21=21;
    public static final int RULE_STRING=6;
    public static final int RULE_SL_COMMENT=8;
    public static final int T__37=37;
    public static final int T__38=38;
    public static final int T__39=39;
    public static final int T__33=33;
    public static final int T__34=34;
    public static final int T__35=35;
    public static final int T__36=36;
    public static final int EOF=-1;
    public static final int T__30=30;
    public static final int T__31=31;
    public static final int T__32=32;
    public static final int RULE_WS=9;
    public static final int RULE_ANY_OTHER=10;
    public static final int T__48=48;
    public static final int T__49=49;
    public static final int T__44=44;
    public static final int T__45=45;
    public static final int T__46=46;
    public static final int T__47=47;
    public static final int T__40=40;
    public static final int T__41=41;
    public static final int T__42=42;
    public static final int T__43=43;

    // delegates
    // delegators


        public InternalPhishGuardDslParser(TokenStream input) {
            this(input, new RecognizerSharedState());
        }
        public InternalPhishGuardDslParser(TokenStream input, RecognizerSharedState state) {
            super(input, state);
             
        }
        

    public String[] getTokenNames() { return InternalPhishGuardDslParser.tokenNames; }
    public String getGrammarFileName() { return "InternalPhishGuardDsl.g"; }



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




    // $ANTLR start "entryRulePolitiqueDetection"
    // InternalPhishGuardDsl.g:65:1: entryRulePolitiqueDetection returns [EObject current=null] : iv_rulePolitiqueDetection= rulePolitiqueDetection EOF ;
    public final EObject entryRulePolitiqueDetection() throws RecognitionException {
        EObject current = null;

        EObject iv_rulePolitiqueDetection = null;


        try {
            // InternalPhishGuardDsl.g:65:59: (iv_rulePolitiqueDetection= rulePolitiqueDetection EOF )
            // InternalPhishGuardDsl.g:66:2: iv_rulePolitiqueDetection= rulePolitiqueDetection EOF
            {
             newCompositeNode(grammarAccess.getPolitiqueDetectionRule()); 
            pushFollow(FOLLOW_1);
            iv_rulePolitiqueDetection=rulePolitiqueDetection();

            state._fsp--;

             current =iv_rulePolitiqueDetection; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRulePolitiqueDetection"


    // $ANTLR start "rulePolitiqueDetection"
    // InternalPhishGuardDsl.g:72:1: rulePolitiqueDetection returns [EObject current=null] : (otherlv_0= 'politique' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'seuils' otherlv_4= 'suspect' ( (lv_seuilSuspect_5_0= RULE_INT ) ) otherlv_6= 'dangereux' ( (lv_seuilDangereux_7_0= RULE_INT ) ) ( ( (lv_marques_8_0= ruleMarque ) ) | ( (lv_listes_9_0= ruleListeMots ) ) )* ( (lv_regles_10_0= ruleRegle ) )+ otherlv_11= '}' ) ;
    public final EObject rulePolitiqueDetection() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token lv_seuilSuspect_5_0=null;
        Token otherlv_6=null;
        Token lv_seuilDangereux_7_0=null;
        Token otherlv_11=null;
        EObject lv_marques_8_0 = null;

        EObject lv_listes_9_0 = null;

        EObject lv_regles_10_0 = null;



        	enterRule();

        try {
            // InternalPhishGuardDsl.g:78:2: ( (otherlv_0= 'politique' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'seuils' otherlv_4= 'suspect' ( (lv_seuilSuspect_5_0= RULE_INT ) ) otherlv_6= 'dangereux' ( (lv_seuilDangereux_7_0= RULE_INT ) ) ( ( (lv_marques_8_0= ruleMarque ) ) | ( (lv_listes_9_0= ruleListeMots ) ) )* ( (lv_regles_10_0= ruleRegle ) )+ otherlv_11= '}' ) )
            // InternalPhishGuardDsl.g:79:2: (otherlv_0= 'politique' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'seuils' otherlv_4= 'suspect' ( (lv_seuilSuspect_5_0= RULE_INT ) ) otherlv_6= 'dangereux' ( (lv_seuilDangereux_7_0= RULE_INT ) ) ( ( (lv_marques_8_0= ruleMarque ) ) | ( (lv_listes_9_0= ruleListeMots ) ) )* ( (lv_regles_10_0= ruleRegle ) )+ otherlv_11= '}' )
            {
            // InternalPhishGuardDsl.g:79:2: (otherlv_0= 'politique' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'seuils' otherlv_4= 'suspect' ( (lv_seuilSuspect_5_0= RULE_INT ) ) otherlv_6= 'dangereux' ( (lv_seuilDangereux_7_0= RULE_INT ) ) ( ( (lv_marques_8_0= ruleMarque ) ) | ( (lv_listes_9_0= ruleListeMots ) ) )* ( (lv_regles_10_0= ruleRegle ) )+ otherlv_11= '}' )
            // InternalPhishGuardDsl.g:80:3: otherlv_0= 'politique' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'seuils' otherlv_4= 'suspect' ( (lv_seuilSuspect_5_0= RULE_INT ) ) otherlv_6= 'dangereux' ( (lv_seuilDangereux_7_0= RULE_INT ) ) ( ( (lv_marques_8_0= ruleMarque ) ) | ( (lv_listes_9_0= ruleListeMots ) ) )* ( (lv_regles_10_0= ruleRegle ) )+ otherlv_11= '}'
            {
            otherlv_0=(Token)match(input,11,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getPolitiqueDetectionAccess().getPolitiqueKeyword_0());
            		
            // InternalPhishGuardDsl.g:84:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalPhishGuardDsl.g:85:4: (lv_name_1_0= RULE_ID )
            {
            // InternalPhishGuardDsl.g:85:4: (lv_name_1_0= RULE_ID )
            // InternalPhishGuardDsl.g:86:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_4); 

            					newLeafNode(lv_name_1_0, grammarAccess.getPolitiqueDetectionAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getPolitiqueDetectionRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,12,FOLLOW_5); 

            			newLeafNode(otherlv_2, grammarAccess.getPolitiqueDetectionAccess().getLeftCurlyBracketKeyword_2());
            		
            otherlv_3=(Token)match(input,13,FOLLOW_6); 

            			newLeafNode(otherlv_3, grammarAccess.getPolitiqueDetectionAccess().getSeuilsKeyword_3());
            		
            otherlv_4=(Token)match(input,14,FOLLOW_7); 

            			newLeafNode(otherlv_4, grammarAccess.getPolitiqueDetectionAccess().getSuspectKeyword_4());
            		
            // InternalPhishGuardDsl.g:114:3: ( (lv_seuilSuspect_5_0= RULE_INT ) )
            // InternalPhishGuardDsl.g:115:4: (lv_seuilSuspect_5_0= RULE_INT )
            {
            // InternalPhishGuardDsl.g:115:4: (lv_seuilSuspect_5_0= RULE_INT )
            // InternalPhishGuardDsl.g:116:5: lv_seuilSuspect_5_0= RULE_INT
            {
            lv_seuilSuspect_5_0=(Token)match(input,RULE_INT,FOLLOW_8); 

            					newLeafNode(lv_seuilSuspect_5_0, grammarAccess.getPolitiqueDetectionAccess().getSeuilSuspectINTTerminalRuleCall_5_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getPolitiqueDetectionRule());
            					}
            					setWithLastConsumed(
            						current,
            						"seuilSuspect",
            						lv_seuilSuspect_5_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_6=(Token)match(input,15,FOLLOW_7); 

            			newLeafNode(otherlv_6, grammarAccess.getPolitiqueDetectionAccess().getDangereuxKeyword_6());
            		
            // InternalPhishGuardDsl.g:136:3: ( (lv_seuilDangereux_7_0= RULE_INT ) )
            // InternalPhishGuardDsl.g:137:4: (lv_seuilDangereux_7_0= RULE_INT )
            {
            // InternalPhishGuardDsl.g:137:4: (lv_seuilDangereux_7_0= RULE_INT )
            // InternalPhishGuardDsl.g:138:5: lv_seuilDangereux_7_0= RULE_INT
            {
            lv_seuilDangereux_7_0=(Token)match(input,RULE_INT,FOLLOW_9); 

            					newLeafNode(lv_seuilDangereux_7_0, grammarAccess.getPolitiqueDetectionAccess().getSeuilDangereuxINTTerminalRuleCall_7_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getPolitiqueDetectionRule());
            					}
            					setWithLastConsumed(
            						current,
            						"seuilDangereux",
            						lv_seuilDangereux_7_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            // InternalPhishGuardDsl.g:154:3: ( ( (lv_marques_8_0= ruleMarque ) ) | ( (lv_listes_9_0= ruleListeMots ) ) )*
            loop1:
            do {
                int alt1=3;
                int LA1_0 = input.LA(1);

                if ( (LA1_0==17) ) {
                    alt1=1;
                }
                else if ( (LA1_0==20) ) {
                    alt1=2;
                }


                switch (alt1) {
            	case 1 :
            	    // InternalPhishGuardDsl.g:155:4: ( (lv_marques_8_0= ruleMarque ) )
            	    {
            	    // InternalPhishGuardDsl.g:155:4: ( (lv_marques_8_0= ruleMarque ) )
            	    // InternalPhishGuardDsl.g:156:5: (lv_marques_8_0= ruleMarque )
            	    {
            	    // InternalPhishGuardDsl.g:156:5: (lv_marques_8_0= ruleMarque )
            	    // InternalPhishGuardDsl.g:157:6: lv_marques_8_0= ruleMarque
            	    {

            	    						newCompositeNode(grammarAccess.getPolitiqueDetectionAccess().getMarquesMarqueParserRuleCall_8_0_0());
            	    					
            	    pushFollow(FOLLOW_9);
            	    lv_marques_8_0=ruleMarque();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getPolitiqueDetectionRule());
            	    						}
            	    						add(
            	    							current,
            	    							"marques",
            	    							lv_marques_8_0,
            	    							"cm.enspd.phishguard.dsl.PhishGuardDsl.Marque");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;
            	case 2 :
            	    // InternalPhishGuardDsl.g:175:4: ( (lv_listes_9_0= ruleListeMots ) )
            	    {
            	    // InternalPhishGuardDsl.g:175:4: ( (lv_listes_9_0= ruleListeMots ) )
            	    // InternalPhishGuardDsl.g:176:5: (lv_listes_9_0= ruleListeMots )
            	    {
            	    // InternalPhishGuardDsl.g:176:5: (lv_listes_9_0= ruleListeMots )
            	    // InternalPhishGuardDsl.g:177:6: lv_listes_9_0= ruleListeMots
            	    {

            	    						newCompositeNode(grammarAccess.getPolitiqueDetectionAccess().getListesListeMotsParserRuleCall_8_1_0());
            	    					
            	    pushFollow(FOLLOW_9);
            	    lv_listes_9_0=ruleListeMots();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getPolitiqueDetectionRule());
            	    						}
            	    						add(
            	    							current,
            	    							"listes",
            	    							lv_listes_9_0,
            	    							"cm.enspd.phishguard.dsl.PhishGuardDsl.ListeMots");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop1;
                }
            } while (true);

            // InternalPhishGuardDsl.g:195:3: ( (lv_regles_10_0= ruleRegle ) )+
            int cnt2=0;
            loop2:
            do {
                int alt2=2;
                int LA2_0 = input.LA(1);

                if ( (LA2_0==24) ) {
                    alt2=1;
                }


                switch (alt2) {
            	case 1 :
            	    // InternalPhishGuardDsl.g:196:4: (lv_regles_10_0= ruleRegle )
            	    {
            	    // InternalPhishGuardDsl.g:196:4: (lv_regles_10_0= ruleRegle )
            	    // InternalPhishGuardDsl.g:197:5: lv_regles_10_0= ruleRegle
            	    {

            	    					newCompositeNode(grammarAccess.getPolitiqueDetectionAccess().getReglesRegleParserRuleCall_9_0());
            	    				
            	    pushFollow(FOLLOW_10);
            	    lv_regles_10_0=ruleRegle();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getPolitiqueDetectionRule());
            	    					}
            	    					add(
            	    						current,
            	    						"regles",
            	    						lv_regles_10_0,
            	    						"cm.enspd.phishguard.dsl.PhishGuardDsl.Regle");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    if ( cnt2 >= 1 ) break loop2;
                        EarlyExitException eee =
                            new EarlyExitException(2, input);
                        throw eee;
                }
                cnt2++;
            } while (true);

            otherlv_11=(Token)match(input,16,FOLLOW_2); 

            			newLeafNode(otherlv_11, grammarAccess.getPolitiqueDetectionAccess().getRightCurlyBracketKeyword_10());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "rulePolitiqueDetection"


    // $ANTLR start "entryRuleMarque"
    // InternalPhishGuardDsl.g:222:1: entryRuleMarque returns [EObject current=null] : iv_ruleMarque= ruleMarque EOF ;
    public final EObject entryRuleMarque() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleMarque = null;


        try {
            // InternalPhishGuardDsl.g:222:47: (iv_ruleMarque= ruleMarque EOF )
            // InternalPhishGuardDsl.g:223:2: iv_ruleMarque= ruleMarque EOF
            {
             newCompositeNode(grammarAccess.getMarqueRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleMarque=ruleMarque();

            state._fsp--;

             current =iv_ruleMarque; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleMarque"


    // $ANTLR start "ruleMarque"
    // InternalPhishGuardDsl.g:229:1: ruleMarque returns [EObject current=null] : (otherlv_0= 'marque' ( (lv_name_1_0= RULE_ID ) ) ( (lv_libelle_2_0= RULE_STRING ) )? otherlv_3= 'domaines' ( (lv_domainesOfficiels_4_0= RULE_STRING ) ) (otherlv_5= ',' ( (lv_domainesOfficiels_6_0= RULE_STRING ) ) )* ) ;
    public final EObject ruleMarque() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token lv_libelle_2_0=null;
        Token otherlv_3=null;
        Token lv_domainesOfficiels_4_0=null;
        Token otherlv_5=null;
        Token lv_domainesOfficiels_6_0=null;


        	enterRule();

        try {
            // InternalPhishGuardDsl.g:235:2: ( (otherlv_0= 'marque' ( (lv_name_1_0= RULE_ID ) ) ( (lv_libelle_2_0= RULE_STRING ) )? otherlv_3= 'domaines' ( (lv_domainesOfficiels_4_0= RULE_STRING ) ) (otherlv_5= ',' ( (lv_domainesOfficiels_6_0= RULE_STRING ) ) )* ) )
            // InternalPhishGuardDsl.g:236:2: (otherlv_0= 'marque' ( (lv_name_1_0= RULE_ID ) ) ( (lv_libelle_2_0= RULE_STRING ) )? otherlv_3= 'domaines' ( (lv_domainesOfficiels_4_0= RULE_STRING ) ) (otherlv_5= ',' ( (lv_domainesOfficiels_6_0= RULE_STRING ) ) )* )
            {
            // InternalPhishGuardDsl.g:236:2: (otherlv_0= 'marque' ( (lv_name_1_0= RULE_ID ) ) ( (lv_libelle_2_0= RULE_STRING ) )? otherlv_3= 'domaines' ( (lv_domainesOfficiels_4_0= RULE_STRING ) ) (otherlv_5= ',' ( (lv_domainesOfficiels_6_0= RULE_STRING ) ) )* )
            // InternalPhishGuardDsl.g:237:3: otherlv_0= 'marque' ( (lv_name_1_0= RULE_ID ) ) ( (lv_libelle_2_0= RULE_STRING ) )? otherlv_3= 'domaines' ( (lv_domainesOfficiels_4_0= RULE_STRING ) ) (otherlv_5= ',' ( (lv_domainesOfficiels_6_0= RULE_STRING ) ) )*
            {
            otherlv_0=(Token)match(input,17,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getMarqueAccess().getMarqueKeyword_0());
            		
            // InternalPhishGuardDsl.g:241:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalPhishGuardDsl.g:242:4: (lv_name_1_0= RULE_ID )
            {
            // InternalPhishGuardDsl.g:242:4: (lv_name_1_0= RULE_ID )
            // InternalPhishGuardDsl.g:243:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_11); 

            					newLeafNode(lv_name_1_0, grammarAccess.getMarqueAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getMarqueRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            // InternalPhishGuardDsl.g:259:3: ( (lv_libelle_2_0= RULE_STRING ) )?
            int alt3=2;
            int LA3_0 = input.LA(1);

            if ( (LA3_0==RULE_STRING) ) {
                alt3=1;
            }
            switch (alt3) {
                case 1 :
                    // InternalPhishGuardDsl.g:260:4: (lv_libelle_2_0= RULE_STRING )
                    {
                    // InternalPhishGuardDsl.g:260:4: (lv_libelle_2_0= RULE_STRING )
                    // InternalPhishGuardDsl.g:261:5: lv_libelle_2_0= RULE_STRING
                    {
                    lv_libelle_2_0=(Token)match(input,RULE_STRING,FOLLOW_12); 

                    					newLeafNode(lv_libelle_2_0, grammarAccess.getMarqueAccess().getLibelleSTRINGTerminalRuleCall_2_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getMarqueRule());
                    					}
                    					setWithLastConsumed(
                    						current,
                    						"libelle",
                    						lv_libelle_2_0,
                    						"org.eclipse.xtext.common.Terminals.STRING");
                    				

                    }


                    }
                    break;

            }

            otherlv_3=(Token)match(input,18,FOLLOW_13); 

            			newLeafNode(otherlv_3, grammarAccess.getMarqueAccess().getDomainesKeyword_3());
            		
            // InternalPhishGuardDsl.g:281:3: ( (lv_domainesOfficiels_4_0= RULE_STRING ) )
            // InternalPhishGuardDsl.g:282:4: (lv_domainesOfficiels_4_0= RULE_STRING )
            {
            // InternalPhishGuardDsl.g:282:4: (lv_domainesOfficiels_4_0= RULE_STRING )
            // InternalPhishGuardDsl.g:283:5: lv_domainesOfficiels_4_0= RULE_STRING
            {
            lv_domainesOfficiels_4_0=(Token)match(input,RULE_STRING,FOLLOW_14); 

            					newLeafNode(lv_domainesOfficiels_4_0, grammarAccess.getMarqueAccess().getDomainesOfficielsSTRINGTerminalRuleCall_4_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getMarqueRule());
            					}
            					addWithLastConsumed(
            						current,
            						"domainesOfficiels",
            						lv_domainesOfficiels_4_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            // InternalPhishGuardDsl.g:299:3: (otherlv_5= ',' ( (lv_domainesOfficiels_6_0= RULE_STRING ) ) )*
            loop4:
            do {
                int alt4=2;
                int LA4_0 = input.LA(1);

                if ( (LA4_0==19) ) {
                    alt4=1;
                }


                switch (alt4) {
            	case 1 :
            	    // InternalPhishGuardDsl.g:300:4: otherlv_5= ',' ( (lv_domainesOfficiels_6_0= RULE_STRING ) )
            	    {
            	    otherlv_5=(Token)match(input,19,FOLLOW_13); 

            	    				newLeafNode(otherlv_5, grammarAccess.getMarqueAccess().getCommaKeyword_5_0());
            	    			
            	    // InternalPhishGuardDsl.g:304:4: ( (lv_domainesOfficiels_6_0= RULE_STRING ) )
            	    // InternalPhishGuardDsl.g:305:5: (lv_domainesOfficiels_6_0= RULE_STRING )
            	    {
            	    // InternalPhishGuardDsl.g:305:5: (lv_domainesOfficiels_6_0= RULE_STRING )
            	    // InternalPhishGuardDsl.g:306:6: lv_domainesOfficiels_6_0= RULE_STRING
            	    {
            	    lv_domainesOfficiels_6_0=(Token)match(input,RULE_STRING,FOLLOW_14); 

            	    						newLeafNode(lv_domainesOfficiels_6_0, grammarAccess.getMarqueAccess().getDomainesOfficielsSTRINGTerminalRuleCall_5_1_0());
            	    					

            	    						if (current==null) {
            	    							current = createModelElement(grammarAccess.getMarqueRule());
            	    						}
            	    						addWithLastConsumed(
            	    							current,
            	    							"domainesOfficiels",
            	    							lv_domainesOfficiels_6_0,
            	    							"org.eclipse.xtext.common.Terminals.STRING");
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop4;
                }
            } while (true);


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleMarque"


    // $ANTLR start "entryRuleListeMots"
    // InternalPhishGuardDsl.g:327:1: entryRuleListeMots returns [EObject current=null] : iv_ruleListeMots= ruleListeMots EOF ;
    public final EObject entryRuleListeMots() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleListeMots = null;


        try {
            // InternalPhishGuardDsl.g:327:50: (iv_ruleListeMots= ruleListeMots EOF )
            // InternalPhishGuardDsl.g:328:2: iv_ruleListeMots= ruleListeMots EOF
            {
             newCompositeNode(grammarAccess.getListeMotsRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleListeMots=ruleListeMots();

            state._fsp--;

             current =iv_ruleListeMots; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleListeMots"


    // $ANTLR start "ruleListeMots"
    // InternalPhishGuardDsl.g:334:1: ruleListeMots returns [EObject current=null] : (otherlv_0= 'mots' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '=' otherlv_3= '[' ( (lv_mots_4_0= RULE_STRING ) ) (otherlv_5= ',' ( (lv_mots_6_0= RULE_STRING ) ) )* otherlv_7= ']' ) ;
    public final EObject ruleListeMots() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token lv_mots_4_0=null;
        Token otherlv_5=null;
        Token lv_mots_6_0=null;
        Token otherlv_7=null;


        	enterRule();

        try {
            // InternalPhishGuardDsl.g:340:2: ( (otherlv_0= 'mots' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '=' otherlv_3= '[' ( (lv_mots_4_0= RULE_STRING ) ) (otherlv_5= ',' ( (lv_mots_6_0= RULE_STRING ) ) )* otherlv_7= ']' ) )
            // InternalPhishGuardDsl.g:341:2: (otherlv_0= 'mots' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '=' otherlv_3= '[' ( (lv_mots_4_0= RULE_STRING ) ) (otherlv_5= ',' ( (lv_mots_6_0= RULE_STRING ) ) )* otherlv_7= ']' )
            {
            // InternalPhishGuardDsl.g:341:2: (otherlv_0= 'mots' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '=' otherlv_3= '[' ( (lv_mots_4_0= RULE_STRING ) ) (otherlv_5= ',' ( (lv_mots_6_0= RULE_STRING ) ) )* otherlv_7= ']' )
            // InternalPhishGuardDsl.g:342:3: otherlv_0= 'mots' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '=' otherlv_3= '[' ( (lv_mots_4_0= RULE_STRING ) ) (otherlv_5= ',' ( (lv_mots_6_0= RULE_STRING ) ) )* otherlv_7= ']'
            {
            otherlv_0=(Token)match(input,20,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getListeMotsAccess().getMotsKeyword_0());
            		
            // InternalPhishGuardDsl.g:346:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalPhishGuardDsl.g:347:4: (lv_name_1_0= RULE_ID )
            {
            // InternalPhishGuardDsl.g:347:4: (lv_name_1_0= RULE_ID )
            // InternalPhishGuardDsl.g:348:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_15); 

            					newLeafNode(lv_name_1_0, grammarAccess.getListeMotsAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getListeMotsRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,21,FOLLOW_16); 

            			newLeafNode(otherlv_2, grammarAccess.getListeMotsAccess().getEqualsSignKeyword_2());
            		
            otherlv_3=(Token)match(input,22,FOLLOW_13); 

            			newLeafNode(otherlv_3, grammarAccess.getListeMotsAccess().getLeftSquareBracketKeyword_3());
            		
            // InternalPhishGuardDsl.g:372:3: ( (lv_mots_4_0= RULE_STRING ) )
            // InternalPhishGuardDsl.g:373:4: (lv_mots_4_0= RULE_STRING )
            {
            // InternalPhishGuardDsl.g:373:4: (lv_mots_4_0= RULE_STRING )
            // InternalPhishGuardDsl.g:374:5: lv_mots_4_0= RULE_STRING
            {
            lv_mots_4_0=(Token)match(input,RULE_STRING,FOLLOW_17); 

            					newLeafNode(lv_mots_4_0, grammarAccess.getListeMotsAccess().getMotsSTRINGTerminalRuleCall_4_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getListeMotsRule());
            					}
            					addWithLastConsumed(
            						current,
            						"mots",
            						lv_mots_4_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            // InternalPhishGuardDsl.g:390:3: (otherlv_5= ',' ( (lv_mots_6_0= RULE_STRING ) ) )*
            loop5:
            do {
                int alt5=2;
                int LA5_0 = input.LA(1);

                if ( (LA5_0==19) ) {
                    alt5=1;
                }


                switch (alt5) {
            	case 1 :
            	    // InternalPhishGuardDsl.g:391:4: otherlv_5= ',' ( (lv_mots_6_0= RULE_STRING ) )
            	    {
            	    otherlv_5=(Token)match(input,19,FOLLOW_13); 

            	    				newLeafNode(otherlv_5, grammarAccess.getListeMotsAccess().getCommaKeyword_5_0());
            	    			
            	    // InternalPhishGuardDsl.g:395:4: ( (lv_mots_6_0= RULE_STRING ) )
            	    // InternalPhishGuardDsl.g:396:5: (lv_mots_6_0= RULE_STRING )
            	    {
            	    // InternalPhishGuardDsl.g:396:5: (lv_mots_6_0= RULE_STRING )
            	    // InternalPhishGuardDsl.g:397:6: lv_mots_6_0= RULE_STRING
            	    {
            	    lv_mots_6_0=(Token)match(input,RULE_STRING,FOLLOW_17); 

            	    						newLeafNode(lv_mots_6_0, grammarAccess.getListeMotsAccess().getMotsSTRINGTerminalRuleCall_5_1_0());
            	    					

            	    						if (current==null) {
            	    							current = createModelElement(grammarAccess.getListeMotsRule());
            	    						}
            	    						addWithLastConsumed(
            	    							current,
            	    							"mots",
            	    							lv_mots_6_0,
            	    							"org.eclipse.xtext.common.Terminals.STRING");
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop5;
                }
            } while (true);

            otherlv_7=(Token)match(input,23,FOLLOW_2); 

            			newLeafNode(otherlv_7, grammarAccess.getListeMotsAccess().getRightSquareBracketKeyword_6());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleListeMots"


    // $ANTLR start "entryRuleRegle"
    // InternalPhishGuardDsl.g:422:1: entryRuleRegle returns [EObject current=null] : iv_ruleRegle= ruleRegle EOF ;
    public final EObject entryRuleRegle() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleRegle = null;


        try {
            // InternalPhishGuardDsl.g:422:46: (iv_ruleRegle= ruleRegle EOF )
            // InternalPhishGuardDsl.g:423:2: iv_ruleRegle= ruleRegle EOF
            {
             newCompositeNode(grammarAccess.getRegleRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleRegle=ruleRegle();

            state._fsp--;

             current =iv_ruleRegle; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleRegle"


    // $ANTLR start "ruleRegle"
    // InternalPhishGuardDsl.g:429:1: ruleRegle returns [EObject current=null] : (otherlv_0= 'regle' ( (lv_name_1_0= RULE_ID ) ) ( (lv_desactivee_2_0= 'desactivee' ) )? otherlv_3= '{' (otherlv_4= 'description' ( (lv_description_5_0= RULE_STRING ) ) )? otherlv_6= 'si' ( (lv_operateur_7_0= ruleOperateur ) ) otherlv_8= '{' ( (lv_conditions_9_0= ruleCondition ) )+ otherlv_10= '}' otherlv_11= 'alors' otherlv_12= 'score' ( (lv_score_13_0= RULE_INT ) ) otherlv_14= 'niveau' ( (lv_severite_15_0= ruleSeverite ) ) otherlv_16= 'action' ( (lv_action_17_0= ruleAction ) ) otherlv_18= '}' ) ;
    public final EObject ruleRegle() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token lv_desactivee_2_0=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token lv_description_5_0=null;
        Token otherlv_6=null;
        Token otherlv_8=null;
        Token otherlv_10=null;
        Token otherlv_11=null;
        Token otherlv_12=null;
        Token lv_score_13_0=null;
        Token otherlv_14=null;
        Token otherlv_16=null;
        Token otherlv_18=null;
        Enumerator lv_operateur_7_0 = null;

        EObject lv_conditions_9_0 = null;

        Enumerator lv_severite_15_0 = null;

        Enumerator lv_action_17_0 = null;



        	enterRule();

        try {
            // InternalPhishGuardDsl.g:435:2: ( (otherlv_0= 'regle' ( (lv_name_1_0= RULE_ID ) ) ( (lv_desactivee_2_0= 'desactivee' ) )? otherlv_3= '{' (otherlv_4= 'description' ( (lv_description_5_0= RULE_STRING ) ) )? otherlv_6= 'si' ( (lv_operateur_7_0= ruleOperateur ) ) otherlv_8= '{' ( (lv_conditions_9_0= ruleCondition ) )+ otherlv_10= '}' otherlv_11= 'alors' otherlv_12= 'score' ( (lv_score_13_0= RULE_INT ) ) otherlv_14= 'niveau' ( (lv_severite_15_0= ruleSeverite ) ) otherlv_16= 'action' ( (lv_action_17_0= ruleAction ) ) otherlv_18= '}' ) )
            // InternalPhishGuardDsl.g:436:2: (otherlv_0= 'regle' ( (lv_name_1_0= RULE_ID ) ) ( (lv_desactivee_2_0= 'desactivee' ) )? otherlv_3= '{' (otherlv_4= 'description' ( (lv_description_5_0= RULE_STRING ) ) )? otherlv_6= 'si' ( (lv_operateur_7_0= ruleOperateur ) ) otherlv_8= '{' ( (lv_conditions_9_0= ruleCondition ) )+ otherlv_10= '}' otherlv_11= 'alors' otherlv_12= 'score' ( (lv_score_13_0= RULE_INT ) ) otherlv_14= 'niveau' ( (lv_severite_15_0= ruleSeverite ) ) otherlv_16= 'action' ( (lv_action_17_0= ruleAction ) ) otherlv_18= '}' )
            {
            // InternalPhishGuardDsl.g:436:2: (otherlv_0= 'regle' ( (lv_name_1_0= RULE_ID ) ) ( (lv_desactivee_2_0= 'desactivee' ) )? otherlv_3= '{' (otherlv_4= 'description' ( (lv_description_5_0= RULE_STRING ) ) )? otherlv_6= 'si' ( (lv_operateur_7_0= ruleOperateur ) ) otherlv_8= '{' ( (lv_conditions_9_0= ruleCondition ) )+ otherlv_10= '}' otherlv_11= 'alors' otherlv_12= 'score' ( (lv_score_13_0= RULE_INT ) ) otherlv_14= 'niveau' ( (lv_severite_15_0= ruleSeverite ) ) otherlv_16= 'action' ( (lv_action_17_0= ruleAction ) ) otherlv_18= '}' )
            // InternalPhishGuardDsl.g:437:3: otherlv_0= 'regle' ( (lv_name_1_0= RULE_ID ) ) ( (lv_desactivee_2_0= 'desactivee' ) )? otherlv_3= '{' (otherlv_4= 'description' ( (lv_description_5_0= RULE_STRING ) ) )? otherlv_6= 'si' ( (lv_operateur_7_0= ruleOperateur ) ) otherlv_8= '{' ( (lv_conditions_9_0= ruleCondition ) )+ otherlv_10= '}' otherlv_11= 'alors' otherlv_12= 'score' ( (lv_score_13_0= RULE_INT ) ) otherlv_14= 'niveau' ( (lv_severite_15_0= ruleSeverite ) ) otherlv_16= 'action' ( (lv_action_17_0= ruleAction ) ) otherlv_18= '}'
            {
            otherlv_0=(Token)match(input,24,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getRegleAccess().getRegleKeyword_0());
            		
            // InternalPhishGuardDsl.g:441:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalPhishGuardDsl.g:442:4: (lv_name_1_0= RULE_ID )
            {
            // InternalPhishGuardDsl.g:442:4: (lv_name_1_0= RULE_ID )
            // InternalPhishGuardDsl.g:443:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_18); 

            					newLeafNode(lv_name_1_0, grammarAccess.getRegleAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getRegleRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            // InternalPhishGuardDsl.g:459:3: ( (lv_desactivee_2_0= 'desactivee' ) )?
            int alt6=2;
            int LA6_0 = input.LA(1);

            if ( (LA6_0==25) ) {
                alt6=1;
            }
            switch (alt6) {
                case 1 :
                    // InternalPhishGuardDsl.g:460:4: (lv_desactivee_2_0= 'desactivee' )
                    {
                    // InternalPhishGuardDsl.g:460:4: (lv_desactivee_2_0= 'desactivee' )
                    // InternalPhishGuardDsl.g:461:5: lv_desactivee_2_0= 'desactivee'
                    {
                    lv_desactivee_2_0=(Token)match(input,25,FOLLOW_4); 

                    					newLeafNode(lv_desactivee_2_0, grammarAccess.getRegleAccess().getDesactiveeDesactiveeKeyword_2_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getRegleRule());
                    					}
                    					setWithLastConsumed(current, "desactivee", lv_desactivee_2_0 != null, "desactivee");
                    				

                    }


                    }
                    break;

            }

            otherlv_3=(Token)match(input,12,FOLLOW_19); 

            			newLeafNode(otherlv_3, grammarAccess.getRegleAccess().getLeftCurlyBracketKeyword_3());
            		
            // InternalPhishGuardDsl.g:477:3: (otherlv_4= 'description' ( (lv_description_5_0= RULE_STRING ) ) )?
            int alt7=2;
            int LA7_0 = input.LA(1);

            if ( (LA7_0==26) ) {
                alt7=1;
            }
            switch (alt7) {
                case 1 :
                    // InternalPhishGuardDsl.g:478:4: otherlv_4= 'description' ( (lv_description_5_0= RULE_STRING ) )
                    {
                    otherlv_4=(Token)match(input,26,FOLLOW_13); 

                    				newLeafNode(otherlv_4, grammarAccess.getRegleAccess().getDescriptionKeyword_4_0());
                    			
                    // InternalPhishGuardDsl.g:482:4: ( (lv_description_5_0= RULE_STRING ) )
                    // InternalPhishGuardDsl.g:483:5: (lv_description_5_0= RULE_STRING )
                    {
                    // InternalPhishGuardDsl.g:483:5: (lv_description_5_0= RULE_STRING )
                    // InternalPhishGuardDsl.g:484:6: lv_description_5_0= RULE_STRING
                    {
                    lv_description_5_0=(Token)match(input,RULE_STRING,FOLLOW_20); 

                    						newLeafNode(lv_description_5_0, grammarAccess.getRegleAccess().getDescriptionSTRINGTerminalRuleCall_4_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getRegleRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"description",
                    							lv_description_5_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }
                    break;

            }

            otherlv_6=(Token)match(input,27,FOLLOW_21); 

            			newLeafNode(otherlv_6, grammarAccess.getRegleAccess().getSiKeyword_5());
            		
            // InternalPhishGuardDsl.g:505:3: ( (lv_operateur_7_0= ruleOperateur ) )
            // InternalPhishGuardDsl.g:506:4: (lv_operateur_7_0= ruleOperateur )
            {
            // InternalPhishGuardDsl.g:506:4: (lv_operateur_7_0= ruleOperateur )
            // InternalPhishGuardDsl.g:507:5: lv_operateur_7_0= ruleOperateur
            {

            					newCompositeNode(grammarAccess.getRegleAccess().getOperateurOperateurEnumRuleCall_6_0());
            				
            pushFollow(FOLLOW_4);
            lv_operateur_7_0=ruleOperateur();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getRegleRule());
            					}
            					set(
            						current,
            						"operateur",
            						lv_operateur_7_0,
            						"cm.enspd.phishguard.dsl.PhishGuardDsl.Operateur");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_8=(Token)match(input,12,FOLLOW_22); 

            			newLeafNode(otherlv_8, grammarAccess.getRegleAccess().getLeftCurlyBracketKeyword_7());
            		
            // InternalPhishGuardDsl.g:528:3: ( (lv_conditions_9_0= ruleCondition ) )+
            int cnt8=0;
            loop8:
            do {
                int alt8=2;
                int LA8_0 = input.LA(1);

                if ( (LA8_0==32||LA8_0==34||(LA8_0>=36 && LA8_0<=40)||(LA8_0>=42 && LA8_0<=43)) ) {
                    alt8=1;
                }


                switch (alt8) {
            	case 1 :
            	    // InternalPhishGuardDsl.g:529:4: (lv_conditions_9_0= ruleCondition )
            	    {
            	    // InternalPhishGuardDsl.g:529:4: (lv_conditions_9_0= ruleCondition )
            	    // InternalPhishGuardDsl.g:530:5: lv_conditions_9_0= ruleCondition
            	    {

            	    					newCompositeNode(grammarAccess.getRegleAccess().getConditionsConditionParserRuleCall_8_0());
            	    				
            	    pushFollow(FOLLOW_23);
            	    lv_conditions_9_0=ruleCondition();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getRegleRule());
            	    					}
            	    					add(
            	    						current,
            	    						"conditions",
            	    						lv_conditions_9_0,
            	    						"cm.enspd.phishguard.dsl.PhishGuardDsl.Condition");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    if ( cnt8 >= 1 ) break loop8;
                        EarlyExitException eee =
                            new EarlyExitException(8, input);
                        throw eee;
                }
                cnt8++;
            } while (true);

            otherlv_10=(Token)match(input,16,FOLLOW_24); 

            			newLeafNode(otherlv_10, grammarAccess.getRegleAccess().getRightCurlyBracketKeyword_9());
            		
            otherlv_11=(Token)match(input,28,FOLLOW_25); 

            			newLeafNode(otherlv_11, grammarAccess.getRegleAccess().getAlorsKeyword_10());
            		
            otherlv_12=(Token)match(input,29,FOLLOW_7); 

            			newLeafNode(otherlv_12, grammarAccess.getRegleAccess().getScoreKeyword_11());
            		
            // InternalPhishGuardDsl.g:559:3: ( (lv_score_13_0= RULE_INT ) )
            // InternalPhishGuardDsl.g:560:4: (lv_score_13_0= RULE_INT )
            {
            // InternalPhishGuardDsl.g:560:4: (lv_score_13_0= RULE_INT )
            // InternalPhishGuardDsl.g:561:5: lv_score_13_0= RULE_INT
            {
            lv_score_13_0=(Token)match(input,RULE_INT,FOLLOW_26); 

            					newLeafNode(lv_score_13_0, grammarAccess.getRegleAccess().getScoreINTTerminalRuleCall_12_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getRegleRule());
            					}
            					setWithLastConsumed(
            						current,
            						"score",
            						lv_score_13_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_14=(Token)match(input,30,FOLLOW_27); 

            			newLeafNode(otherlv_14, grammarAccess.getRegleAccess().getNiveauKeyword_13());
            		
            // InternalPhishGuardDsl.g:581:3: ( (lv_severite_15_0= ruleSeverite ) )
            // InternalPhishGuardDsl.g:582:4: (lv_severite_15_0= ruleSeverite )
            {
            // InternalPhishGuardDsl.g:582:4: (lv_severite_15_0= ruleSeverite )
            // InternalPhishGuardDsl.g:583:5: lv_severite_15_0= ruleSeverite
            {

            					newCompositeNode(grammarAccess.getRegleAccess().getSeveriteSeveriteEnumRuleCall_14_0());
            				
            pushFollow(FOLLOW_28);
            lv_severite_15_0=ruleSeverite();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getRegleRule());
            					}
            					set(
            						current,
            						"severite",
            						lv_severite_15_0,
            						"cm.enspd.phishguard.dsl.PhishGuardDsl.Severite");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_16=(Token)match(input,31,FOLLOW_29); 

            			newLeafNode(otherlv_16, grammarAccess.getRegleAccess().getActionKeyword_15());
            		
            // InternalPhishGuardDsl.g:604:3: ( (lv_action_17_0= ruleAction ) )
            // InternalPhishGuardDsl.g:605:4: (lv_action_17_0= ruleAction )
            {
            // InternalPhishGuardDsl.g:605:4: (lv_action_17_0= ruleAction )
            // InternalPhishGuardDsl.g:606:5: lv_action_17_0= ruleAction
            {

            					newCompositeNode(grammarAccess.getRegleAccess().getActionActionEnumRuleCall_16_0());
            				
            pushFollow(FOLLOW_30);
            lv_action_17_0=ruleAction();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getRegleRule());
            					}
            					set(
            						current,
            						"action",
            						lv_action_17_0,
            						"cm.enspd.phishguard.dsl.PhishGuardDsl.Action");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_18=(Token)match(input,16,FOLLOW_2); 

            			newLeafNode(otherlv_18, grammarAccess.getRegleAccess().getRightCurlyBracketKeyword_17());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleRegle"


    // $ANTLR start "entryRuleCondition"
    // InternalPhishGuardDsl.g:631:1: entryRuleCondition returns [EObject current=null] : iv_ruleCondition= ruleCondition EOF ;
    public final EObject entryRuleCondition() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCondition = null;


        try {
            // InternalPhishGuardDsl.g:631:50: (iv_ruleCondition= ruleCondition EOF )
            // InternalPhishGuardDsl.g:632:2: iv_ruleCondition= ruleCondition EOF
            {
             newCompositeNode(grammarAccess.getConditionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCondition=ruleCondition();

            state._fsp--;

             current =iv_ruleCondition; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleCondition"


    // $ANTLR start "ruleCondition"
    // InternalPhishGuardDsl.g:638:1: ruleCondition returns [EObject current=null] : (this_ImitationMarque_0= ruleImitationMarque | this_AgeDomaine_1= ruleAgeDomaine | this_ExtensionSuspecte_2= ruleExtensionSuspecte | this_MotsDansUrl_3= ruleMotsDansUrl | this_SansHttps_4= ruleSansHttps | this_AdresseIP_5= ruleAdresseIP | this_LongueurUrl_6= ruleLongueurUrl | this_Raccourcisseur_7= ruleRaccourcisseur | this_ListeNoire_8= ruleListeNoire ) ;
    public final EObject ruleCondition() throws RecognitionException {
        EObject current = null;

        EObject this_ImitationMarque_0 = null;

        EObject this_AgeDomaine_1 = null;

        EObject this_ExtensionSuspecte_2 = null;

        EObject this_MotsDansUrl_3 = null;

        EObject this_SansHttps_4 = null;

        EObject this_AdresseIP_5 = null;

        EObject this_LongueurUrl_6 = null;

        EObject this_Raccourcisseur_7 = null;

        EObject this_ListeNoire_8 = null;



        	enterRule();

        try {
            // InternalPhishGuardDsl.g:644:2: ( (this_ImitationMarque_0= ruleImitationMarque | this_AgeDomaine_1= ruleAgeDomaine | this_ExtensionSuspecte_2= ruleExtensionSuspecte | this_MotsDansUrl_3= ruleMotsDansUrl | this_SansHttps_4= ruleSansHttps | this_AdresseIP_5= ruleAdresseIP | this_LongueurUrl_6= ruleLongueurUrl | this_Raccourcisseur_7= ruleRaccourcisseur | this_ListeNoire_8= ruleListeNoire ) )
            // InternalPhishGuardDsl.g:645:2: (this_ImitationMarque_0= ruleImitationMarque | this_AgeDomaine_1= ruleAgeDomaine | this_ExtensionSuspecte_2= ruleExtensionSuspecte | this_MotsDansUrl_3= ruleMotsDansUrl | this_SansHttps_4= ruleSansHttps | this_AdresseIP_5= ruleAdresseIP | this_LongueurUrl_6= ruleLongueurUrl | this_Raccourcisseur_7= ruleRaccourcisseur | this_ListeNoire_8= ruleListeNoire )
            {
            // InternalPhishGuardDsl.g:645:2: (this_ImitationMarque_0= ruleImitationMarque | this_AgeDomaine_1= ruleAgeDomaine | this_ExtensionSuspecte_2= ruleExtensionSuspecte | this_MotsDansUrl_3= ruleMotsDansUrl | this_SansHttps_4= ruleSansHttps | this_AdresseIP_5= ruleAdresseIP | this_LongueurUrl_6= ruleLongueurUrl | this_Raccourcisseur_7= ruleRaccourcisseur | this_ListeNoire_8= ruleListeNoire )
            int alt9=9;
            switch ( input.LA(1) ) {
            case 32:
                {
                alt9=1;
                }
                break;
            case 34:
                {
                alt9=2;
                }
                break;
            case 36:
                {
                alt9=3;
                }
                break;
            case 37:
                {
                alt9=4;
                }
                break;
            case 38:
                {
                alt9=5;
                }
                break;
            case 39:
                {
                alt9=6;
                }
                break;
            case 40:
                {
                alt9=7;
                }
                break;
            case 42:
                {
                alt9=8;
                }
                break;
            case 43:
                {
                alt9=9;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 9, 0, input);

                throw nvae;
            }

            switch (alt9) {
                case 1 :
                    // InternalPhishGuardDsl.g:646:3: this_ImitationMarque_0= ruleImitationMarque
                    {

                    			newCompositeNode(grammarAccess.getConditionAccess().getImitationMarqueParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_ImitationMarque_0=ruleImitationMarque();

                    state._fsp--;


                    			current = this_ImitationMarque_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalPhishGuardDsl.g:655:3: this_AgeDomaine_1= ruleAgeDomaine
                    {

                    			newCompositeNode(grammarAccess.getConditionAccess().getAgeDomaineParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_AgeDomaine_1=ruleAgeDomaine();

                    state._fsp--;


                    			current = this_AgeDomaine_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 3 :
                    // InternalPhishGuardDsl.g:664:3: this_ExtensionSuspecte_2= ruleExtensionSuspecte
                    {

                    			newCompositeNode(grammarAccess.getConditionAccess().getExtensionSuspecteParserRuleCall_2());
                    		
                    pushFollow(FOLLOW_2);
                    this_ExtensionSuspecte_2=ruleExtensionSuspecte();

                    state._fsp--;


                    			current = this_ExtensionSuspecte_2;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 4 :
                    // InternalPhishGuardDsl.g:673:3: this_MotsDansUrl_3= ruleMotsDansUrl
                    {

                    			newCompositeNode(grammarAccess.getConditionAccess().getMotsDansUrlParserRuleCall_3());
                    		
                    pushFollow(FOLLOW_2);
                    this_MotsDansUrl_3=ruleMotsDansUrl();

                    state._fsp--;


                    			current = this_MotsDansUrl_3;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 5 :
                    // InternalPhishGuardDsl.g:682:3: this_SansHttps_4= ruleSansHttps
                    {

                    			newCompositeNode(grammarAccess.getConditionAccess().getSansHttpsParserRuleCall_4());
                    		
                    pushFollow(FOLLOW_2);
                    this_SansHttps_4=ruleSansHttps();

                    state._fsp--;


                    			current = this_SansHttps_4;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 6 :
                    // InternalPhishGuardDsl.g:691:3: this_AdresseIP_5= ruleAdresseIP
                    {

                    			newCompositeNode(grammarAccess.getConditionAccess().getAdresseIPParserRuleCall_5());
                    		
                    pushFollow(FOLLOW_2);
                    this_AdresseIP_5=ruleAdresseIP();

                    state._fsp--;


                    			current = this_AdresseIP_5;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 7 :
                    // InternalPhishGuardDsl.g:700:3: this_LongueurUrl_6= ruleLongueurUrl
                    {

                    			newCompositeNode(grammarAccess.getConditionAccess().getLongueurUrlParserRuleCall_6());
                    		
                    pushFollow(FOLLOW_2);
                    this_LongueurUrl_6=ruleLongueurUrl();

                    state._fsp--;


                    			current = this_LongueurUrl_6;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 8 :
                    // InternalPhishGuardDsl.g:709:3: this_Raccourcisseur_7= ruleRaccourcisseur
                    {

                    			newCompositeNode(grammarAccess.getConditionAccess().getRaccourcisseurParserRuleCall_7());
                    		
                    pushFollow(FOLLOW_2);
                    this_Raccourcisseur_7=ruleRaccourcisseur();

                    state._fsp--;


                    			current = this_Raccourcisseur_7;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 9 :
                    // InternalPhishGuardDsl.g:718:3: this_ListeNoire_8= ruleListeNoire
                    {

                    			newCompositeNode(grammarAccess.getConditionAccess().getListeNoireParserRuleCall_8());
                    		
                    pushFollow(FOLLOW_2);
                    this_ListeNoire_8=ruleListeNoire();

                    state._fsp--;


                    			current = this_ListeNoire_8;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleCondition"


    // $ANTLR start "entryRuleImitationMarque"
    // InternalPhishGuardDsl.g:730:1: entryRuleImitationMarque returns [EObject current=null] : iv_ruleImitationMarque= ruleImitationMarque EOF ;
    public final EObject entryRuleImitationMarque() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleImitationMarque = null;


        try {
            // InternalPhishGuardDsl.g:730:56: (iv_ruleImitationMarque= ruleImitationMarque EOF )
            // InternalPhishGuardDsl.g:731:2: iv_ruleImitationMarque= ruleImitationMarque EOF
            {
             newCompositeNode(grammarAccess.getImitationMarqueRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleImitationMarque=ruleImitationMarque();

            state._fsp--;

             current =iv_ruleImitationMarque; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleImitationMarque"


    // $ANTLR start "ruleImitationMarque"
    // InternalPhishGuardDsl.g:737:1: ruleImitationMarque returns [EObject current=null] : (otherlv_0= 'imite' ( (otherlv_1= RULE_ID ) ) (otherlv_2= 'distance' ( (lv_distanceMax_3_0= RULE_INT ) ) )? ) ;
    public final EObject ruleImitationMarque() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token lv_distanceMax_3_0=null;


        	enterRule();

        try {
            // InternalPhishGuardDsl.g:743:2: ( (otherlv_0= 'imite' ( (otherlv_1= RULE_ID ) ) (otherlv_2= 'distance' ( (lv_distanceMax_3_0= RULE_INT ) ) )? ) )
            // InternalPhishGuardDsl.g:744:2: (otherlv_0= 'imite' ( (otherlv_1= RULE_ID ) ) (otherlv_2= 'distance' ( (lv_distanceMax_3_0= RULE_INT ) ) )? )
            {
            // InternalPhishGuardDsl.g:744:2: (otherlv_0= 'imite' ( (otherlv_1= RULE_ID ) ) (otherlv_2= 'distance' ( (lv_distanceMax_3_0= RULE_INT ) ) )? )
            // InternalPhishGuardDsl.g:745:3: otherlv_0= 'imite' ( (otherlv_1= RULE_ID ) ) (otherlv_2= 'distance' ( (lv_distanceMax_3_0= RULE_INT ) ) )?
            {
            otherlv_0=(Token)match(input,32,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getImitationMarqueAccess().getImiteKeyword_0());
            		
            // InternalPhishGuardDsl.g:749:3: ( (otherlv_1= RULE_ID ) )
            // InternalPhishGuardDsl.g:750:4: (otherlv_1= RULE_ID )
            {
            // InternalPhishGuardDsl.g:750:4: (otherlv_1= RULE_ID )
            // InternalPhishGuardDsl.g:751:5: otherlv_1= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getImitationMarqueRule());
            					}
            				
            otherlv_1=(Token)match(input,RULE_ID,FOLLOW_31); 

            					newLeafNode(otherlv_1, grammarAccess.getImitationMarqueAccess().getMarqueMarqueCrossReference_1_0());
            				

            }


            }

            // InternalPhishGuardDsl.g:762:3: (otherlv_2= 'distance' ( (lv_distanceMax_3_0= RULE_INT ) ) )?
            int alt10=2;
            int LA10_0 = input.LA(1);

            if ( (LA10_0==33) ) {
                alt10=1;
            }
            switch (alt10) {
                case 1 :
                    // InternalPhishGuardDsl.g:763:4: otherlv_2= 'distance' ( (lv_distanceMax_3_0= RULE_INT ) )
                    {
                    otherlv_2=(Token)match(input,33,FOLLOW_7); 

                    				newLeafNode(otherlv_2, grammarAccess.getImitationMarqueAccess().getDistanceKeyword_2_0());
                    			
                    // InternalPhishGuardDsl.g:767:4: ( (lv_distanceMax_3_0= RULE_INT ) )
                    // InternalPhishGuardDsl.g:768:5: (lv_distanceMax_3_0= RULE_INT )
                    {
                    // InternalPhishGuardDsl.g:768:5: (lv_distanceMax_3_0= RULE_INT )
                    // InternalPhishGuardDsl.g:769:6: lv_distanceMax_3_0= RULE_INT
                    {
                    lv_distanceMax_3_0=(Token)match(input,RULE_INT,FOLLOW_2); 

                    						newLeafNode(lv_distanceMax_3_0, grammarAccess.getImitationMarqueAccess().getDistanceMaxINTTerminalRuleCall_2_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getImitationMarqueRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"distanceMax",
                    							lv_distanceMax_3_0,
                    							"org.eclipse.xtext.common.Terminals.INT");
                    					

                    }


                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleImitationMarque"


    // $ANTLR start "entryRuleAgeDomaine"
    // InternalPhishGuardDsl.g:790:1: entryRuleAgeDomaine returns [EObject current=null] : iv_ruleAgeDomaine= ruleAgeDomaine EOF ;
    public final EObject entryRuleAgeDomaine() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleAgeDomaine = null;


        try {
            // InternalPhishGuardDsl.g:790:51: (iv_ruleAgeDomaine= ruleAgeDomaine EOF )
            // InternalPhishGuardDsl.g:791:2: iv_ruleAgeDomaine= ruleAgeDomaine EOF
            {
             newCompositeNode(grammarAccess.getAgeDomaineRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleAgeDomaine=ruleAgeDomaine();

            state._fsp--;

             current =iv_ruleAgeDomaine; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleAgeDomaine"


    // $ANTLR start "ruleAgeDomaine"
    // InternalPhishGuardDsl.g:797:1: ruleAgeDomaine returns [EObject current=null] : (otherlv_0= 'domaine_recent' ( (lv_joursMax_1_0= RULE_INT ) ) otherlv_2= 'jours' ) ;
    public final EObject ruleAgeDomaine() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_joursMax_1_0=null;
        Token otherlv_2=null;


        	enterRule();

        try {
            // InternalPhishGuardDsl.g:803:2: ( (otherlv_0= 'domaine_recent' ( (lv_joursMax_1_0= RULE_INT ) ) otherlv_2= 'jours' ) )
            // InternalPhishGuardDsl.g:804:2: (otherlv_0= 'domaine_recent' ( (lv_joursMax_1_0= RULE_INT ) ) otherlv_2= 'jours' )
            {
            // InternalPhishGuardDsl.g:804:2: (otherlv_0= 'domaine_recent' ( (lv_joursMax_1_0= RULE_INT ) ) otherlv_2= 'jours' )
            // InternalPhishGuardDsl.g:805:3: otherlv_0= 'domaine_recent' ( (lv_joursMax_1_0= RULE_INT ) ) otherlv_2= 'jours'
            {
            otherlv_0=(Token)match(input,34,FOLLOW_7); 

            			newLeafNode(otherlv_0, grammarAccess.getAgeDomaineAccess().getDomaine_recentKeyword_0());
            		
            // InternalPhishGuardDsl.g:809:3: ( (lv_joursMax_1_0= RULE_INT ) )
            // InternalPhishGuardDsl.g:810:4: (lv_joursMax_1_0= RULE_INT )
            {
            // InternalPhishGuardDsl.g:810:4: (lv_joursMax_1_0= RULE_INT )
            // InternalPhishGuardDsl.g:811:5: lv_joursMax_1_0= RULE_INT
            {
            lv_joursMax_1_0=(Token)match(input,RULE_INT,FOLLOW_32); 

            					newLeafNode(lv_joursMax_1_0, grammarAccess.getAgeDomaineAccess().getJoursMaxINTTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getAgeDomaineRule());
            					}
            					setWithLastConsumed(
            						current,
            						"joursMax",
            						lv_joursMax_1_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_2=(Token)match(input,35,FOLLOW_2); 

            			newLeafNode(otherlv_2, grammarAccess.getAgeDomaineAccess().getJoursKeyword_2());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleAgeDomaine"


    // $ANTLR start "entryRuleExtensionSuspecte"
    // InternalPhishGuardDsl.g:835:1: entryRuleExtensionSuspecte returns [EObject current=null] : iv_ruleExtensionSuspecte= ruleExtensionSuspecte EOF ;
    public final EObject entryRuleExtensionSuspecte() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleExtensionSuspecte = null;


        try {
            // InternalPhishGuardDsl.g:835:58: (iv_ruleExtensionSuspecte= ruleExtensionSuspecte EOF )
            // InternalPhishGuardDsl.g:836:2: iv_ruleExtensionSuspecte= ruleExtensionSuspecte EOF
            {
             newCompositeNode(grammarAccess.getExtensionSuspecteRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleExtensionSuspecte=ruleExtensionSuspecte();

            state._fsp--;

             current =iv_ruleExtensionSuspecte; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleExtensionSuspecte"


    // $ANTLR start "ruleExtensionSuspecte"
    // InternalPhishGuardDsl.g:842:1: ruleExtensionSuspecte returns [EObject current=null] : (otherlv_0= 'extension_parmi' otherlv_1= '[' ( (lv_extensions_2_0= RULE_STRING ) ) (otherlv_3= ',' ( (lv_extensions_4_0= RULE_STRING ) ) )* otherlv_5= ']' ) ;
    public final EObject ruleExtensionSuspecte() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_extensions_2_0=null;
        Token otherlv_3=null;
        Token lv_extensions_4_0=null;
        Token otherlv_5=null;


        	enterRule();

        try {
            // InternalPhishGuardDsl.g:848:2: ( (otherlv_0= 'extension_parmi' otherlv_1= '[' ( (lv_extensions_2_0= RULE_STRING ) ) (otherlv_3= ',' ( (lv_extensions_4_0= RULE_STRING ) ) )* otherlv_5= ']' ) )
            // InternalPhishGuardDsl.g:849:2: (otherlv_0= 'extension_parmi' otherlv_1= '[' ( (lv_extensions_2_0= RULE_STRING ) ) (otherlv_3= ',' ( (lv_extensions_4_0= RULE_STRING ) ) )* otherlv_5= ']' )
            {
            // InternalPhishGuardDsl.g:849:2: (otherlv_0= 'extension_parmi' otherlv_1= '[' ( (lv_extensions_2_0= RULE_STRING ) ) (otherlv_3= ',' ( (lv_extensions_4_0= RULE_STRING ) ) )* otherlv_5= ']' )
            // InternalPhishGuardDsl.g:850:3: otherlv_0= 'extension_parmi' otherlv_1= '[' ( (lv_extensions_2_0= RULE_STRING ) ) (otherlv_3= ',' ( (lv_extensions_4_0= RULE_STRING ) ) )* otherlv_5= ']'
            {
            otherlv_0=(Token)match(input,36,FOLLOW_16); 

            			newLeafNode(otherlv_0, grammarAccess.getExtensionSuspecteAccess().getExtension_parmiKeyword_0());
            		
            otherlv_1=(Token)match(input,22,FOLLOW_13); 

            			newLeafNode(otherlv_1, grammarAccess.getExtensionSuspecteAccess().getLeftSquareBracketKeyword_1());
            		
            // InternalPhishGuardDsl.g:858:3: ( (lv_extensions_2_0= RULE_STRING ) )
            // InternalPhishGuardDsl.g:859:4: (lv_extensions_2_0= RULE_STRING )
            {
            // InternalPhishGuardDsl.g:859:4: (lv_extensions_2_0= RULE_STRING )
            // InternalPhishGuardDsl.g:860:5: lv_extensions_2_0= RULE_STRING
            {
            lv_extensions_2_0=(Token)match(input,RULE_STRING,FOLLOW_17); 

            					newLeafNode(lv_extensions_2_0, grammarAccess.getExtensionSuspecteAccess().getExtensionsSTRINGTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getExtensionSuspecteRule());
            					}
            					addWithLastConsumed(
            						current,
            						"extensions",
            						lv_extensions_2_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            // InternalPhishGuardDsl.g:876:3: (otherlv_3= ',' ( (lv_extensions_4_0= RULE_STRING ) ) )*
            loop11:
            do {
                int alt11=2;
                int LA11_0 = input.LA(1);

                if ( (LA11_0==19) ) {
                    alt11=1;
                }


                switch (alt11) {
            	case 1 :
            	    // InternalPhishGuardDsl.g:877:4: otherlv_3= ',' ( (lv_extensions_4_0= RULE_STRING ) )
            	    {
            	    otherlv_3=(Token)match(input,19,FOLLOW_13); 

            	    				newLeafNode(otherlv_3, grammarAccess.getExtensionSuspecteAccess().getCommaKeyword_3_0());
            	    			
            	    // InternalPhishGuardDsl.g:881:4: ( (lv_extensions_4_0= RULE_STRING ) )
            	    // InternalPhishGuardDsl.g:882:5: (lv_extensions_4_0= RULE_STRING )
            	    {
            	    // InternalPhishGuardDsl.g:882:5: (lv_extensions_4_0= RULE_STRING )
            	    // InternalPhishGuardDsl.g:883:6: lv_extensions_4_0= RULE_STRING
            	    {
            	    lv_extensions_4_0=(Token)match(input,RULE_STRING,FOLLOW_17); 

            	    						newLeafNode(lv_extensions_4_0, grammarAccess.getExtensionSuspecteAccess().getExtensionsSTRINGTerminalRuleCall_3_1_0());
            	    					

            	    						if (current==null) {
            	    							current = createModelElement(grammarAccess.getExtensionSuspecteRule());
            	    						}
            	    						addWithLastConsumed(
            	    							current,
            	    							"extensions",
            	    							lv_extensions_4_0,
            	    							"org.eclipse.xtext.common.Terminals.STRING");
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop11;
                }
            } while (true);

            otherlv_5=(Token)match(input,23,FOLLOW_2); 

            			newLeafNode(otherlv_5, grammarAccess.getExtensionSuspecteAccess().getRightSquareBracketKeyword_4());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleExtensionSuspecte"


    // $ANTLR start "entryRuleMotsDansUrl"
    // InternalPhishGuardDsl.g:908:1: entryRuleMotsDansUrl returns [EObject current=null] : iv_ruleMotsDansUrl= ruleMotsDansUrl EOF ;
    public final EObject entryRuleMotsDansUrl() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleMotsDansUrl = null;


        try {
            // InternalPhishGuardDsl.g:908:52: (iv_ruleMotsDansUrl= ruleMotsDansUrl EOF )
            // InternalPhishGuardDsl.g:909:2: iv_ruleMotsDansUrl= ruleMotsDansUrl EOF
            {
             newCompositeNode(grammarAccess.getMotsDansUrlRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleMotsDansUrl=ruleMotsDansUrl();

            state._fsp--;

             current =iv_ruleMotsDansUrl; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleMotsDansUrl"


    // $ANTLR start "ruleMotsDansUrl"
    // InternalPhishGuardDsl.g:915:1: ruleMotsDansUrl returns [EObject current=null] : (otherlv_0= 'url_contient' ( (otherlv_1= RULE_ID ) ) ) ;
    public final EObject ruleMotsDansUrl() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;


        	enterRule();

        try {
            // InternalPhishGuardDsl.g:921:2: ( (otherlv_0= 'url_contient' ( (otherlv_1= RULE_ID ) ) ) )
            // InternalPhishGuardDsl.g:922:2: (otherlv_0= 'url_contient' ( (otherlv_1= RULE_ID ) ) )
            {
            // InternalPhishGuardDsl.g:922:2: (otherlv_0= 'url_contient' ( (otherlv_1= RULE_ID ) ) )
            // InternalPhishGuardDsl.g:923:3: otherlv_0= 'url_contient' ( (otherlv_1= RULE_ID ) )
            {
            otherlv_0=(Token)match(input,37,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getMotsDansUrlAccess().getUrl_contientKeyword_0());
            		
            // InternalPhishGuardDsl.g:927:3: ( (otherlv_1= RULE_ID ) )
            // InternalPhishGuardDsl.g:928:4: (otherlv_1= RULE_ID )
            {
            // InternalPhishGuardDsl.g:928:4: (otherlv_1= RULE_ID )
            // InternalPhishGuardDsl.g:929:5: otherlv_1= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getMotsDansUrlRule());
            					}
            				
            otherlv_1=(Token)match(input,RULE_ID,FOLLOW_2); 

            					newLeafNode(otherlv_1, grammarAccess.getMotsDansUrlAccess().getListeListeMotsCrossReference_1_0());
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleMotsDansUrl"


    // $ANTLR start "entryRuleSansHttps"
    // InternalPhishGuardDsl.g:944:1: entryRuleSansHttps returns [EObject current=null] : iv_ruleSansHttps= ruleSansHttps EOF ;
    public final EObject entryRuleSansHttps() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSansHttps = null;


        try {
            // InternalPhishGuardDsl.g:944:50: (iv_ruleSansHttps= ruleSansHttps EOF )
            // InternalPhishGuardDsl.g:945:2: iv_ruleSansHttps= ruleSansHttps EOF
            {
             newCompositeNode(grammarAccess.getSansHttpsRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSansHttps=ruleSansHttps();

            state._fsp--;

             current =iv_ruleSansHttps; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleSansHttps"


    // $ANTLR start "ruleSansHttps"
    // InternalPhishGuardDsl.g:951:1: ruleSansHttps returns [EObject current=null] : ( () otherlv_1= 'sans_https' ) ;
    public final EObject ruleSansHttps() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;


        	enterRule();

        try {
            // InternalPhishGuardDsl.g:957:2: ( ( () otherlv_1= 'sans_https' ) )
            // InternalPhishGuardDsl.g:958:2: ( () otherlv_1= 'sans_https' )
            {
            // InternalPhishGuardDsl.g:958:2: ( () otherlv_1= 'sans_https' )
            // InternalPhishGuardDsl.g:959:3: () otherlv_1= 'sans_https'
            {
            // InternalPhishGuardDsl.g:959:3: ()
            // InternalPhishGuardDsl.g:960:4: 
            {

            				current = forceCreateModelElement(
            					grammarAccess.getSansHttpsAccess().getSansHttpsAction_0(),
            					current);
            			

            }

            otherlv_1=(Token)match(input,38,FOLLOW_2); 

            			newLeafNode(otherlv_1, grammarAccess.getSansHttpsAccess().getSans_httpsKeyword_1());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSansHttps"


    // $ANTLR start "entryRuleAdresseIP"
    // InternalPhishGuardDsl.g:974:1: entryRuleAdresseIP returns [EObject current=null] : iv_ruleAdresseIP= ruleAdresseIP EOF ;
    public final EObject entryRuleAdresseIP() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleAdresseIP = null;


        try {
            // InternalPhishGuardDsl.g:974:50: (iv_ruleAdresseIP= ruleAdresseIP EOF )
            // InternalPhishGuardDsl.g:975:2: iv_ruleAdresseIP= ruleAdresseIP EOF
            {
             newCompositeNode(grammarAccess.getAdresseIPRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleAdresseIP=ruleAdresseIP();

            state._fsp--;

             current =iv_ruleAdresseIP; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleAdresseIP"


    // $ANTLR start "ruleAdresseIP"
    // InternalPhishGuardDsl.g:981:1: ruleAdresseIP returns [EObject current=null] : ( () otherlv_1= 'hote_ip' ) ;
    public final EObject ruleAdresseIP() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;


        	enterRule();

        try {
            // InternalPhishGuardDsl.g:987:2: ( ( () otherlv_1= 'hote_ip' ) )
            // InternalPhishGuardDsl.g:988:2: ( () otherlv_1= 'hote_ip' )
            {
            // InternalPhishGuardDsl.g:988:2: ( () otherlv_1= 'hote_ip' )
            // InternalPhishGuardDsl.g:989:3: () otherlv_1= 'hote_ip'
            {
            // InternalPhishGuardDsl.g:989:3: ()
            // InternalPhishGuardDsl.g:990:4: 
            {

            				current = forceCreateModelElement(
            					grammarAccess.getAdresseIPAccess().getAdresseIPAction_0(),
            					current);
            			

            }

            otherlv_1=(Token)match(input,39,FOLLOW_2); 

            			newLeafNode(otherlv_1, grammarAccess.getAdresseIPAccess().getHote_ipKeyword_1());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleAdresseIP"


    // $ANTLR start "entryRuleLongueurUrl"
    // InternalPhishGuardDsl.g:1004:1: entryRuleLongueurUrl returns [EObject current=null] : iv_ruleLongueurUrl= ruleLongueurUrl EOF ;
    public final EObject entryRuleLongueurUrl() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleLongueurUrl = null;


        try {
            // InternalPhishGuardDsl.g:1004:52: (iv_ruleLongueurUrl= ruleLongueurUrl EOF )
            // InternalPhishGuardDsl.g:1005:2: iv_ruleLongueurUrl= ruleLongueurUrl EOF
            {
             newCompositeNode(grammarAccess.getLongueurUrlRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleLongueurUrl=ruleLongueurUrl();

            state._fsp--;

             current =iv_ruleLongueurUrl; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleLongueurUrl"


    // $ANTLR start "ruleLongueurUrl"
    // InternalPhishGuardDsl.g:1011:1: ruleLongueurUrl returns [EObject current=null] : (otherlv_0= 'url_longueur' otherlv_1= '>' ( (lv_max_2_0= RULE_INT ) ) ) ;
    public final EObject ruleLongueurUrl() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_max_2_0=null;


        	enterRule();

        try {
            // InternalPhishGuardDsl.g:1017:2: ( (otherlv_0= 'url_longueur' otherlv_1= '>' ( (lv_max_2_0= RULE_INT ) ) ) )
            // InternalPhishGuardDsl.g:1018:2: (otherlv_0= 'url_longueur' otherlv_1= '>' ( (lv_max_2_0= RULE_INT ) ) )
            {
            // InternalPhishGuardDsl.g:1018:2: (otherlv_0= 'url_longueur' otherlv_1= '>' ( (lv_max_2_0= RULE_INT ) ) )
            // InternalPhishGuardDsl.g:1019:3: otherlv_0= 'url_longueur' otherlv_1= '>' ( (lv_max_2_0= RULE_INT ) )
            {
            otherlv_0=(Token)match(input,40,FOLLOW_33); 

            			newLeafNode(otherlv_0, grammarAccess.getLongueurUrlAccess().getUrl_longueurKeyword_0());
            		
            otherlv_1=(Token)match(input,41,FOLLOW_7); 

            			newLeafNode(otherlv_1, grammarAccess.getLongueurUrlAccess().getGreaterThanSignKeyword_1());
            		
            // InternalPhishGuardDsl.g:1027:3: ( (lv_max_2_0= RULE_INT ) )
            // InternalPhishGuardDsl.g:1028:4: (lv_max_2_0= RULE_INT )
            {
            // InternalPhishGuardDsl.g:1028:4: (lv_max_2_0= RULE_INT )
            // InternalPhishGuardDsl.g:1029:5: lv_max_2_0= RULE_INT
            {
            lv_max_2_0=(Token)match(input,RULE_INT,FOLLOW_2); 

            					newLeafNode(lv_max_2_0, grammarAccess.getLongueurUrlAccess().getMaxINTTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getLongueurUrlRule());
            					}
            					setWithLastConsumed(
            						current,
            						"max",
            						lv_max_2_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleLongueurUrl"


    // $ANTLR start "entryRuleRaccourcisseur"
    // InternalPhishGuardDsl.g:1049:1: entryRuleRaccourcisseur returns [EObject current=null] : iv_ruleRaccourcisseur= ruleRaccourcisseur EOF ;
    public final EObject entryRuleRaccourcisseur() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleRaccourcisseur = null;


        try {
            // InternalPhishGuardDsl.g:1049:55: (iv_ruleRaccourcisseur= ruleRaccourcisseur EOF )
            // InternalPhishGuardDsl.g:1050:2: iv_ruleRaccourcisseur= ruleRaccourcisseur EOF
            {
             newCompositeNode(grammarAccess.getRaccourcisseurRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleRaccourcisseur=ruleRaccourcisseur();

            state._fsp--;

             current =iv_ruleRaccourcisseur; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleRaccourcisseur"


    // $ANTLR start "ruleRaccourcisseur"
    // InternalPhishGuardDsl.g:1056:1: ruleRaccourcisseur returns [EObject current=null] : ( () otherlv_1= 'lien_raccourci' ) ;
    public final EObject ruleRaccourcisseur() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;


        	enterRule();

        try {
            // InternalPhishGuardDsl.g:1062:2: ( ( () otherlv_1= 'lien_raccourci' ) )
            // InternalPhishGuardDsl.g:1063:2: ( () otherlv_1= 'lien_raccourci' )
            {
            // InternalPhishGuardDsl.g:1063:2: ( () otherlv_1= 'lien_raccourci' )
            // InternalPhishGuardDsl.g:1064:3: () otherlv_1= 'lien_raccourci'
            {
            // InternalPhishGuardDsl.g:1064:3: ()
            // InternalPhishGuardDsl.g:1065:4: 
            {

            				current = forceCreateModelElement(
            					grammarAccess.getRaccourcisseurAccess().getRaccourcisseurAction_0(),
            					current);
            			

            }

            otherlv_1=(Token)match(input,42,FOLLOW_2); 

            			newLeafNode(otherlv_1, grammarAccess.getRaccourcisseurAccess().getLien_raccourciKeyword_1());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleRaccourcisseur"


    // $ANTLR start "entryRuleListeNoire"
    // InternalPhishGuardDsl.g:1079:1: entryRuleListeNoire returns [EObject current=null] : iv_ruleListeNoire= ruleListeNoire EOF ;
    public final EObject entryRuleListeNoire() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleListeNoire = null;


        try {
            // InternalPhishGuardDsl.g:1079:51: (iv_ruleListeNoire= ruleListeNoire EOF )
            // InternalPhishGuardDsl.g:1080:2: iv_ruleListeNoire= ruleListeNoire EOF
            {
             newCompositeNode(grammarAccess.getListeNoireRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleListeNoire=ruleListeNoire();

            state._fsp--;

             current =iv_ruleListeNoire; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleListeNoire"


    // $ANTLR start "ruleListeNoire"
    // InternalPhishGuardDsl.g:1086:1: ruleListeNoire returns [EObject current=null] : (otherlv_0= 'liste_noire' ( (lv_source_1_0= ruleSourceListe ) ) ) ;
    public final EObject ruleListeNoire() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Enumerator lv_source_1_0 = null;



        	enterRule();

        try {
            // InternalPhishGuardDsl.g:1092:2: ( (otherlv_0= 'liste_noire' ( (lv_source_1_0= ruleSourceListe ) ) ) )
            // InternalPhishGuardDsl.g:1093:2: (otherlv_0= 'liste_noire' ( (lv_source_1_0= ruleSourceListe ) ) )
            {
            // InternalPhishGuardDsl.g:1093:2: (otherlv_0= 'liste_noire' ( (lv_source_1_0= ruleSourceListe ) ) )
            // InternalPhishGuardDsl.g:1094:3: otherlv_0= 'liste_noire' ( (lv_source_1_0= ruleSourceListe ) )
            {
            otherlv_0=(Token)match(input,43,FOLLOW_34); 

            			newLeafNode(otherlv_0, grammarAccess.getListeNoireAccess().getListe_noireKeyword_0());
            		
            // InternalPhishGuardDsl.g:1098:3: ( (lv_source_1_0= ruleSourceListe ) )
            // InternalPhishGuardDsl.g:1099:4: (lv_source_1_0= ruleSourceListe )
            {
            // InternalPhishGuardDsl.g:1099:4: (lv_source_1_0= ruleSourceListe )
            // InternalPhishGuardDsl.g:1100:5: lv_source_1_0= ruleSourceListe
            {

            					newCompositeNode(grammarAccess.getListeNoireAccess().getSourceSourceListeEnumRuleCall_1_0());
            				
            pushFollow(FOLLOW_2);
            lv_source_1_0=ruleSourceListe();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getListeNoireRule());
            					}
            					set(
            						current,
            						"source",
            						lv_source_1_0,
            						"cm.enspd.phishguard.dsl.PhishGuardDsl.SourceListe");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleListeNoire"


    // $ANTLR start "ruleOperateur"
    // InternalPhishGuardDsl.g:1121:1: ruleOperateur returns [Enumerator current=null] : ( (enumLiteral_0= 'toutes' ) | (enumLiteral_1= 'au_moins_une' ) ) ;
    public final Enumerator ruleOperateur() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;


        	enterRule();

        try {
            // InternalPhishGuardDsl.g:1127:2: ( ( (enumLiteral_0= 'toutes' ) | (enumLiteral_1= 'au_moins_une' ) ) )
            // InternalPhishGuardDsl.g:1128:2: ( (enumLiteral_0= 'toutes' ) | (enumLiteral_1= 'au_moins_une' ) )
            {
            // InternalPhishGuardDsl.g:1128:2: ( (enumLiteral_0= 'toutes' ) | (enumLiteral_1= 'au_moins_une' ) )
            int alt12=2;
            int LA12_0 = input.LA(1);

            if ( (LA12_0==44) ) {
                alt12=1;
            }
            else if ( (LA12_0==45) ) {
                alt12=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 12, 0, input);

                throw nvae;
            }
            switch (alt12) {
                case 1 :
                    // InternalPhishGuardDsl.g:1129:3: (enumLiteral_0= 'toutes' )
                    {
                    // InternalPhishGuardDsl.g:1129:3: (enumLiteral_0= 'toutes' )
                    // InternalPhishGuardDsl.g:1130:4: enumLiteral_0= 'toutes'
                    {
                    enumLiteral_0=(Token)match(input,44,FOLLOW_2); 

                    				current = grammarAccess.getOperateurAccess().getETEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getOperateurAccess().getETEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalPhishGuardDsl.g:1137:3: (enumLiteral_1= 'au_moins_une' )
                    {
                    // InternalPhishGuardDsl.g:1137:3: (enumLiteral_1= 'au_moins_une' )
                    // InternalPhishGuardDsl.g:1138:4: enumLiteral_1= 'au_moins_une'
                    {
                    enumLiteral_1=(Token)match(input,45,FOLLOW_2); 

                    				current = grammarAccess.getOperateurAccess().getOUEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getOperateurAccess().getOUEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleOperateur"


    // $ANTLR start "ruleSeverite"
    // InternalPhishGuardDsl.g:1148:1: ruleSeverite returns [Enumerator current=null] : ( (enumLiteral_0= 'faible' ) | (enumLiteral_1= 'moyenne' ) | (enumLiteral_2= 'elevee' ) | (enumLiteral_3= 'critique' ) ) ;
    public final Enumerator ruleSeverite() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;


        	enterRule();

        try {
            // InternalPhishGuardDsl.g:1154:2: ( ( (enumLiteral_0= 'faible' ) | (enumLiteral_1= 'moyenne' ) | (enumLiteral_2= 'elevee' ) | (enumLiteral_3= 'critique' ) ) )
            // InternalPhishGuardDsl.g:1155:2: ( (enumLiteral_0= 'faible' ) | (enumLiteral_1= 'moyenne' ) | (enumLiteral_2= 'elevee' ) | (enumLiteral_3= 'critique' ) )
            {
            // InternalPhishGuardDsl.g:1155:2: ( (enumLiteral_0= 'faible' ) | (enumLiteral_1= 'moyenne' ) | (enumLiteral_2= 'elevee' ) | (enumLiteral_3= 'critique' ) )
            int alt13=4;
            switch ( input.LA(1) ) {
            case 46:
                {
                alt13=1;
                }
                break;
            case 47:
                {
                alt13=2;
                }
                break;
            case 48:
                {
                alt13=3;
                }
                break;
            case 49:
                {
                alt13=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 13, 0, input);

                throw nvae;
            }

            switch (alt13) {
                case 1 :
                    // InternalPhishGuardDsl.g:1156:3: (enumLiteral_0= 'faible' )
                    {
                    // InternalPhishGuardDsl.g:1156:3: (enumLiteral_0= 'faible' )
                    // InternalPhishGuardDsl.g:1157:4: enumLiteral_0= 'faible'
                    {
                    enumLiteral_0=(Token)match(input,46,FOLLOW_2); 

                    				current = grammarAccess.getSeveriteAccess().getFAIBLEEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getSeveriteAccess().getFAIBLEEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalPhishGuardDsl.g:1164:3: (enumLiteral_1= 'moyenne' )
                    {
                    // InternalPhishGuardDsl.g:1164:3: (enumLiteral_1= 'moyenne' )
                    // InternalPhishGuardDsl.g:1165:4: enumLiteral_1= 'moyenne'
                    {
                    enumLiteral_1=(Token)match(input,47,FOLLOW_2); 

                    				current = grammarAccess.getSeveriteAccess().getMOYENNEEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getSeveriteAccess().getMOYENNEEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalPhishGuardDsl.g:1172:3: (enumLiteral_2= 'elevee' )
                    {
                    // InternalPhishGuardDsl.g:1172:3: (enumLiteral_2= 'elevee' )
                    // InternalPhishGuardDsl.g:1173:4: enumLiteral_2= 'elevee'
                    {
                    enumLiteral_2=(Token)match(input,48,FOLLOW_2); 

                    				current = grammarAccess.getSeveriteAccess().getELEVEEEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getSeveriteAccess().getELEVEEEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;
                case 4 :
                    // InternalPhishGuardDsl.g:1180:3: (enumLiteral_3= 'critique' )
                    {
                    // InternalPhishGuardDsl.g:1180:3: (enumLiteral_3= 'critique' )
                    // InternalPhishGuardDsl.g:1181:4: enumLiteral_3= 'critique'
                    {
                    enumLiteral_3=(Token)match(input,49,FOLLOW_2); 

                    				current = grammarAccess.getSeveriteAccess().getCRITIQUEEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_3, grammarAccess.getSeveriteAccess().getCRITIQUEEnumLiteralDeclaration_3());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSeverite"


    // $ANTLR start "ruleAction"
    // InternalPhishGuardDsl.g:1191:1: ruleAction returns [Enumerator current=null] : ( (enumLiteral_0= 'journaliser' ) | (enumLiteral_1= 'alerter' ) | (enumLiteral_2= 'bloquer' ) ) ;
    public final Enumerator ruleAction() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;


        	enterRule();

        try {
            // InternalPhishGuardDsl.g:1197:2: ( ( (enumLiteral_0= 'journaliser' ) | (enumLiteral_1= 'alerter' ) | (enumLiteral_2= 'bloquer' ) ) )
            // InternalPhishGuardDsl.g:1198:2: ( (enumLiteral_0= 'journaliser' ) | (enumLiteral_1= 'alerter' ) | (enumLiteral_2= 'bloquer' ) )
            {
            // InternalPhishGuardDsl.g:1198:2: ( (enumLiteral_0= 'journaliser' ) | (enumLiteral_1= 'alerter' ) | (enumLiteral_2= 'bloquer' ) )
            int alt14=3;
            switch ( input.LA(1) ) {
            case 50:
                {
                alt14=1;
                }
                break;
            case 51:
                {
                alt14=2;
                }
                break;
            case 52:
                {
                alt14=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 14, 0, input);

                throw nvae;
            }

            switch (alt14) {
                case 1 :
                    // InternalPhishGuardDsl.g:1199:3: (enumLiteral_0= 'journaliser' )
                    {
                    // InternalPhishGuardDsl.g:1199:3: (enumLiteral_0= 'journaliser' )
                    // InternalPhishGuardDsl.g:1200:4: enumLiteral_0= 'journaliser'
                    {
                    enumLiteral_0=(Token)match(input,50,FOLLOW_2); 

                    				current = grammarAccess.getActionAccess().getJOURNALISEREnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getActionAccess().getJOURNALISEREnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalPhishGuardDsl.g:1207:3: (enumLiteral_1= 'alerter' )
                    {
                    // InternalPhishGuardDsl.g:1207:3: (enumLiteral_1= 'alerter' )
                    // InternalPhishGuardDsl.g:1208:4: enumLiteral_1= 'alerter'
                    {
                    enumLiteral_1=(Token)match(input,51,FOLLOW_2); 

                    				current = grammarAccess.getActionAccess().getALERTEREnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getActionAccess().getALERTEREnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalPhishGuardDsl.g:1215:3: (enumLiteral_2= 'bloquer' )
                    {
                    // InternalPhishGuardDsl.g:1215:3: (enumLiteral_2= 'bloquer' )
                    // InternalPhishGuardDsl.g:1216:4: enumLiteral_2= 'bloquer'
                    {
                    enumLiteral_2=(Token)match(input,52,FOLLOW_2); 

                    				current = grammarAccess.getActionAccess().getBLOQUEREnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getActionAccess().getBLOQUEREnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleAction"


    // $ANTLR start "ruleSourceListe"
    // InternalPhishGuardDsl.g:1226:1: ruleSourceListe returns [Enumerator current=null] : ( (enumLiteral_0= 'phishtank' ) | (enumLiteral_1= 'openphish' ) | (enumLiteral_2= 'urlhaus' ) | (enumLiteral_3= 'interne' ) ) ;
    public final Enumerator ruleSourceListe() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;


        	enterRule();

        try {
            // InternalPhishGuardDsl.g:1232:2: ( ( (enumLiteral_0= 'phishtank' ) | (enumLiteral_1= 'openphish' ) | (enumLiteral_2= 'urlhaus' ) | (enumLiteral_3= 'interne' ) ) )
            // InternalPhishGuardDsl.g:1233:2: ( (enumLiteral_0= 'phishtank' ) | (enumLiteral_1= 'openphish' ) | (enumLiteral_2= 'urlhaus' ) | (enumLiteral_3= 'interne' ) )
            {
            // InternalPhishGuardDsl.g:1233:2: ( (enumLiteral_0= 'phishtank' ) | (enumLiteral_1= 'openphish' ) | (enumLiteral_2= 'urlhaus' ) | (enumLiteral_3= 'interne' ) )
            int alt15=4;
            switch ( input.LA(1) ) {
            case 53:
                {
                alt15=1;
                }
                break;
            case 54:
                {
                alt15=2;
                }
                break;
            case 55:
                {
                alt15=3;
                }
                break;
            case 56:
                {
                alt15=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 15, 0, input);

                throw nvae;
            }

            switch (alt15) {
                case 1 :
                    // InternalPhishGuardDsl.g:1234:3: (enumLiteral_0= 'phishtank' )
                    {
                    // InternalPhishGuardDsl.g:1234:3: (enumLiteral_0= 'phishtank' )
                    // InternalPhishGuardDsl.g:1235:4: enumLiteral_0= 'phishtank'
                    {
                    enumLiteral_0=(Token)match(input,53,FOLLOW_2); 

                    				current = grammarAccess.getSourceListeAccess().getPHISHTANKEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getSourceListeAccess().getPHISHTANKEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalPhishGuardDsl.g:1242:3: (enumLiteral_1= 'openphish' )
                    {
                    // InternalPhishGuardDsl.g:1242:3: (enumLiteral_1= 'openphish' )
                    // InternalPhishGuardDsl.g:1243:4: enumLiteral_1= 'openphish'
                    {
                    enumLiteral_1=(Token)match(input,54,FOLLOW_2); 

                    				current = grammarAccess.getSourceListeAccess().getOPENPHISHEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getSourceListeAccess().getOPENPHISHEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalPhishGuardDsl.g:1250:3: (enumLiteral_2= 'urlhaus' )
                    {
                    // InternalPhishGuardDsl.g:1250:3: (enumLiteral_2= 'urlhaus' )
                    // InternalPhishGuardDsl.g:1251:4: enumLiteral_2= 'urlhaus'
                    {
                    enumLiteral_2=(Token)match(input,55,FOLLOW_2); 

                    				current = grammarAccess.getSourceListeAccess().getURLHAUSEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getSourceListeAccess().getURLHAUSEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;
                case 4 :
                    // InternalPhishGuardDsl.g:1258:3: (enumLiteral_3= 'interne' )
                    {
                    // InternalPhishGuardDsl.g:1258:3: (enumLiteral_3= 'interne' )
                    // InternalPhishGuardDsl.g:1259:4: enumLiteral_3= 'interne'
                    {
                    enumLiteral_3=(Token)match(input,56,FOLLOW_2); 

                    				current = grammarAccess.getSourceListeAccess().getINTERNEEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_3, grammarAccess.getSourceListeAccess().getINTERNEEnumLiteralDeclaration_3());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSourceListe"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000001000L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000000000002000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000000004000L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000008000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000001120000L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000001130000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000000040040L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000000000040000L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000000000000040L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000000000080002L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000000000200000L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000000000400000L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000000880000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000002001000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x000000000C000000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000000008000000L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x0000300000000000L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x00000DF500000000L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x00000DF500010000L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x0000000010000000L});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x0000000020000000L});
    public static final BitSet FOLLOW_26 = new BitSet(new long[]{0x0000000040000000L});
    public static final BitSet FOLLOW_27 = new BitSet(new long[]{0x0003C00000000000L});
    public static final BitSet FOLLOW_28 = new BitSet(new long[]{0x0000000080000000L});
    public static final BitSet FOLLOW_29 = new BitSet(new long[]{0x001C000000000000L});
    public static final BitSet FOLLOW_30 = new BitSet(new long[]{0x0000000000010000L});
    public static final BitSet FOLLOW_31 = new BitSet(new long[]{0x0000000200000002L});
    public static final BitSet FOLLOW_32 = new BitSet(new long[]{0x0000000800000000L});
    public static final BitSet FOLLOW_33 = new BitSet(new long[]{0x0000020000000000L});
    public static final BitSet FOLLOW_34 = new BitSet(new long[]{0x01E0000000000000L});

}