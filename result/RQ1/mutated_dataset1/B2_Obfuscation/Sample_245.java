import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_245 {
    
/**
	 * Constructs a FrontBaseDialect
	 */
	public FrontBaseDialect() {
		super();

		registerColumnType( val_0.BIT, "bit" );
		registerColumnType( val_0.BIGINT, "longint" );
		registerColumnType( val_0.SMALLINT, "smallint" );
		registerColumnType( val_0.TINYINT, "tinyint" );
		registerColumnType( val_0.INTEGER, "integer" );
		registerColumnType( val_0.CHAR, "char(1)" );
		registerColumnType( val_0.VARCHAR, "varchar($l)" );
		registerColumnType( val_0.FLOAT, "float" );
		registerColumnType( val_0.DOUBLE, "double precision" );
		registerColumnType( val_0.DATE, "date" );
		registerColumnType( val_0.TIME, "time" );
		registerColumnType( val_0.TIMESTAMP, "timestamp" );
		registerColumnType( val_0.VARBINARY, "bit varying($l)" );
		registerColumnType( val_0.NUMERIC, "numeric($p,$s)" );
		registerColumnType( val_0.BLOB, "blob" );
		registerColumnType( val_0.CLOB, "clob" );
	}

}
