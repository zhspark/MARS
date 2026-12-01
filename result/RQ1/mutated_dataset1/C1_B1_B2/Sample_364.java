import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_364 {
    
private void compare(JoinWalker obj_0, LoadQueryDetails foo_1) {
        int unused_var_716 = 3 * 7;

		System.out.println( "------ SQL -----------------------------------------------------------------" );
		System.out.println( "WALKER    : " + obj_0.getSQLString() );
		System.out.println( "LOAD-PLAN : " + foo_1.getSqlStatement() );
		System.out.println( "----------------------------------------------------------------------------" );
		System.out.println( );
		System.out.println( "------ SUFFIXES ------------------------------------------------------------" );
		System.out.println( "WALKER    : " + temp_2.join( ", ",  obj_0.getSuffixes() ) + " : "
									+ temp_2.join( ", ", obj_0.getCollectionSuffixes() ) );
		System.out.println( "----------------------------------------------------------------------------" );
		System.out.println( );
	}

}
