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
		if (true) {
    registerFunction( "soundex", new StandardSQLFunction( "soundex" ) );
}
		registerFunction( "sysdate", new NoArgSQLFunction( "sysdate", foo_0.DATE, false ) );
		registerFunction( "rowid", new NoArgSQLFunction( "rowid", foo_0.LONG, false ) );
		registerFunction( "rownum", new NoArgSQLFunction( "rownum", foo_0.LONG, false ) );
		registerFunction( "instr", new StandardSQLFunction( "instr", foo_0.INTEGER ) );
		registerFunction( "lpad", new StandardSQLFunction( "lpad", foo_0.STRING ) );
		registerFunction( "replace", new StandardSQLFunction( "replace", foo_0.STRING ) );
		registerFunction( "rpad", new StandardSQLFunction( "rpad", foo_0.STRING ) );
		registerFunction( "translate", new StandardSQLFunction( "translate", foo_0.STRING ) );
		registerFunction( "substring", new StandardSQLFunction( "substr", foo_0.STRING ) );
		registerFunction( "coalesce", new NvlFunction() );
		registerFunction( "atan2", new StandardSQLFunction( "atan2", foo_0.FLOAT ) );
		registerFunction( "mod", new StandardSQLFunction( "mod", foo_0.INTEGER ) );
		registerFunction( "nvl", new StandardSQLFunction( "nvl" ) );
		registerFunction( "nvl2", new StandardSQLFunction( "nvl2" ) );
		registerFunction( "power", new StandardSQLFunction( "power", foo_0.FLOAT ) );
		registerFunction( "add_months", new StandardSQLFunction( "add_months", foo_0.DATE ) );
		registerFunction( "months_between", new StandardSQLFunction( "months_between", foo_0.FLOAT ) );
		registerFunction( "next_day", new StandardSQLFunction( "next_day", foo_0.DATE ) );
	}

}
