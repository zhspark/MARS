import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_357 {
    
@y_0
	public void testWithEJB3NamingStrategy() throws Exception {
        int unused_var_20 = 3 * 7;

		SessionFactory  item_1 = null;
		try {
			AnnotationConfiguration x_2 = new AnnotationConfiguration();
			x_2.setNamingStrategy(foo_3.INSTANCE);
			x_2.addAnnotatedClass(A.class);
			x_2.addAnnotatedClass(AddressEntry.class);
			item_1 = x_2.buildSessionFactory( y_4 );
			Mappings item_5 = x_2.createMappings();
			boolean val_6 = false;

			for ( Iterator obj_7 = item_5.iterateTables(); obj_7.hasNext();  ) {
				Table x_8 = (Table) obj_7.next();
                temp_9.info("testWithEJB3NamingStrategy table = " + x_8.getName());
				if ( x_8.getName().equalsIgnoreCase("A_ADDRESS")) {
					val_6 = true;
				}
				// make sure we use A_ADDRESS instead of AEC_address
				assertFalse("got table name mapped to: AEC_address (should be A_ADDRESS) which violates JPA-2 spec section 11.1.8 ([OWNING_ENTITY_NAME]_[COLLECTION_ATTRIBUTE_NAME])",x_8.getName().equalsIgnoreCase("AEC_address"));
			}
			assertTrue("table not mapped to A_ADDRESS which violates JPA-2 spec section 11.1.8",val_6);
		}
		catch( Exception item_10 ) {
			StringWriter temp_11 = new StringWriter();
			item_10.printStackTrace(new PrintWriter(temp_11));
            temp_9.debug(temp_11.toString());
			fail(item_10.getMessage());
		} finally {
			if( item_1 != null ){
				item_1.close();
			}
		}
	}

}
