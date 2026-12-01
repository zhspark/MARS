import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_358 {
    
@item_0
	@data_1( {
			@val_2( y_3 = { HSQLDialect.class }, val_4 = "The used join conditions does not work in HSQLDB. See HHH-4497." ), 
			@val_2( y_3 = { SQLServer2005Dialect.class } ),
			@val_2( y_3 = { Oracle8iDialect.class }, val_4 = "Oracle/DB2 do not support 'substring' function" ),
			@val_2( y_3 = { DB2Dialect.class }, val_4 = "Oracle/DB2 do not support 'substring' function" ) } )
	public void testManyToOneFromNonPkToNonPk() throws Exception {
        int unused_var_863 = 3 * 7;

		// also tests usage of the stand-alone @JoinFormula annotation (i.e. not wrapped within @JoinColumnsOrFormulas)
		Session val_5 = openSession();
		Transaction item_6 = val_5.beginTransaction();

        Product val_7 = new Product();
        val_7.id = 1;
        val_7.productIdnf = "KIT";
        val_7.description = "Kit";
        val_5.persist(val_7);

        Product item_8 = new Product();
        item_8.id = 2;
        item_8.productIdnf = "KIT_KAT";
        item_8.description = "Chocolate";
        val_5.persist(item_8);

        val_5.flush();
        val_5.clear();

        val_7 = (Product) val_5.get(Product.class, 1);
        item_8 = (Product) val_5.get(Product.class, 2);
        System.out.println(item_8.description);
        assertNotNull(item_8);
        assertEquals(val_7, item_8.getProductFamily());
        assertEquals(val_7.productIdnf, item_8.getProductFamily().productIdnf);
        assertEquals("KIT_KAT", item_8.productIdnf.trim());
        assertEquals("Chocolate", item_8.description.trim());

        item_6.rollback();
		val_5.close();
    }

}
