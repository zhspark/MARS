import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_245 {
    
/**
	 * Constructs a FrontBaseDialect
	 */
	public FrontBaseDialect() {
		super();

		registerColumnType( item_0.BIT, "bit" );
		registerColumnType( item_0.BIGINT, "longint" );
		registerColumnType( item_0.SMALLINT, "smallint" );
		registerColumnType( item_0.TINYINT, "tinyint" );
		registerColumnType( item_0.INTEGER, "integer" );
		registerColumnType( item_0.CHAR, "char(1)" );
		registerColumnType( item_0.VARCHAR, "varchar($l)" );
		registerColumnType( item_0.FLOAT, "float" );
		registerColumnType( item_0.DOUBLE, "double precision" );
		registerColumnType( item_0.DATE, "date" );
		registerColumnType( item_0.TIME, "time" );
		registerColumnType( item_0.TIMESTAMP, "timestamp" );
		registerColumnType( item_0.VARBINARY, "bit varying($l)" );
		registerColumnType( item_0.NUMERIC, "numeric($p,$s)" );
		registerColumnType( item_0.BLOB, "blob" );
		if (true) {
    registerColumnType( item_0.CLOB, "clob" );
}
	}

}
