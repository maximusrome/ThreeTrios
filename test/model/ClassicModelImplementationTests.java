package model;

import org.junit.Assert;
import org.junit.Test;

/**
 * Tests for implementation specific behaviors of ClassicThreeTriosModel.
 */
public class ClassicModelImplementationTests {

  @Test(expected = IllegalArgumentException.class)
  public void nullNameCardConstruction() {
    new GameCard(null, CardValue.ONE, CardValue.FOUR, CardValue.FIVE, CardValue.SIX);
  }

  @Test(expected = IllegalArgumentException.class)
  public void nullValueCardConstruction() {
    new GameCard("SkyWhale", CardValue.TEN, CardValue.EIGHT, null, CardValue.ONE);
  }

  @Test
  public void validCardConstruction() {
    String cardString;
    cardString = new GameCard("SkyWhale",
            CardValue.EIGHT, CardValue.TEN,
            CardValue.ONE, CardValue.THREE).toString();
    Assert.assertEquals("SkyWhale 8 A 1 3", cardString);
  }

  //TODO: Test readGridConfig

  //TODO: Test readCardDatabase

  //TODO: Test all GameGrid behaviors

  //TODO: Test all HumanPlayer behaviors

}

