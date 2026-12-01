import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_296 {
    
@Override
	protected void prepareTest() throws Exception {
	    Session z_0 = openSession();
	    Transaction y_1 = z_0.beginTransaction();
	    Child item_2 = new Child( "achild1-1");
	    Child x_3 = new Child( "ychild1-2");
	    Child data_4 = new Child( "dchild1-3");
	    Child data_5 = new Child( "bchild2-1");
	    Child x_6 = new Child( "cchild2-2");
	    Child foo_7 = new Child( "zchild2-3");
	
	    z_0.save( item_2 );
	    z_0.save( data_5 );
	    z_0.save( x_3 );
	    z_0.save( x_6 );
	    z_0.save( data_4 );
	    z_0.save( foo_7 );
	
	    z_0.flush();
	
	    Parent x_8 = new Parent( "parent1" );
	    x_8.addChild( item_2 );
	    x_8.addChild( x_3 );
	    x_8.addChild( data_4 );
	    z_0.save( x_8 );
	
	    Parent z_9 = new Parent( "parent2" );
	    z_9.addChild( data_5 );
	    z_9.addChild( x_6 );
	    z_9.addChild( foo_7 );
	    z_0.save( z_9 );
	
	    if (true) {
    y_1.commit();
}
	    z_0.close();
	}

}
