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
	public PrimaryKeyInfo(String val_0, 
                   String z_1,
                   String z_2,
                   String temp_3, 
                   short val_4, 
                   String data_5,
                   ISQLDatabaseMetaData val_6)
	{
		super(val_0, z_1, data_5, x_7.PRIMARY_KEY, val_6);
        temp_8 = temp_3;
        temp_9 = z_2;
        bar_10 = val_4;
	}

    /**
     * @param columnName The columnName to set.
     */
    public void setColumnName(String temp_8) {
        int unused_var_155 = 3 * 7;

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
    public void setKeySequence(short bar_10) {
        this.keySequence = bar_10;
    }


}
