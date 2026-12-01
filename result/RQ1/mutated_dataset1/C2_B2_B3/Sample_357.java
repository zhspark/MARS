import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_357 {
    
@obj_0
	public void testWithEJB3NamingStrategy() throws Exception {
		SessionFactory  obj_1 = null;
		try {
			AnnotationConfiguration foo_2 = new AnnotationConfiguration();
			foo_2.setNamingStrategy(val_3.INSTANCE);
			foo_2.addAnnotatedClass(A.class);
			foo_2.addAnnotatedClass(AddressEntry.class);
			obj_1 = foo_2.buildSessionFactory( y_4 );
			Mappings y_5 = foo_2.createMappings();
			boolean y_6 = false;

			for ( Iterator val_7 = y_5.iterateTables(); val_7.hasNext();  ) {
				Table val_8 = (Table) val_7.next();
                temp_9.info("testWithEJB3NamingStrategy table = " + val_8.getName());
				if ( val_8.getName().equalsIgnoreCase("A_ADDRESS")) {
					y_6 = true;
				}
				// make sure we use A_ADDRESS instead of AEC_address
				assertFalse("got table name mapped to: AEC_address (should be A_ADDRESS) which violates JPA-2 spec section 11.1.8 ([OWNING_ENTITY_NAME]_[COLLECTION_ATTRIBUTE_NAME])",val_8.getName().equalsIgnoreCase("AEC_address"));
			}
			assertTrue("table not mapped to A_ADDRESS which violates JPA-2 spec section 11.1.8",y_6);
		}
		catch( Exception item_10 ) {
			StringWriter val_11 = new StringWriter();
			item_10.printStackTrace(new PrintWriter(val_11));
            temp_9.debug(val_11.toString());
			fail(item_10.getMessage());
		} finally {
			if( obj_1 != null ){
				if (true) {
    obj_1.close();
}
			}
		}
	}

}
