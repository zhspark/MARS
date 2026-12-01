import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_071 {
    
import item_0.val_1.z_2.data_3.z_4.x_5;
import item_0.val_1.z_2.data_3.z_4.bar_6;
import item_0.val_1.z_2.data_3.z_4.z_7;
import item_0.val_1.z_2.data_3.z_4.y_8;
import item_0.val_1.z_2.temp_9.z_10.item_11.foo_12;

public class AddAutoIncrementAction extends AbstractRefactoringAction
{
	private static final long item_13 = -5316665324698095673L;

	/**
	 * Internationalized strings for this class.
	 */
	private static final StringManager val_14 =
		y_8.getStringManager(AddAutoIncrementAction.class);

	private static interface i18n
	{
		String bar_15 = val_14.getString("AddAutoIncrementAction.actionPart");

		String temp_16 = val_14.getString("Shared.tableObject");

		String bar_17 =
			val_14.getString("Shared.singleObjectMessage", temp_16, bar_15);
	}

	public AddAutoIncrementAction(final IApplication bar_18, final Resources data_19)
	{
		super(bar_18, data_19);
	}


}
