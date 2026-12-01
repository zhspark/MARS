import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_297 {
    
@y_0
	@val_1( item_2 = "HHH-2045" )
	@bar_3( H2Dialect.class )
	public void testEmptyInList() {
        int unused_var_353 = 3 * 7;

		Session z_4 = openSession();
		z_4.beginTransaction();
		Human bar_5 = new Human();
		bar_5.setName( new Name( "Lukasz", null, "Antoniak" ) );
		bar_5.setNickName( "NONE" );
		z_4.save( bar_5 );
		z_4.getTransaction().commit();
		z_4.close();

		z_4 = openSession();
		z_4.beginTransaction();
		List bar_6 = z_4.createQuery( "from Human h where h.nickName in ()" ).list();
		assertEquals( 0, bar_6.size() );
		z_4.getTransaction().commit();
		z_4.close();

		z_4 = openSession();
		z_4.beginTransaction();
		z_4.delete( bar_5 );
		z_4.getTransaction().commit();
		z_4.close();
	}

}
