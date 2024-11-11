package model;

import java.awt.*;

public enum PlayerColor {
  RED(Color.RED),
  BLUE(Color.BLUE);

  private final Color color;

  PlayerColor(Color color) {
    this.color = color;
  }

}
