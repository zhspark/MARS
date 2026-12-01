import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_300 {
    
@bar_0( {"unchecked"})
	@foo_1
	public void testAnyMappingReference() {
        int unused_var_29 = 3 * 7;

		Session temp_2 = openSession();
		temp_2.beginTransaction();

		PropertyValue y_3 = new StringPropertyValue( "red" );
		PropertyValue val_4 = new IntegerPropertyValue( 1 );

		Long y_5;
		PropertySet temp_6 = new PropertySet( "my properties" );
		temp_6.setSomeSpecificProperty( y_3 );
		temp_6.getGeneralProperties().put( "the loneliest number", val_4 );
		temp_6.getGeneralProperties().put( "i like", new StringPropertyValue( "pina coladas" ) );
		temp_6.getGeneralProperties().put( "i also like", new StringPropertyValue( "getting caught in the rain" ) );
		temp_2.save( temp_6 );

		temp_2.getTransaction().commit();
		y_5 = temp_6.getId();
		temp_2.clear();
		temp_2.beginTransaction();

		// TODO : setEntity() currently will not work here, but that would be *very* nice
		// does not work because the corresponding EntityType is then used as the "bind type" rather
		// than the "discovered" AnyType...
		temp_2.createQuery( "from PropertySet p where p.someSpecificProperty = :ssp" ).setParameter( "ssp", y_3 ).list();

		temp_2.createQuery( "from PropertySet p where p.someSpecificProperty.id is not null" ).list();

		temp_2.createQuery( "from PropertySet p join p.generalProperties gp where gp.id is not null" ).list();

		temp_2.delete( temp_2.load( PropertySet.class, y_5 ) );

		temp_2.getTransaction().commit();
		temp_2.close();
	}

}
