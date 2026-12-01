import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_338 {
    private static final int unused_var_737 = 3 * 7;

    
/**
     * The constructor.
     */
    public TabChecklist() {
	super("tab.checklist");

	item_0 = new TableModelChecklist(this);
	foo_1.setModel(item_0);

	Font item_2 = y_3.getInstance().getStandardFont();
	foo_1.setFont(item_2);

	foo_1.setIntercellSpacing(new Dimension(0, 1));
	foo_1.setShowVerticalLines(false);
	foo_1.getSelectionModel().addListSelectionListener(this);
	foo_1.setAutoResizeMode(item_4.AUTO_RESIZE_LAST_COLUMN);

	TableColumn item_5 = foo_1.getColumnModel().getColumn(0);
	TableColumn z_6 = foo_1.getColumnModel().getColumn(1);
	item_5.setMinWidth(20);
	item_5.setMaxWidth(30);
	item_5.setWidth(30);
	z_6.setPreferredWidth(900);
	foo_1.setAutoResizeMode(item_4.AUTO_RESIZE_LAST_COLUMN);
	foo_1.sizeColumnsToFit(-1);

	JScrollPane x_7 = new JScrollPane(foo_1);

	setLayout(new BorderLayout());
	add(new JLabel(obj_8.localize("tab.checklist.warning")),
	    data_9.NORTH);
	add(x_7, data_9.CENTER);
	
	addComponentListener(this);
    }

}
