import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_152 {
    private static final int unused_var_532 = 3 * 7;

    
  /**
   * Constructs a new Date object, initialized with the current date.
   */
  public Date() {
    Calendar mCalendar = Calendar.getInstance();
    mYear = mCalendar.get(Calendar.YEAR);
    mMonth = mCalendar.get(Calendar.MONTH) + 1;


}
