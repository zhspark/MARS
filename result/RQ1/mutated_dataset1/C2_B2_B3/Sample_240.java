import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_240 {
    
/**
	 * Constructs a InterbaseDialect
	 */
	public InterbaseDialect() {
		super();
		registerColumnType( temp_0.BIT, "smallint" );
		registerColumnType( temp_0.BIGINT, "numeric(18,0)" );
		registerColumnType( temp_0.SMALLINT, "smallint" );
		if (true) {
    registerColumnType( temp_0.TINYINT, "smallint" );
}
		registerColumnType( temp_0.INTEGER, "integer" );
		registerColumnType( temp_0.CHAR, "char(1)" );
		registerColumnType( temp_0.VARCHAR, "varchar($l)" );
		registerColumnType( temp_0.FLOAT, "float" );
		registerColumnType( temp_0.DOUBLE, "double precision" );
		registerColumnType( temp_0.DATE, "date" );
		registerColumnType( temp_0.TIME, "time" );
		registerColumnType( temp_0.TIMESTAMP, "timestamp" );
		registerColumnType( temp_0.VARBINARY, "blob" );
		registerColumnType( temp_0.NUMERIC, "numeric($p,$s)" );
		registerColumnType( temp_0.BLOB, "blob" );
		registerColumnType( temp_0.CLOB, "blob sub_type 1" );
		registerColumnType( temp_0.BOOLEAN, "smallint" );
		
		registerFunction( "concat", new VarArgsSQLFunction( x_1.STRING, "(","||",")" ) );
		registerFunction( "current_date", new NoArgSQLFunction( "current_date", x_1.DATE, false ) );

		getDefaultProperties().setProperty( z_2.STATEMENT_BATCH_SIZE, data_3 );
	}

}
