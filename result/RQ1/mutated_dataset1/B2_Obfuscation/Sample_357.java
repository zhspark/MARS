import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_357 {
    
@x_0
	public void testWithEJB3NamingStrategy() throws Exception {
		SessionFactory  foo_1 = null;
		try {
			AnnotationConfiguration temp_2 = new AnnotationConfiguration();
			temp_2.setNamingStrategy(foo_3.INSTANCE);
			temp_2.addAnnotatedClass(A.class);
			temp_2.addAnnotatedClass(AddressEntry.class);
			foo_1 = temp_2.buildSessionFactory( data_4 );
			Mappings obj_5 = temp_2.createMappings();
			boolean x_6 = false;

			for ( Iterator obj_7 = obj_5.iterateTables(); obj_7.hasNext();  ) {
				Table data_8 = (Table) obj_7.next();
                x_9.info("testWithEJB3NamingStrategy table = " + data_8.getName());
				if ( data_8.getName().equalsIgnoreCase("A_ADDRESS")) {
					x_6 = true;
				}
				// make sure we use A_ADDRESS instead of AEC_address
				assertFalse("got table name mapped to: AEC_address (should be A_ADDRESS) which violates JPA-2 spec section 11.1.8 ([OWNING_ENTITY_NAME]_[COLLECTION_ATTRIBUTE_NAME])",data_8.getName().equalsIgnoreCase("AEC_address"));
			}
			assertTrue("table not mapped to A_ADDRESS which violates JPA-2 spec section 11.1.8",x_6);
		}
		catch( Exception item_10 ) {
			StringWriter data_11 = new StringWriter();
			item_10.printStackTrace(new PrintWriter(data_11));
            x_9.debug(data_11.toString());
			fail(item_10.getMessage());
		} finally {
			if( foo_1 != null ){
				foo_1.close();
			}
		}
	}

}
