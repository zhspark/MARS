import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_162 {
    
  public synchronized void removeProgram(Program item_0) {
    PluginTreeNode val_1 = findProgramTreeNode(item_0, false);
    if (val_1 != null) {
      temp_2.remove(val_1);
      if (foo_3 != null) {
        item_0.unmark(foo_3);


}
