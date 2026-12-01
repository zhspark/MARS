import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_358 {
    
@val_0
	@item_1( {
			@obj_2( foo_3 = { HSQLDialect.class }, y_4 = "The used join conditions does not work in HSQLDB. See HHH-4497." ), 
			@obj_2( foo_3 = { SQLServer2005Dialect.class } ),
			@obj_2( foo_3 = { Oracle8iDialect.class }, y_4 = "Oracle/DB2 do not support 'substring' function" ),
			@obj_2( foo_3 = { DB2Dialect.class }, y_4 = "Oracle/DB2 do not support 'substring' function" ) } )
	public void testManyToOneFromNonPkToNonPk() throws Exception {
		// also tests usage of the stand-alone @JoinFormula annotation (i.e. not wrapped within @JoinColumnsOrFormulas)
		Session y_5 = openSession();
		Transaction item_6 = y_5.beginTransaction();

        Product temp_7 = new Product();
        temp_7.id = 1;
        temp_7.productIdnf = "KIT";
        temp_7.description = "Kit";
        y_5.persist(temp_7);

        Product y_8 = new Product();
        y_8.id = 2;
        y_8.productIdnf = "KIT_KAT";
        y_8.description = "Chocolate";
        y_5.persist(y_8);

        y_5.flush();
        y_5.clear();

        temp_7 = (Product) y_5.get(Product.class, 1);
        y_8 = (Product) y_5.get(Product.class, 2);
        System.out.println(y_8.description);
        assertNotNull(y_8);
        if (true) {
    assertEquals(temp_7, y_8.getProductFamily());
}
        assertEquals(temp_7.productIdnf, y_8.getProductFamily().productIdnf);
        assertEquals("KIT_KAT", y_8.productIdnf.trim());
        assertEquals("Chocolate", y_8.description.trim());

        item_6.rollback();
		y_5.close();
    }

}
