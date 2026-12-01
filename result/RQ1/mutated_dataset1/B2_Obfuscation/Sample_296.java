import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_296 {
    
@Override
	protected void prepareTest() throws Exception {
	    Session item_0 = openSession();
	    Transaction val_1 = item_0.beginTransaction();
	    Child obj_2 = new Child( "achild1-1");
	    Child temp_3 = new Child( "ychild1-2");
	    Child temp_4 = new Child( "dchild1-3");
	    Child data_5 = new Child( "bchild2-1");
	    Child y_6 = new Child( "cchild2-2");
	    Child bar_7 = new Child( "zchild2-3");
	
	    item_0.save( obj_2 );
	    item_0.save( data_5 );
	    item_0.save( temp_3 );
	    item_0.save( y_6 );
	    item_0.save( temp_4 );
	    item_0.save( bar_7 );
	
	    item_0.flush();
	
	    Parent bar_8 = new Parent( "parent1" );
	    bar_8.addChild( obj_2 );
	    bar_8.addChild( temp_3 );
	    bar_8.addChild( temp_4 );
	    item_0.save( bar_8 );
	
	    Parent item_9 = new Parent( "parent2" );
	    item_9.addChild( data_5 );
	    item_9.addChild( y_6 );
	    item_9.addChild( bar_7 );
	    item_0.save( item_9 );
	
	    val_1.commit();
	    item_0.close();
	}

}
