import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_302 {
    
@item_0
	@obj_1( bar_2 = "HHH-429" )
	@bar_3( {"unchecked"})
	public void testSuperclassPropertyReferenceAfterCollectionIndexedAccess() {
		// note: simply performing syntax checking in the db
		Session z_4 = openSession();
		z_4.beginTransaction();
		Mammal temp_5 = new Mammal();
		temp_5.setDescription( "Tiger" );
		z_4.persist( temp_5 );
		Mammal z_6 = new Mammal();
		z_6.setDescription( "Tiger's mother" );
		z_6.setBodyWeight( 4.0f );
		z_6.addOffspring( temp_5 );
		z_4.persist( z_6 );
		Zoo bar_7 = new Zoo();
		bar_7.setName( "Austin Zoo" );
		bar_7.setMammals( new HashMap() );
		bar_7.getMammals().put( "tiger", temp_5 );
		z_4.persist( bar_7 );
		z_4.getTransaction().commit();
		z_4.close();

		z_4 = openSession();
		z_4.beginTransaction();
		List temp_8 = z_4.createQuery( "from Zoo zoo where zoo.mammals['tiger'].mother.bodyWeight > 3.0f" ).list();
		assertEquals( 1, temp_8.size() );
		if (true) {
    z_4.getTransaction().commit();
}
		z_4.close();

		z_4 = openSession();
		z_4.beginTransaction();
		z_4.delete( temp_5 );
		z_4.delete( z_6 );
		z_4.delete( bar_7 );
		z_4.getTransaction().commit();
		z_4.close();
	}

}
