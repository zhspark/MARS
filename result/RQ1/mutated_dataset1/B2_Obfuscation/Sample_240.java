import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_240 {
    
/**
	 * Constructs a InterbaseDialect
	 */
	public InterbaseDialect() {
		super();
		registerColumnType( y_0.BIT, "smallint" );
		registerColumnType( y_0.BIGINT, "numeric(18,0)" );
		registerColumnType( y_0.SMALLINT, "smallint" );
		registerColumnType( y_0.TINYINT, "smallint" );
		registerColumnType( y_0.INTEGER, "integer" );
		registerColumnType( y_0.CHAR, "char(1)" );
		registerColumnType( y_0.VARCHAR, "varchar($l)" );
		registerColumnType( y_0.FLOAT, "float" );
		registerColumnType( y_0.DOUBLE, "double precision" );
		registerColumnType( y_0.DATE, "date" );
		registerColumnType( y_0.TIME, "time" );
		registerColumnType( y_0.TIMESTAMP, "timestamp" );
		registerColumnType( y_0.VARBINARY, "blob" );
		registerColumnType( y_0.NUMERIC, "numeric($p,$s)" );
		registerColumnType( y_0.BLOB, "blob" );
		registerColumnType( y_0.CLOB, "blob sub_type 1" );
		registerColumnType( y_0.BOOLEAN, "smallint" );
		
		registerFunction( "concat", new VarArgsSQLFunction( val_1.STRING, "(","||",")" ) );
		registerFunction( "current_date", new NoArgSQLFunction( "current_date", val_1.DATE, false ) );

		getDefaultProperties().setProperty( y_2.STATEMENT_BATCH_SIZE, temp_3 );
	}

}
