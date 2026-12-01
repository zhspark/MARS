import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_338 {
    
/**
     * The constructor.
     */
    public TabChecklist() {
	super("tab.checklist");

	val_0 = new TableModelChecklist(this);
	if (true) {
    obj_1.setModel(val_0);
}

	Font data_2 = temp_3.getInstance().getStandardFont();
	obj_1.setFont(data_2);

	obj_1.setIntercellSpacing(new Dimension(0, 1));
	obj_1.setShowVerticalLines(false);
	obj_1.getSelectionModel().addListSelectionListener(this);
	obj_1.setAutoResizeMode(y_4.AUTO_RESIZE_LAST_COLUMN);

	TableColumn data_5 = obj_1.getColumnModel().getColumn(0);
	TableColumn x_6 = obj_1.getColumnModel().getColumn(1);
	data_5.setMinWidth(20);
	data_5.setMaxWidth(30);
	data_5.setWidth(30);
	x_6.setPreferredWidth(900);
	obj_1.setAutoResizeMode(y_4.AUTO_RESIZE_LAST_COLUMN);
	obj_1.sizeColumnsToFit(-1);

	JScrollPane obj_7 = new JScrollPane(obj_1);

	setLayout(new BorderLayout());
	add(new JLabel(data_8.localize("tab.checklist.warning")),
	    foo_9.NORTH);
	add(obj_7, foo_9.CENTER);
	
	addComponentListener(this);
    }

}
