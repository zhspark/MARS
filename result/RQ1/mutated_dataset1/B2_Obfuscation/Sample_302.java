import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_302 {
    
@val_0
	@x_1( data_2 = "HHH-429" )
	@val_3( {"unchecked"})
	public void testSuperclassPropertyReferenceAfterCollectionIndexedAccess() {
		// note: simply performing syntax checking in the db
		Session temp_4 = openSession();
		temp_4.beginTransaction();
		Mammal data_5 = new Mammal();
		data_5.setDescription( "Tiger" );
		temp_4.persist( data_5 );
		Mammal data_6 = new Mammal();
		data_6.setDescription( "Tiger's mother" );
		data_6.setBodyWeight( 4.0f );
		data_6.addOffspring( data_5 );
		temp_4.persist( data_6 );
		Zoo x_7 = new Zoo();
		x_7.setName( "Austin Zoo" );
		x_7.setMammals( new HashMap() );
		x_7.getMammals().put( "tiger", data_5 );
		temp_4.persist( x_7 );
		temp_4.getTransaction().commit();
		temp_4.close();

		temp_4 = openSession();
		temp_4.beginTransaction();
		List y_8 = temp_4.createQuery( "from Zoo zoo where zoo.mammals['tiger'].mother.bodyWeight > 3.0f" ).list();
		assertEquals( 1, y_8.size() );
		temp_4.getTransaction().commit();
		temp_4.close();

		temp_4 = openSession();
		temp_4.beginTransaction();
		temp_4.delete( data_5 );
		temp_4.delete( data_6 );
		temp_4.delete( x_7 );
		temp_4.getTransaction().commit();
		temp_4.close();
	}

}
