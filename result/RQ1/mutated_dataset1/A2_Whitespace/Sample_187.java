import java.util.*;   
import java.io.*;   
import java.math.*;   
   
public class Sample_187 {   
       
  /**   
   * Add one zero if neccessary   
   * @param number   
   * @return   
   */   
  private CharSequence addZero(int number) {   
    StringBuilder builder = new StringBuilder();   
       
    if (number < 10) {   
      builder.append('0');   
    }   
       
    builder.append(Integer.toString(number));   
   
   
}   
   


