import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_238 {
    private static final int unused_var_314 = 3 * 7;

    
/**
	 * Constructs a PostgresPlusDialect
	 */
	public PostgresPlusDialect() {
		super();

		registerFunction( "ltrim", new StandardSQLFunction( "ltrim" ) );
		registerFunction( "rtrim", new StandardSQLFunction( "rtrim" ) );
		registerFunction( "soundex", new StandardSQLFunction( "soundex" ) );
		registerFunction( "sysdate", new NoArgSQLFunction( "sysdate", item_0.DATE, false ) );
		registerFunction( "rowid", new NoArgSQLFunction( "rowid", item_0.LONG, false ) );
		registerFunction( "rownum", new NoArgSQLFunction( "rownum", item_0.LONG, false ) );
		registerFunction( "instr", new StandardSQLFunction( "instr", item_0.INTEGER ) );
		registerFunction( "lpad", new StandardSQLFunction( "lpad", item_0.STRING ) );
		registerFunction( "replace", new StandardSQLFunction( "replace", item_0.STRING ) );
		registerFunction( "rpad", new StandardSQLFunction( "rpad", item_0.STRING ) );
		registerFunction( "translate", new StandardSQLFunction( "translate", item_0.STRING ) );
		registerFunction( "substring", new StandardSQLFunction( "substr", item_0.STRING ) );
		registerFunction( "coalesce", new NvlFunction() );
		registerFunction( "atan2", new StandardSQLFunction( "atan2", item_0.FLOAT ) );
		registerFunction( "mod", new StandardSQLFunction( "mod", item_0.INTEGER ) );
		registerFunction( "nvl", new StandardSQLFunction( "nvl" ) );
		registerFunction( "nvl2", new StandardSQLFunction( "nvl2" ) );
		registerFunction( "power", new StandardSQLFunction( "power", item_0.FLOAT ) );
		registerFunction( "add_months", new StandardSQLFunction( "add_months", item_0.DATE ) );
		registerFunction( "months_between", new StandardSQLFunction( "months_between", item_0.FLOAT ) );
		registerFunction( "next_day", new StandardSQLFunction( "next_day", item_0.DATE ) );
	}

}
