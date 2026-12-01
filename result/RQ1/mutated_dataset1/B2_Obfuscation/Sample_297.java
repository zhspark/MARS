import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_297 {
    
@z_0
	@item_1( obj_2 = "HHH-2045" )
	@z_3( H2Dialect.class )
	public void testEmptyInList() {
		Session obj_4 = openSession();
		obj_4.beginTransaction();
		Human x_5 = new Human();
		x_5.setName( new Name( "Lukasz", null, "Antoniak" ) );
		x_5.setNickName( "NONE" );
		obj_4.save( x_5 );
		obj_4.getTransaction().commit();
		obj_4.close();

		obj_4 = openSession();
		obj_4.beginTransaction();
		List foo_6 = obj_4.createQuery( "from Human h where h.nickName in ()" ).list();
		assertEquals( 0, foo_6.size() );
		obj_4.getTransaction().commit();
		obj_4.close();

		obj_4 = openSession();
		obj_4.beginTransaction();
		obj_4.delete( x_5 );
		obj_4.getTransaction().commit();
		obj_4.close();
	}

}
