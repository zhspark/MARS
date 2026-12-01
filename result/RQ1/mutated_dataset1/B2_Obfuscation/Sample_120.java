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
	public PrimaryKeyInfo(String z_0, 
                   String temp_1,
                   String val_2,
                   String foo_3, 
                   short temp_4, 
                   String bar_5,
                   ISQLDatabaseMetaData foo_6)
	{
		super(z_0, temp_1, bar_5, x_7.PRIMARY_KEY, foo_6);
        data_8 = foo_3;
        val_9 = val_2;
        bar_10 = temp_4;
	}

    /**
     * @param columnName The columnName to set.
     */
    public void setColumnName(String data_8) {
        this.columnName = data_8;
    }

    /**
     * @return Returns the columnName.
     */
    public String getColumnName() {
        return data_8;
    }

    /**
     * @param keySequence The keySequence to set.
     */
    public void setKeySequence(short bar_10) {
        this.keySequence = bar_10;
    }


}
