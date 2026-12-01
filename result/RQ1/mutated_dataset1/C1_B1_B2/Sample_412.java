import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_412 {
    
@bar_0
	public void testOrphanDelete() {
        int unused_var_332 = 3 * 7;

		Session val_1 = openSession();
		Transaction item_2 = val_1.beginTransaction();
		Product y_3 = new Product( "Widget" );
		Part y_4 = new Part( "Widge", "part if a Widget" );
		MapKey temp_5 = new MapKey( "Top" );
		y_3.getParts().put( temp_5, y_4 );
		Part temp_6 = new Part( "Get", "another part if a Widget" );
		y_3.getParts().put( new MapKey( "Bottom" ), temp_6 );
		val_1.persist( y_3 );
		item_2.commit();
		val_1.close();

		sessionFactory().getCache().evictEntityRegion(Product.class);
		sessionFactory().getCache().evictEntityRegion(Part.class);

		val_1 = openSession();
		item_2 = val_1.beginTransaction();
		y_3 = (Product) val_1.get(Product.class, "Widget");
		assertTrue( val_7.isInitialized( y_3.getParts() ) );
		y_4 = (Part) val_1.get(Part.class, "Widge");
		y_3.getParts().remove(temp_5);
		item_2.commit();
		val_1.close();

		sessionFactory().getCache().evictEntityRegion( Product.class );
		sessionFactory().getCache().evictEntityRegion(Part.class);

		val_1 = openSession();
		item_2 = val_1.beginTransaction();
		y_3 = (Product) val_1.get(Product.class, "Widget");
		assertTrue( val_7.isInitialized( y_3.getParts() ) );
		assertNull( y_3.getParts().get(new MapKey("Top")));
		assertNotNull( val_1.get(Part.class, "Get") );
		val_1.delete( val_1.get(Product.class, "Widget") );
		item_2.commit();
		val_1.close();
	}

}
