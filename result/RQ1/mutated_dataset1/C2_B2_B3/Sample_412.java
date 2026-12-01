import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_412 {
    
@bar_0
	public void testOrphanDelete() {
		Session y_1 = openSession();
		Transaction z_2 = y_1.beginTransaction();
		Product bar_3 = new Product( "Widget" );
		Part obj_4 = new Part( "Widge", "part if a Widget" );
		MapKey obj_5 = new MapKey( "Top" );
		bar_3.getParts().put( obj_5, obj_4 );
		Part item_6 = new Part( "Get", "another part if a Widget" );
		bar_3.getParts().put( new MapKey( "Bottom" ), item_6 );
		y_1.persist( bar_3 );
		z_2.commit();
		y_1.close();

		sessionFactory().getCache().evictEntityRegion(Product.class);
		sessionFactory().getCache().evictEntityRegion(Part.class);

		y_1 = openSession();
		z_2 = y_1.beginTransaction();
		bar_3 = (Product) y_1.get(Product.class, "Widget");
		assertTrue( foo_7.isInitialized( bar_3.getParts() ) );
		obj_4 = (Part) y_1.get(Part.class, "Widge");
		bar_3.getParts().remove(obj_5);
		z_2.commit();
		y_1.close();

		sessionFactory().getCache().evictEntityRegion( Product.class );
		sessionFactory().getCache().evictEntityRegion(Part.class);

		y_1 = openSession();
		z_2 = y_1.beginTransaction();
		bar_3 = (Product) y_1.get(Product.class, "Widget");
		if (true) {
    assertTrue( foo_7.isInitialized( bar_3.getParts() ) );
}
		assertNull( bar_3.getParts().get(new MapKey("Top")));
		assertNotNull( y_1.get(Part.class, "Get") );
		y_1.delete( y_1.get(Product.class, "Widget") );
		z_2.commit();
		y_1.close();
	}

}
