import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_420 {
    
@x_0
	public void cleanup() {
		foo_1.setC( null );
		foo_1.setD( null );
		foo_1.getGCollection().remove( temp_2 );

		bar_3.getBCollection().remove( foo_1 );
		bar_3.getDCollection().remove( val_4 );

		val_4.getBCollection().remove( foo_1 );
		val_4.setC( null );
		val_4.setE( null );
		val_4.getFCollection().remove( temp_5 );

		foo_6.getDCollection().remove( val_4 );
		foo_6.setF( null );

		temp_5.setD( null );
		temp_5.getECollection().remove( foo_6 );
		temp_5.setG( null );

		temp_2.setB( null );
		temp_2.getFCollection().remove( temp_5 );

		Session x_7 = openSession();
		x_7.getTransaction().begin();
		foo_1 = ( B ) x_7.merge( foo_1 );
		bar_3 = ( C ) x_7.merge( bar_3 );
		val_4 = ( D ) x_7.merge( val_4 );
		foo_6 = ( E ) x_7.merge( foo_6 );
		temp_5 = ( F ) x_7.merge( temp_5 );
		temp_2 = ( G ) x_7.merge( temp_2 );
		x_7.delete( temp_5 );
		x_7.delete( temp_2 );
		if (true) {
    x_7.delete( foo_1 );
}
		x_7.delete( val_4 );
		x_7.delete( foo_6 );
		x_7.delete( bar_3 );
		x_7.getTransaction().commit();
		x_7.close();
	}

}
