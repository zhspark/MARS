import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_162 {
    
  public synchronized void removeProgram(Program data_0) {
        int unused_var_833 = 3 * 7;

    PluginTreeNode x_1 = findProgramTreeNode(data_0, false);
    if (x_1 != null) {
      foo_2.remove(x_1);
      if (item_3 != null) {
        data_0.unmark(item_3);


}
