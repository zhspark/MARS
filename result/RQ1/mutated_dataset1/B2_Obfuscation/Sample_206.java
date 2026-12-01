import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_206 {
    
private static final boolean jjCanMove_1(int x_0, int data_1, int item_2, long obj_3, long data_4)
{
   switch(x_0)
   {
      case 0:
         return ((y_5[item_2] & data_4) != 0L);
      default : 
         if ((x_6[data_1] & obj_3) != 0L)
            return true;
         return false;


}
