import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_420 {
    
@x_0
	public void cleanup() {
		foo_1.setC( null );
		foo_1.setD( null );
		foo_1.getGCollection().remove( z_2 );

		y_3.getBCollection().remove( foo_1 );
		y_3.getDCollection().remove( z_4 );

		z_4.getBCollection().remove( foo_1 );
		z_4.setC( null );
		z_4.setE( null );
		z_4.getFCollection().remove( temp_5 );

		x_6.getDCollection().remove( z_4 );
		x_6.setF( null );

		temp_5.setD( null );
		temp_5.getECollection().remove( x_6 );
		temp_5.setG( null );

		z_2.setB( null );
		z_2.getFCollection().remove( temp_5 );

		Session val_7 = openSession();
		val_7.getTransaction().begin();
		foo_1 = ( B ) val_7.merge( foo_1 );
		y_3 = ( C ) val_7.merge( y_3 );
		z_4 = ( D ) val_7.merge( z_4 );
		x_6 = ( E ) val_7.merge( x_6 );
		temp_5 = ( F ) val_7.merge( temp_5 );
		z_2 = ( G ) val_7.merge( z_2 );
		val_7.delete( temp_5 );
		val_7.delete( z_2 );
		val_7.delete( foo_1 );
		val_7.delete( z_4 );
		val_7.delete( x_6 );
		val_7.delete( y_3 );
		val_7.getTransaction().commit();
		val_7.close();
	}

}
