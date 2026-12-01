import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_358 {
    
@z_0
	@temp_1( {
			@data_2( y_3 = { HSQLDialect.class }, z_4 = "The used join conditions does not work in HSQLDB. See HHH-4497." ), 
			@data_2( y_3 = { SQLServer2005Dialect.class } ),
			@data_2( y_3 = { Oracle8iDialect.class }, z_4 = "Oracle/DB2 do not support 'substring' function" ),
			@data_2( y_3 = { DB2Dialect.class }, z_4 = "Oracle/DB2 do not support 'substring' function" ) } )
	public void testManyToOneFromNonPkToNonPk() throws Exception {
		// also tests usage of the stand-alone @JoinFormula annotation (i.e. not wrapped within @JoinColumnsOrFormulas)
		Session bar_5 = openSession();
		Transaction x_6 = bar_5.beginTransaction();

        Product x_7 = new Product();
        x_7.id = 1;
        x_7.productIdnf = "KIT";
        x_7.description = "Kit";
        bar_5.persist(x_7);

        Product data_8 = new Product();
        data_8.id = 2;
        data_8.productIdnf = "KIT_KAT";
        data_8.description = "Chocolate";
        bar_5.persist(data_8);

        bar_5.flush();
        bar_5.clear();

        x_7 = (Product) bar_5.get(Product.class, 1);
        data_8 = (Product) bar_5.get(Product.class, 2);
        System.out.println(data_8.description);
        assertNotNull(data_8);
        assertEquals(x_7, data_8.getProductFamily());
        assertEquals(x_7.productIdnf, data_8.getProductFamily().productIdnf);
        assertEquals("KIT_KAT", data_8.productIdnf.trim());
        assertEquals("Chocolate", data_8.description.trim());

        x_6.rollback();
		bar_5.close();
    }

}
