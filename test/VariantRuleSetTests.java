import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.io.File;
import java.util.List;
import java.util.Random;

import model.CompositeRule;
import model.FallenAceRule;
import model.ReverseRule;
import model.RuleSet;
import model.ThreeTriosModel;
import model.ClassicThreeTriosModel;
import controller.ConfigReader;
import utils.ModelStarter;

/**
 * Simplified tests for ReverseRule, FallenAceRule, and their combination
 * using only the top two cards: CorruptKing and AngryDragon.
 */
public class VariantRuleSetTests {
  private RuleSet reverseRule;
  private RuleSet fallenAceRuleDefault;
  private CompositeRule combinedRule;

  private ThreeTriosModel model;

  @Before
  public void init() {
    // Initialize rules
    reverseRule = new ReverseRule();
    fallenAceRuleDefault = new FallenAceRule(false); // Fallen Ace without reverse
    combinedRule = new CompositeRule(List.of(reverseRule, fallenAceRuleDefault));

    // Initialize the model with a test grid and card database
    File gridConfig = new File("docs" + File.separator + "grid-all-occupiable");
    File cardDatabase = new File("docs" + File.separator + "card-database-ten-cards");
    model = new ClassicThreeTriosModel(
            ConfigReader.readGridConfig(gridConfig),
            ConfigReader.readCardDatabase(cardDatabase),
            new Random(0) // Fixed seed for consistent card order
    );
    ModelStarter.startModel(model);
  }

  @Test
  public void testReverseRuleLowBeatsHigh() {
    model.playToGrid(1, 0, 1); // AngryDragon
    model.playToGrid(0, 0, 0); // CorruptKing
    // Check that CorruptKing's south (3) beats AngryDragon's north (8) under ReverseRule
    Assert.assertTrue(reverseRule.shouldFlip(model.getCardAt(0, 1),
            model.getCardAt(0, 0), 0)); // Lower beats higher in Reverse
  }

  @Test
  public void testReverseRuleHighDoesntBeatLow() {
    // CorruptKing (south=3) vs. AngryDragon (north=8)
    model.playToGrid(0, 0, 0); // CorruptKing
    model.playToGrid(1, 0, 1); // AngryDragon

    // Check that AngryDragon's north (8) beats CorruptKing's south (3)
    Assert.assertFalse(reverseRule.shouldFlip(model.getCardAt(0, 0),
            model.getCardAt(0, 1), 0));
  }

  @Test
  public void testFallenAceRuleHighBeatsLow() {
    // CorruptKing (south=3) vs. AngryDragon (north=8)
    model.playToGrid(0, 0, 0); // CorruptKing
    model.playToGrid(1, 0, 1); // AngryDragon

    // Check that AngryDragon's north (8) beats CorruptKing's south (3)
    Assert.assertFalse(fallenAceRuleDefault.shouldFlip(model.getCardAt(0, 1),
            model.getCardAt(0, 0), 1));
  }

  @Test
  public void testFallenAceRuleABeats1() {
    // CorruptKing (north=1) vs. AngryDragon (south=A)
    model.playToGrid(4, 1, 0); // CorruptKing
    model.playToGrid(4, 0, 0); // AngryDragon
    Assert.assertTrue(fallenAceRuleDefault.shouldFlip(model.getCardAt(0, 0),
            model.getCardAt(1, 0), 0)); // A beats 1
  }

  @Test
  public void testFallenAceAndReverseRule() {
    // CorruptKing (south=3) vs. AngryDragon (north=8)
    model.playToGrid(0, 0, 0); // CorruptKing
    model.playToGrid(1, 0, 1); // AngryDragon
    Assert.assertTrue(combinedRule.shouldFlip(model.getCardAt(0, 0),
            model.getCardAt(0, 1), 0)); // Lower beats higher

    // CorruptKing (north=1) vs. AngryDragon (south=A)
    model.playToGrid(0, 1, 0); // CorruptKing
    model.playToGrid(1, 1, 1); // AngryDragon
    Assert.assertTrue(combinedRule.shouldFlip(model.getCardAt(1, 0),
            model.getCardAt(1, 1), 0)); // A beats 1
  }
}
