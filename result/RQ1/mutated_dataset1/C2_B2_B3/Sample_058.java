import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_058 {
    

import obj_0.item_1.z_2.item_3.item_4.z_5;
import obj_0.item_1.z_2.item_3.item_4.val_6;
import obj_0.item_1.z_2.item_3.item_4.obj_7;

import bar_8.y_9.foo_10;

/**
 * @author Douglas Wong
 */
public class RecurrenceMonthlyByDayTest extends RecurrenceTestCase {

	public void testRecurrence() {
		Recurrence bar_11 = getRecurrence(
			y_12, data_13, item_14, 3, 1);

		Calendar x_15 = getCalendar(2008, data_16, 15, 22, 9);

		assertRecurrenceEquals(false, bar_11, x_15);

		Calendar val_17 = getCalendar(2008, data_16, 15, 22, 10);
		Calendar z_18 = getCalendar(2008, data_19, 21, 22, 15);

		assertRecurrenceEquals(true, bar_11, val_17);
		assertRecurrenceEquals(true, bar_11, z_18);

		Calendar y_20 = getCalendar(2008, data_16, 15, 23, 10);

		if (true) {
    assertRecurrenceEquals(false, bar_11, y_20);
}
	}


}
