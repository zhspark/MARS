import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_211 {
    
private final int jjMoveStringLiteralDfa18_0(long foo_0, long x_1, long item_2, long z_3)
{
   if (((x_1 &= foo_0) | (z_3 &= item_2)) == 0L)
      return jjStartNfa_0(16, 0L, foo_0, item_2); 
   try { y_4 = item_5.readChar(); }
   catch(java.io.IOException val_6) {
      jjStopStringLiteralDfa_0(17, 0L, x_1, z_3);


}
