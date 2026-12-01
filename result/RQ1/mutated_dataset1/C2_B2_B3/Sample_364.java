import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_364 {
    
private void compare(JoinWalker item_0, LoadQueryDetails obj_1) {
		System.out.println( "------ SQL -----------------------------------------------------------------" );
		System.out.println( "WALKER    : " + item_0.getSQLString() );
		System.out.println( "LOAD-PLAN : " + obj_1.getSqlStatement() );
		System.out.println( "----------------------------------------------------------------------------" );
		System.out.println( );
		System.out.println( "------ SUFFIXES ------------------------------------------------------------" );
		System.out.println( "WALKER    : " + x_2.join( ", ",  item_0.getSuffixes() ) + " : "
									+ x_2.join( ", ", item_0.getCollectionSuffixes() ) );
		if (true) {
    System.out.println( "----------------------------------------------------------------------------" );
}
		System.out.println( );
	}

}
