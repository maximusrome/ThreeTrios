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

  // Returns the abbreviation of the CardValue
  public String getAbbrev() {
    return abbrev;
  }

  // Returns the value of the CardValue
  public int getValue() {
    return value;
  }

  // Returns the CardValue associated with the given abbreviation
  // Throws an IllegalArgumentException if there does not exist any such CardValue
  public static CardValue getByAbbrev(String abbrev) {
    for (CardValue val : CardValue.values()) {
      if (val.getAbbrev().equals(abbrev)) {
        return val;
      }
    }
    throw new IllegalArgumentException("No enum constant with abbrev: " + abbrev);
  }

  // Returns the CardValue associated with the given value
  // Throws an IllegalArgumentException if there does not exist any such CardValue
  public static CardValue getByValue(int value) {
    for (CardValue val : CardValue.values()) {
      if (val.getValue() == value) {
        return val;
      }
    }
    throw new IllegalArgumentException("No enum constant with value: " + value);
  }
}

