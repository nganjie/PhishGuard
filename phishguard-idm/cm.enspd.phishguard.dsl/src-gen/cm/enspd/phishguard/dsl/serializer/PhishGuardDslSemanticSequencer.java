/*
 * Généré par Xtext 2.31.0
 */
package cm.enspd.phishguard.dsl.serializer;

import cm.enspd.phishguard.AdresseIP;
import cm.enspd.phishguard.AgeDomaine;
import cm.enspd.phishguard.ExtensionSuspecte;
import cm.enspd.phishguard.ImitationMarque;
import cm.enspd.phishguard.ListeMots;
import cm.enspd.phishguard.ListeNoire;
import cm.enspd.phishguard.LongueurUrl;
import cm.enspd.phishguard.Marque;
import cm.enspd.phishguard.MotsDansUrl;
import cm.enspd.phishguard.PhishguardPackage;
import cm.enspd.phishguard.PolitiqueDetection;
import cm.enspd.phishguard.Raccourcisseur;
import cm.enspd.phishguard.Regle;
import cm.enspd.phishguard.SansHttps;
import cm.enspd.phishguard.dsl.services.PhishGuardDslGrammarAccess;
import com.google.inject.Inject;
import java.util.Set;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.xtext.Action;
import org.eclipse.xtext.Parameter;
import org.eclipse.xtext.ParserRule;
import org.eclipse.xtext.serializer.ISerializationContext;
import org.eclipse.xtext.serializer.acceptor.SequenceFeeder;
import org.eclipse.xtext.serializer.sequencer.AbstractDelegatingSemanticSequencer;
import org.eclipse.xtext.serializer.sequencer.ITransientValueService.ValueTransient;

@SuppressWarnings("all")
public class PhishGuardDslSemanticSequencer extends AbstractDelegatingSemanticSequencer {

	@Inject
	private PhishGuardDslGrammarAccess grammarAccess;
	
	@Override
	public void sequence(ISerializationContext context, EObject semanticObject) {
		EPackage epackage = semanticObject.eClass().getEPackage();
		ParserRule rule = context.getParserRule();
		Action action = context.getAssignedAction();
		Set<Parameter> parameters = context.getEnabledBooleanParameters();
		if (epackage == PhishguardPackage.eINSTANCE)
			switch (semanticObject.eClass().getClassifierID()) {
			case PhishguardPackage.ADRESSE_IP:
				sequence_AdresseIP(context, (AdresseIP) semanticObject); 
				return; 
			case PhishguardPackage.AGE_DOMAINE:
				sequence_AgeDomaine(context, (AgeDomaine) semanticObject); 
				return; 
			case PhishguardPackage.EXTENSION_SUSPECTE:
				sequence_ExtensionSuspecte(context, (ExtensionSuspecte) semanticObject); 
				return; 
			case PhishguardPackage.IMITATION_MARQUE:
				sequence_ImitationMarque(context, (ImitationMarque) semanticObject); 
				return; 
			case PhishguardPackage.LISTE_MOTS:
				sequence_ListeMots(context, (ListeMots) semanticObject); 
				return; 
			case PhishguardPackage.LISTE_NOIRE:
				sequence_ListeNoire(context, (ListeNoire) semanticObject); 
				return; 
			case PhishguardPackage.LONGUEUR_URL:
				sequence_LongueurUrl(context, (LongueurUrl) semanticObject); 
				return; 
			case PhishguardPackage.MARQUE:
				sequence_Marque(context, (Marque) semanticObject); 
				return; 
			case PhishguardPackage.MOTS_DANS_URL:
				sequence_MotsDansUrl(context, (MotsDansUrl) semanticObject); 
				return; 
			case PhishguardPackage.POLITIQUE_DETECTION:
				sequence_PolitiqueDetection(context, (PolitiqueDetection) semanticObject); 
				return; 
			case PhishguardPackage.RACCOURCISSEUR:
				sequence_Raccourcisseur(context, (Raccourcisseur) semanticObject); 
				return; 
			case PhishguardPackage.REGLE:
				sequence_Regle(context, (Regle) semanticObject); 
				return; 
			case PhishguardPackage.SANS_HTTPS:
				sequence_SansHttps(context, (SansHttps) semanticObject); 
				return; 
			}
		if (errorAcceptor != null)
			errorAcceptor.accept(diagnosticProvider.createInvalidContextOrTypeDiagnostic(semanticObject, context));
	}
	
