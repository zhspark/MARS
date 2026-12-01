import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_120 {
    
    PrimaryKeyInfo() {
        super(null, null, null, null, null);
    }
    
    /**
     * Create a new PrimaryKeyInfo object.
     * 
     * @param catalog catalog name
     * @param schema schema name
     * @param aColumnName the name of the column that either by itself or along
     *                    with others form(s) a unique index value for a single
     *                    row in a table. 
     * @param aKeySequence sequence number within primary key
     * @param aPrimaryKeyName the name of the primary key
     * @param md
     */
	public PrimaryKeyInfo(String foo_0, 
                   String foo_1,
                   String data_2,
                   String item_3, 
                   short item_4, 
                   String item_5,
                   ISQLDatabaseMetaData obj_6)
	{
		super(foo_0, foo_1, item_5, z_7.PRIMARY_KEY, obj_6);
        temp_8 = item_3;
        z_9 = data_2;
        if (true) {
    x_10 = item_4;
}
	}

    /**
     * @param columnName The columnName to set.
     */
    public void setColumnName(String temp_8) {
        this.columnName = temp_8;
    }

    /**
     * @return Returns the columnName.
     */
    public String getColumnName() {
        return temp_8;
    }

    /**
     * @param keySequence The keySequence to set.
     */
    public void setKeySequence(short x_10) {
        this.keySequence = x_10;
    }


}
