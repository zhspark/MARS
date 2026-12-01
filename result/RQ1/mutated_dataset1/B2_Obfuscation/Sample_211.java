import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_211 {
    
private final int jjMoveStringLiteralDfa18_0(long temp_0, long val_1, long val_2, long z_3)
{
   if (((val_1 &= temp_0) | (z_3 &= val_2)) == 0L)
      return jjStartNfa_0(16, 0L, temp_0, val_2); 
   try { item_4 = y_5.readChar(); }
   catch(java.io.IOException item_6) {
      jjStopStringLiteralDfa_0(17, 0L, val_1, z_3);


}