	/**
	 * <pre>
	 * Contexts:
	 *     Condition returns AdresseIP
	 *     AdresseIP returns AdresseIP
	 *
	 * Constraint:
	 *     {AdresseIP}
	 * </pre>
	 */
	protected void sequence_AdresseIP(ISerializationContext context, AdresseIP semanticObject) {
		genericSequencer.createSequence(context, semanticObject);
	}
	
	
	/**
	 * <pre>
	 * Contexts:
	 *     Condition returns AgeDomaine
	 *     AgeDomaine returns AgeDomaine
	 *
	 * Constraint:
	 *     joursMax=INT
	 * </pre>
	 */
	protected void sequence_AgeDomaine(ISerializationContext context, AgeDomaine semanticObject) {
		if (errorAcceptor != null) {
			if (transientValues.isValueTransient(semanticObject, PhishguardPackage.Literals.AGE_DOMAINE__JOURS_MAX) == ValueTransient.YES)
				errorAcceptor.accept(diagnosticProvider.createFeatureValueMissing(semanticObject, PhishguardPackage.Literals.AGE_DOMAINE__JOURS_MAX));
		}
		SequenceFeeder feeder = createSequencerFeeder(context, semanticObject);
		feeder.accept(grammarAccess.getAgeDomaineAccess().getJoursMaxINTTerminalRuleCall_1_0(), semanticObject.getJoursMax());
		feeder.finish();
	}
	
	
	/**
	 * <pre>
	 * Contexts:
	 *     Condition returns ExtensionSuspecte
	 *     ExtensionSuspecte returns ExtensionSuspecte
	 *
	 * Constraint:
	 *     (extensions+=STRING extensions+=STRING*)
	 * </pre>
	 */
	protected void sequence_ExtensionSuspecte(ISerializationContext context, ExtensionSuspecte semanticObject) {
		genericSequencer.createSequence(context, semanticObject);
	}
	
	
	/**
	 * <pre>
	 * Contexts:
	 *     Condition returns ImitationMarque
	 *     ImitationMarque returns ImitationMarque
	 *
	 * Constraint:
	 *     (marque=[Marque|ID] distanceMax=INT?)
	 * </pre>
	 */
	protected void sequence_ImitationMarque(ISerializationContext context, ImitationMarque semanticObject) {
		genericSequencer.createSequence(context, semanticObject);
	}
	
	
	/**
	 * <pre>
	 * Contexts:
	 *     ListeMots returns ListeMots
	 *
	 * Constraint:
	 *     (name=ID mots+=STRING mots+=STRING*)
	 * </pre>
	 */
	protected void sequence_ListeMots(ISerializationContext context, ListeMots semanticObject) {
		genericSequencer.createSequence(context, semanticObject);
	}
	
	
	/**
	 * <pre>
	 * Contexts:
	 *     Condition returns ListeNoire
	 *     ListeNoire returns ListeNoire
	 *
	 * Constraint:
	 *     source=SourceListe
	 * </pre>
	 */
	protected void sequence_ListeNoire(ISerializationContext context, ListeNoire semanticObject) {
		if (errorAcceptor != null) {
			if (transientValues.isValueTransient(semanticObject, PhishguardPackage.Literals.LISTE_NOIRE__SOURCE) == ValueTransient.YES)
				errorAcceptor.accept(diagnosticProvider.createFeatureValueMissing(semanticObject, PhishguardPackage.Literals.LISTE_NOIRE__SOURCE));
		}
		SequenceFeeder feeder = createSequencerFeeder(context, semanticObject);
		feeder.accept(grammarAccess.getListeNoireAccess().getSourceSourceListeEnumRuleCall_1_0(), semanticObject.getSource());
		feeder.finish();
	}
	
	
	/**
	 * <pre>
	 * Contexts:
	 *     Condition returns LongueurUrl
	 *     LongueurUrl returns LongueurUrl
	 *
	 * Constraint:
	 *     max=INT
	 * </pre>
	 */
	protected void sequence_LongueurUrl(ISerializationContext context, LongueurUrl semanticObject) {
		if (errorAcceptor != null) {
			if (transientValues.isValueTransient(semanticObject, PhishguardPackage.Literals.LONGUEUR_URL__MAX) == ValueTransient.YES)
				errorAcceptor.accept(diagnosticProvider.createFeatureValueMissing(semanticObject, PhishguardPackage.Literals.LONGUEUR_URL__MAX));
		}
		SequenceFeeder feeder = createSequencerFeeder(context, semanticObject);
		feeder.accept(grammarAccess.getLongueurUrlAccess().getMaxINTTerminalRuleCall_2_0(), semanticObject.getMax());
		feeder.finish();
	}
	
	
	/**
	 * <pre>
	 * Contexts:
	 *     Marque returns Marque
	 *
	 * Constraint:
	 *     (name=ID libelle=STRING? domainesOfficiels+=STRING domainesOfficiels+=STRING*)
	 * </pre>
	 */
	protected void sequence_Marque(ISerializationContext context, Marque semanticObject) {
		genericSequencer.createSequence(context, semanticObject);
	}
	
	
	/**
	 * <pre>
	 * Contexts:
	 *     Condition returns MotsDansUrl
	 *     MotsDansUrl returns MotsDansUrl
	 *
	 * Constraint:
	 *     liste=[ListeMots|ID]
	 * </pre>
	 */
	protected void sequence_MotsDansUrl(ISerializationContext context, MotsDansUrl semanticObject) {
		if (errorAcceptor != null) {
			if (transientValues.isValueTransient(semanticObject, PhishguardPackage.Literals.MOTS_DANS_URL__LISTE) == ValueTransient.YES)
				errorAcceptor.accept(diagnosticProvider.createFeatureValueMissing(semanticObject, PhishguardPackage.Literals.MOTS_DANS_URL__LISTE));
		}
		SequenceFeeder feeder = createSequencerFeeder(context, semanticObject);
		feeder.accept(grammarAccess.getMotsDansUrlAccess().getListeListeMotsIDTerminalRuleCall_1_0_1(), semanticObject.eGet(PhishguardPackage.Literals.MOTS_DANS_URL__LISTE, false));
		feeder.finish();
	}
	
	
	/**
	 * <pre>
	 * Contexts:
	 *     PolitiqueDetection returns PolitiqueDetection
	 *
	 * Constraint:
	 *     (name=ID seuilSuspect=INT seuilDangereux=INT (marques+=Marque | listes+=ListeMots)* regles+=Regle+)
	 * </pre>
	 */
	protected void sequence_PolitiqueDetection(ISerializationContext context, PolitiqueDetection semanticObject) {
		genericSequencer.createSequence(context, semanticObject);
	}
	
	
	/**
	 * <pre>
	 * Contexts:
	 *     Condition returns Raccourcisseur
	 *     Raccourcisseur returns Raccourcisseur
	 *
	 * Constraint:
	 *     {Raccourcisseur}
	 * </pre>
	 */
	protected void sequence_Raccourcisseur(ISerializationContext context, Raccourcisseur semanticObject) {
		genericSequencer.createSequence(context, semanticObject);
	}
	
	
	/**
	 * <pre>
	 * Contexts:
	 *     Regle returns Regle
	 *
	 * Constraint:
	 *     (
	 *         name=ID 
	 *         desactivee?='desactivee'? 
	 *         description=STRING? 
	 *         operateur=Operateur 
	 *         conditions+=Condition+ 
	 *         score=INT 
	 *         severite=Severite 
	 *         action=Action
	 *     )
	 * </pre>
	 */
	protected void sequence_Regle(ISerializationContext context, Regle semanticObject) {
		genericSequencer.createSequence(context, semanticObject);
	}
	
	
	/**
	 * <pre>
	 * Contexts:
	 *     Condition returns SansHttps
	 *     SansHttps returns SansHttps
	 *
	 * Constraint:
	 *     {SansHttps}
	 * </pre>
	 */
	protected void sequence_SansHttps(ISerializationContext context, SansHttps semanticObject) {
		genericSequencer.createSequence(context, semanticObject);
	}
	
	
}
