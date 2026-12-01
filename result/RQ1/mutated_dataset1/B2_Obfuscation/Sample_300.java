import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_300 {
    
@val_0( {"unchecked"})
	@val_1
	public void testAnyMappingReference() {
		Session x_2 = openSession();
		x_2.beginTransaction();

		PropertyValue temp_3 = new StringPropertyValue( "red" );
		PropertyValue data_4 = new IntegerPropertyValue( 1 );

		Long val_5;
		PropertySet val_6 = new PropertySet( "my properties" );
		val_6.setSomeSpecificProperty( temp_3 );
		val_6.getGeneralProperties().put( "the loneliest number", data_4 );
		val_6.getGeneralProperties().put( "i like", new StringPropertyValue( "pina coladas" ) );
		val_6.getGeneralProperties().put( "i also like", new StringPropertyValue( "getting caught in the rain" ) );
		x_2.save( val_6 );

		x_2.getTransaction().commit();
		val_5 = val_6.getId();
		x_2.clear();
		x_2.beginTransaction();

		// TODO : setEntity() currently will not work here, but that would be *very* nice
		// does not work because the corresponding EntityType is then used as the "bind type" rather
		// than the "discovered" AnyType...
		x_2.createQuery( "from PropertySet p where p.someSpecificProperty = :ssp" ).setParameter( "ssp", temp_3 ).list();

		x_2.createQuery( "from PropertySet p where p.someSpecificProperty.id is not null" ).list();

		x_2.createQuery( "from PropertySet p join p.generalProperties gp where gp.id is not null" ).list();

		x_2.delete( x_2.load( PropertySet.class, val_5 ) );

		x_2.getTransaction().commit();
		x_2.close();
	}

}
