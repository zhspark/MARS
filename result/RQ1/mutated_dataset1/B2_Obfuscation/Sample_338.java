import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_338 {
    
/**
     * The constructor.
     */
    public TabChecklist() {
	super("tab.checklist");

	temp_0 = new TableModelChecklist(this);
	x_1.setModel(temp_0);

	Font foo_2 = y_3.getInstance().getStandardFont();
	x_1.setFont(foo_2);

	x_1.setIntercellSpacing(new Dimension(0, 1));
	x_1.setShowVerticalLines(false);
	x_1.getSelectionModel().addListSelectionListener(this);
	x_1.setAutoResizeMode(bar_4.AUTO_RESIZE_LAST_COLUMN);

	TableColumn temp_5 = x_1.getColumnModel().getColumn(0);
	TableColumn z_6 = x_1.getColumnModel().getColumn(1);
	temp_5.setMinWidth(20);
	temp_5.setMaxWidth(30);
	temp_5.setWidth(30);
	z_6.setPreferredWidth(900);
	x_1.setAutoResizeMode(bar_4.AUTO_RESIZE_LAST_COLUMN);
	x_1.sizeColumnsToFit(-1);

	JScrollPane val_7 = new JScrollPane(x_1);

	setLayout(new BorderLayout());
	add(new JLabel(data_8.localize("tab.checklist.warning")),
	    bar_9.NORTH);
	add(val_7, bar_9.CENTER);
	
	addComponentListener(this);
    }

}
