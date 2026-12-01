import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_364 {
    
private void compare(JoinWalker foo_0, LoadQueryDetails val_1) {
		System.out.println( "------ SQL -----------------------------------------------------------------" );
		System.out.println( "WALKER    : " + foo_0.getSQLString() );
		System.out.println( "LOAD-PLAN : " + val_1.getSqlStatement() );
		System.out.println( "----------------------------------------------------------------------------" );
		System.out.println( );
		System.out.println( "------ SUFFIXES ------------------------------------------------------------" );
		System.out.println( "WALKER    : " + item_2.join( ", ",  foo_0.getSuffixes() ) + " : "
									+ item_2.join( ", ", foo_0.getCollectionSuffixes() ) );
		System.out.println( "----------------------------------------------------------------------------" );
		System.out.println( );
	}

}
