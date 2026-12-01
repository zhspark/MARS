import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_058 {
    

import val_0.x_1.obj_2.obj_3.foo_4.x_5;
import val_0.x_1.obj_2.obj_3.foo_4.foo_6;
import val_0.x_1.obj_2.obj_3.foo_4.temp_7;

import obj_8.obj_9.z_10;

/**
 * @author Douglas Wong
 */
public class RecurrenceMonthlyByDayTest extends RecurrenceTestCase {

	public void testRecurrence() {
		Recurrence val_11 = getRecurrence(
			foo_12, item_13, temp_14, 3, 1);

		Calendar x_15 = getCalendar(2008, z_16, 15, 22, 9);

		assertRecurrenceEquals(false, val_11, x_15);

		Calendar val_17 = getCalendar(2008, z_16, 15, 22, 10);
		Calendar item_18 = getCalendar(2008, val_19, 21, 22, 15);

		assertRecurrenceEquals(true, val_11, val_17);
		assertRecurrenceEquals(true, val_11, item_18);

		Calendar obj_20 = getCalendar(2008, z_16, 15, 23, 10);

		assertRecurrenceEquals(false, val_11, obj_20);
	}


}
