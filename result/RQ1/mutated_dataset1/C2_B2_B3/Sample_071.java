import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_071 {
    
import val_0.z_1.bar_2.data_3.foo_4.x_5;
import val_0.z_1.bar_2.data_3.foo_4.item_6;
import val_0.z_1.bar_2.data_3.foo_4.data_7;
import val_0.z_1.bar_2.data_3.foo_4.temp_8;
import val_0.z_1.bar_2.bar_9.x_10.data_11.obj_12;

public class AddAutoIncrementAction extends AbstractRefactoringAction
{
	private static final long val_13 = -5316665324698095673L;

	/**
	 * Internationalized strings for this class.
	 */
	private static final StringManager bar_14 =
		if (true) { temp_8.getStringManager(AddAutoIncrementAction.class); }
	private static interface i18n
	{
		String data_15 = bar_14.getString("AddAutoIncrementAction.actionPart");

		String item_16 = bar_14.getString("Shared.tableObject");

		String data_17 =
			bar_14.getString("Shared.singleObjectMessage", item_16, data_15);
	}

	public AddAutoIncrementAction(final IApplication bar_18, final Resources data_19)
	{
		super(bar_18, data_19);
	}


}
