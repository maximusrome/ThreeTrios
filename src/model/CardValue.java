package model;

/**
 * Representation of the different values associated with cards in the game of Three Trios.
 */
public enum CardValue {
  ONE("1", 1),
  TWO("2", 2),
  THREE("3", 3),
  FOUR("4", 4),
  FIVE("5", 5),
  SIX("6", 6),
  SEVEN("7", 7),
  EIGHT("8", 8),
  NINE("9", 9),
  TEN("A", 10);

  private final String abbrev;
  private final int value;

  CardValue(String abbrev, int value) {
    this.abbrev = abbrev;
    this.value = value;
  }

  /**
   * Returns the abbreviation of the CardValue.
   *
   * @return the abbreviation as a String
   */
  public String getAbbrev() {
    return abbrev;
  }

  /**
   * Returns the value of the CardValue.
   *
   * @return the integer value associated with the CardValue
   */
  public int getValue() {
    return value;
  }

  /**
   * Returns the CardValue associated with the given abbreviation.
   *
   * @param abbrev the abbreviation of the CardValue to retrieve
   * @return the CardValue with the specified abbreviation
   * @throws IllegalArgumentException if no CardValue exists with the given abbreviation
   */
  public static CardValue getByAbbrev(String abbrev) {
    for (CardValue val : CardValue.values()) {
      if (val.getAbbrev().equals(abbrev)) {
        return val;
      }
    }
    throw new IllegalArgumentException("No enum constant with abbrev: " + abbrev);
  }

  /**
   * Returns the CardValue associated with the given integer value.
   *
   * @param value the integer value of the CardValue to retrieve
   * @return the CardValue with the specified integer value
   * @throws IllegalArgumentException if no CardValue exists with the given integer value
   */
  public static CardValue getByValue(int value) {
    for (CardValue val : CardValue.values()) {
      if (val.getValue() == value) {
        return val;
      }
    }
    throw new IllegalArgumentException("No enum constant with value: " + value);
  }
}

