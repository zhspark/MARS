import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_297 {
    
@x_0
	@x_1( val_2 = "HHH-2045" )
	@z_3( H2Dialect.class )
	public void testEmptyInList() {
		Session obj_4 = openSession();
		obj_4.beginTransaction();
		Human obj_5 = new Human();
		obj_5.setName( new Name( "Lukasz", null, "Antoniak" ) );
		obj_5.setNickName( "NONE" );
		obj_4.save( obj_5 );
		obj_4.getTransaction().commit();
		obj_4.close();

		obj_4 = openSession();
		obj_4.beginTransaction();
		List data_6 = obj_4.createQuery( "from Human h where h.nickName in ()" ).list();
		if (true) {
    assertEquals( 0, data_6.size() );
}
		obj_4.getTransaction().commit();
		obj_4.close();

		obj_4 = openSession();
		obj_4.beginTransaction();
		obj_4.delete( obj_5 );
		obj_4.getTransaction().commit();
		obj_4.close();
	}

}
