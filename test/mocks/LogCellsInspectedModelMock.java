package mocks;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import model.CellType;
import model.ClassicThreeTriosModel;

/**
 * A mock ThreeTrios model that keeps a log (by printing to console) of all cells that were
 * inspected using the howManyFlips method
 */
public class LogCellsInspectedModelMock extends ClassicThreeTriosModel {

  public LogCellsInspectedModelMock(CellType[][] gridCells, List<String> cards) {
    super(gridCells, cards);
  }

  @Override
  public boolean isValidMove(int cardIdxInHand, int row, int col) {
    StringBuilder transcript = new StringBuilder();
    transcript.append("Cell inspected: " + row + " " + col);
    String directory = "docs" + File.separator + "strategy-transcript";
    try (FileWriter writer = new FileWriter(directory, true)) {
      writer.write(transcript + "\n");
    } catch (IOException e) {
      System.err.println("Failed to write transcript: " + e.getMessage());
    }
    if (row == 2 && col == 2) {
      return true;
    } else {
      return false;
    }
  }

}
