import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_238 {
    
/**
	 * Constructs a PostgresPlusDialect
	 */
	public PostgresPlusDialect() {
		super();

		registerFunction( "ltrim", new StandardSQLFunction( "ltrim" ) );
		registerFunction( "rtrim", new StandardSQLFunction( "rtrim" ) );
		registerFunction( "soundex", new StandardSQLFunction( "soundex" ) );
		registerFunction( "sysdate", new NoArgSQLFunction( "sysdate", x_0.DATE, false ) );
		registerFunction( "rowid", new NoArgSQLFunction( "rowid", x_0.LONG, false ) );
		registerFunction( "rownum", new NoArgSQLFunction( "rownum", x_0.LONG, false ) );
		registerFunction( "instr", new StandardSQLFunction( "instr", x_0.INTEGER ) );
		registerFunction( "lpad", new StandardSQLFunction( "lpad", x_0.STRING ) );
		registerFunction( "replace", new StandardSQLFunction( "replace", x_0.STRING ) );
		registerFunction( "rpad", new StandardSQLFunction( "rpad", x_0.STRING ) );
		registerFunction( "translate", new StandardSQLFunction( "translate", x_0.STRING ) );
		registerFunction( "substring", new StandardSQLFunction( "substr", x_0.STRING ) );
		registerFunction( "coalesce", new NvlFunction() );
		registerFunction( "atan2", new StandardSQLFunction( "atan2", x_0.FLOAT ) );
		registerFunction( "mod", new StandardSQLFunction( "mod", x_0.INTEGER ) );
		registerFunction( "nvl", new StandardSQLFunction( "nvl" ) );
		registerFunction( "nvl2", new StandardSQLFunction( "nvl2" ) );
		registerFunction( "power", new StandardSQLFunction( "power", x_0.FLOAT ) );
		registerFunction( "add_months", new StandardSQLFunction( "add_months", x_0.DATE ) );
		registerFunction( "months_between", new StandardSQLFunction( "months_between", x_0.FLOAT ) );
		registerFunction( "next_day", new StandardSQLFunction( "next_day", x_0.DATE ) );
	}

}
