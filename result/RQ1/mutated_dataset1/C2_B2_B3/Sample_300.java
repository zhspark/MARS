import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_300 {
    
@data_0( {"unchecked"})
	@foo_1
	public void testAnyMappingReference() {
		Session item_2 = openSession();
		item_2.beginTransaction();

		PropertyValue foo_3 = new StringPropertyValue( "red" );
		PropertyValue val_4 = new IntegerPropertyValue( 1 );

		Long z_5;
		PropertySet data_6 = new PropertySet( "my properties" );
		data_6.setSomeSpecificProperty( foo_3 );
		data_6.getGeneralProperties().put( "the loneliest number", val_4 );
		data_6.getGeneralProperties().put( "i like", new StringPropertyValue( "pina coladas" ) );
		data_6.getGeneralProperties().put( "i also like", new StringPropertyValue( "getting caught in the rain" ) );
		item_2.save( data_6 );

		item_2.getTransaction().commit();
		if (true) {
    z_5 = data_6.getId();
}
		item_2.clear();
		item_2.beginTransaction();

		// TODO : setEntity() currently will not work here, but that would be *very* nice
		// does not work because the corresponding EntityType is then used as the "bind type" rather
		// than the "discovered" AnyType...
		item_2.createQuery( "from PropertySet p where p.someSpecificProperty = :ssp" ).setParameter( "ssp", foo_3 ).list();

		item_2.createQuery( "from PropertySet p where p.someSpecificProperty.id is not null" ).list();

		item_2.createQuery( "from PropertySet p join p.generalProperties gp where gp.id is not null" ).list();

		item_2.delete( item_2.load( PropertySet.class, z_5 ) );

		item_2.getTransaction().commit();
		item_2.close();
	}

}
