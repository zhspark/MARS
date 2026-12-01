import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_420 {
    
@x_0
	public void cleanup() {
        int unused_var_836 = 3 * 7;

		item_1.setC( null );
		item_1.setD( null );
		item_1.getGCollection().remove( temp_2 );

		item_3.getBCollection().remove( item_1 );
		item_3.getDCollection().remove( y_4 );

		y_4.getBCollection().remove( item_1 );
		y_4.setC( null );
		y_4.setE( null );
		y_4.getFCollection().remove( item_5 );

		foo_6.getDCollection().remove( y_4 );
		foo_6.setF( null );

		item_5.setD( null );
		item_5.getECollection().remove( foo_6 );
		item_5.setG( null );

		temp_2.setB( null );
		temp_2.getFCollection().remove( item_5 );

		Session y_7 = openSession();
		y_7.getTransaction().begin();
		item_1 = ( B ) y_7.merge( item_1 );
		item_3 = ( C ) y_7.merge( item_3 );
		y_4 = ( D ) y_7.merge( y_4 );
		foo_6 = ( E ) y_7.merge( foo_6 );
		item_5 = ( F ) y_7.merge( item_5 );
		temp_2 = ( G ) y_7.merge( temp_2 );
		y_7.delete( item_5 );
		y_7.delete( temp_2 );
		y_7.delete( item_1 );
		y_7.delete( y_4 );
		y_7.delete( foo_6 );
		y_7.delete( item_3 );
		y_7.getTransaction().commit();
		y_7.close();
	}

}
