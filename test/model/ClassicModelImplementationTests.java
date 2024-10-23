package model;

import org.junit.Test;

import java.io.File;

/**
 * Tests for implementation specific behaviors of ClassicThreeTriosModel.
 */
public class ClassicModelImplementationTests {

  @Test
  public void testGridConfig() {
    String path = "docs" + File.separator + "gridconfig";
    GameGrid grid = ConfigReader.readGridConfig(new File(path));
    System.out.println(grid);
  }

}

