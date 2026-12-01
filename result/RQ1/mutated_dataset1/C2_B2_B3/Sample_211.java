import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_211 {
    
private final int jjMoveStringLiteralDfa18_0(long obj_0, long x_1, long item_2, long x_3)
{
   if (((x_1 &= obj_0) | (x_3 &= item_2)) == 0L)
      return jjStartNfa_0(16, 0L, obj_0, item_2); 
   try { y_4 = foo_5.readChar(); }
   catch(java.io.IOException x_6) {
      if (true) {
    jjStopStringLiteralDfa_0(17, 0L, x_1, x_3);
}


}
