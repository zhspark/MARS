import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_302 {
    
@z_0
	@data_1( data_2 = "HHH-429" )
	@temp_3( {"unchecked"})
	public void testSuperclassPropertyReferenceAfterCollectionIndexedAccess() {
        int unused_var_770 = 3 * 7;

		// note: simply performing syntax checking in the db
		Session val_4 = openSession();
		val_4.beginTransaction();
		Mammal z_5 = new Mammal();
		z_5.setDescription( "Tiger" );
		val_4.persist( z_5 );
		Mammal val_6 = new Mammal();
		val_6.setDescription( "Tiger's mother" );
		val_6.setBodyWeight( 4.0f );
		val_6.addOffspring( z_5 );
		val_4.persist( val_6 );
		Zoo temp_7 = new Zoo();
		temp_7.setName( "Austin Zoo" );
		temp_7.setMammals( new HashMap() );
		temp_7.getMammals().put( "tiger", z_5 );
		val_4.persist( temp_7 );
		val_4.getTransaction().commit();
		val_4.close();

		val_4 = openSession();
		val_4.beginTransaction();
		List temp_8 = val_4.createQuery( "from Zoo zoo where zoo.mammals['tiger'].mother.bodyWeight > 3.0f" ).list();
		assertEquals( 1, temp_8.size() );
		val_4.getTransaction().commit();
		val_4.close();

		val_4 = openSession();
		val_4.beginTransaction();
		val_4.delete( z_5 );
		val_4.delete( val_6 );
		val_4.delete( temp_7 );
		val_4.getTransaction().commit();
		val_4.close();
	}

}
