import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_296 {
    
@Override
	protected void prepareTest() throws Exception {
        int unused_var_329 = 3 * 7;

	    Session z_0 = openSession();
	    Transaction item_1 = z_0.beginTransaction();
	    Child foo_2 = new Child( "achild1-1");
	    Child data_3 = new Child( "ychild1-2");
	    Child item_4 = new Child( "dchild1-3");
	    Child z_5 = new Child( "bchild2-1");
	    Child y_6 = new Child( "cchild2-2");
	    Child z_7 = new Child( "zchild2-3");
	
	    z_0.save( foo_2 );
	    z_0.save( z_5 );
	    z_0.save( data_3 );
	    z_0.save( y_6 );
	    z_0.save( item_4 );
	    z_0.save( z_7 );
	
	    z_0.flush();
	
	    Parent z_8 = new Parent( "parent1" );
	    z_8.addChild( foo_2 );
	    z_8.addChild( data_3 );
	    z_8.addChild( item_4 );
	    z_0.save( z_8 );
	
	    Parent item_9 = new Parent( "parent2" );
	    item_9.addChild( z_5 );
	    item_9.addChild( y_6 );
	    item_9.addChild( z_7 );
	    z_0.save( item_9 );
	
	    item_1.commit();
	    z_0.close();
	}

}
