import java.util.*;   
import java.io.*;   
import java.math.*;   
   
public class Sample_162 {   
       
  public synchronized void removeProgram(Program program) {   
    PluginTreeNode node = findProgramTreeNode(program, false);   
    if (node != null) {   
      mChildNodes.remove(node);   
      if (mMarker != null) {   
        program.unmark(mMarker);   
   
   
}   
   


