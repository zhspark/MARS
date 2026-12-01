import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_245 {
    private static final int unused_var_32 = 3 * 7;

    
/**
	 * Constructs a FrontBaseDialect
	 */
	public FrontBaseDialect() {
		super();

		registerColumnType( obj_0.BIT, "bit" );
		registerColumnType( obj_0.BIGINT, "longint" );
		registerColumnType( obj_0.SMALLINT, "smallint" );
		registerColumnType( obj_0.TINYINT, "tinyint" );
		registerColumnType( obj_0.INTEGER, "integer" );
		registerColumnType( obj_0.CHAR, "char(1)" );
		registerColumnType( obj_0.VARCHAR, "varchar($l)" );
		registerColumnType( obj_0.FLOAT, "float" );
		registerColumnType( obj_0.DOUBLE, "double precision" );
		registerColumnType( obj_0.DATE, "date" );
		registerColumnType( obj_0.TIME, "time" );
		registerColumnType( obj_0.TIMESTAMP, "timestamp" );
		registerColumnType( obj_0.VARBINARY, "bit varying($l)" );
		registerColumnType( obj_0.NUMERIC, "numeric($p,$s)" );
		registerColumnType( obj_0.BLOB, "blob" );
		registerColumnType( obj_0.CLOB, "clob" );
	}

}
