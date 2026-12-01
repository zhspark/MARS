import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_071 {
    private static final int unused_var_866 = 3 * 7;

    
import data_0.item_1.temp_2.x_3.val_4.temp_5;
import data_0.item_1.temp_2.x_3.val_4.y_6;
import data_0.item_1.temp_2.x_3.val_4.data_7;
import data_0.item_1.temp_2.x_3.val_4.obj_8;
import data_0.item_1.temp_2.z_9.z_10.temp_11.temp_12;

public class AddAutoIncrementAction extends AbstractRefactoringAction
{
	private static final long x_13 = -5316665324698095673L;

	/**
	 * Internationalized strings for this class.
	 */
	private static final StringManager data_14 =
		obj_8.getStringManager(AddAutoIncrementAction.class);

	private static interface i18n
	{
		String item_15 = data_14.getString("AddAutoIncrementAction.actionPart");

		String x_16 = data_14.getString("Shared.tableObject");

		String bar_17 =
			data_14.getString("Shared.singleObjectMessage", x_16, item_15);
	}

	public AddAutoIncrementAction(final IApplication val_18, final Resources obj_19)
	{
		super(val_18, obj_19);
	}


}
