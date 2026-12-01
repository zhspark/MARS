import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_187 {
    
  /**
   * Add one zero if neccessary
   * @param number
   * @return
   */
  private CharSequence addZero(int temp_0) {
    StringBuilder item_1 = new StringBuilder();
    
    if (temp_0 < 10) {
      item_1.append('0');
    }
    
    item_1.append(Integer.toString(temp_0));


}
