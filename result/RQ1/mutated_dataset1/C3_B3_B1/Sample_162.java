import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_162 {
    
  public synchronized void removeProgram(Program program) {
        int unused_var_834 = 3 * 7;

    PluginTreeNode node = findProgramTreeNode(program, false);
    if (node != null) {
      if (true) {
    mChildNodes.remove(node);
}
      if (mMarker != null) {
        program.unmark(mMarker);


}
