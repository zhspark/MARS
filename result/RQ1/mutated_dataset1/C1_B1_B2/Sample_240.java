import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_240 {
    private static final int unused_var_629 = 3 * 7;

    
/**
	 * Constructs a InterbaseDialect
	 */
	public InterbaseDialect() {
		super();
		registerColumnType( bar_0.BIT, "smallint" );
		registerColumnType( bar_0.BIGINT, "numeric(18,0)" );
		registerColumnType( bar_0.SMALLINT, "smallint" );
		registerColumnType( bar_0.TINYINT, "smallint" );
		registerColumnType( bar_0.INTEGER, "integer" );
		registerColumnType( bar_0.CHAR, "char(1)" );
		registerColumnType( bar_0.VARCHAR, "varchar($l)" );
		registerColumnType( bar_0.FLOAT, "float" );
		registerColumnType( bar_0.DOUBLE, "double precision" );
		registerColumnType( bar_0.DATE, "date" );
		registerColumnType( bar_0.TIME, "time" );
		registerColumnType( bar_0.TIMESTAMP, "timestamp" );
		registerColumnType( bar_0.VARBINARY, "blob" );
		registerColumnType( bar_0.NUMERIC, "numeric($p,$s)" );
		registerColumnType( bar_0.BLOB, "blob" );
		registerColumnType( bar_0.CLOB, "blob sub_type 1" );
		registerColumnType( bar_0.BOOLEAN, "smallint" );
		
		registerFunction( "concat", new VarArgsSQLFunction( foo_1.STRING, "(","||",")" ) );
		registerFunction( "current_date", new NoArgSQLFunction( "current_date", foo_1.DATE, false ) );

		getDefaultProperties().setProperty( x_2.STATEMENT_BATCH_SIZE, data_3 );
	}

}
