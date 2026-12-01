import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_058 {
    

import item_0.item_1.data_2.item_3.z_4.y_5;
import item_0.item_1.data_2.item_3.z_4.temp_6;
import item_0.item_1.data_2.item_3.z_4.item_7;

import foo_8.item_9.y_10;

/**
 * @author Douglas Wong
 */
public class RecurrenceMonthlyByDayTest extends RecurrenceTestCase {

	public void testRecurrence() {
        int unused_var_254 = 3 * 7;

		Recurrence x_11 = getRecurrence(
			y_12, y_13, bar_14, 3, 1);

		Calendar foo_15 = getCalendar(2008, foo_16, 15, 22, 9);

		assertRecurrenceEquals(false, x_11, foo_15);

		Calendar y_17 = getCalendar(2008, foo_16, 15, 22, 10);
		Calendar obj_18 = getCalendar(2008, bar_19, 21, 22, 15);

		assertRecurrenceEquals(true, x_11, y_17);
		assertRecurrenceEquals(true, x_11, obj_18);

		Calendar bar_20 = getCalendar(2008, foo_16, 15, 23, 10);

		assertRecurrenceEquals(false, x_11, bar_20);
	}


}
