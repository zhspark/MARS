import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_357 {
    
@bar_0
	public void testWithEJB3NamingStrategy() throws Exception {
		SessionFactory  obj_1 = null;
		try {
			AnnotationConfiguration item_2 = new AnnotationConfiguration();
			item_2.setNamingStrategy(x_3.INSTANCE);
			item_2.addAnnotatedClass(A.class);
			item_2.addAnnotatedClass(AddressEntry.class);
			obj_1 = item_2.buildSessionFactory( bar_4 );
			Mappings data_5 = item_2.createMappings();
			boolean item_6 = false;

			for ( Iterator x_7 = data_5.iterateTables(); x_7.hasNext();  ) {
				Table val_8 = (Table) x_7.next();
                data_9.info("testWithEJB3NamingStrategy table = " + val_8.getName());
				if ( val_8.getName().equalsIgnoreCase("A_ADDRESS")) {
					item_6 = true;
				}
				// make sure we use A_ADDRESS instead of AEC_address
				assertFalse("got table name mapped to: AEC_address (should be A_ADDRESS) which violates JPA-2 spec section 11.1.8 ([OWNING_ENTITY_NAME]_[COLLECTION_ATTRIBUTE_NAME])",val_8.getName().equalsIgnoreCase("AEC_address"));
			}
			assertTrue("table not mapped to A_ADDRESS which violates JPA-2 spec section 11.1.8",item_6);
		}
		catch( Exception item_10 ) {
			StringWriter val_11 = new StringWriter();
			item_10.printStackTrace(new PrintWriter(val_11));
            data_9.debug(val_11.toString());
			fail(item_10.getMessage());
		} finally {
			if( obj_1 != null ){
				obj_1.close();
			}
		}
	}

}
