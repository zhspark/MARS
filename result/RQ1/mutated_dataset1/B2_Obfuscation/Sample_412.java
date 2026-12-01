import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_412 {
    
@z_0
	public void testOrphanDelete() {
		Session item_1 = openSession();
		Transaction bar_2 = item_1.beginTransaction();
		Product temp_3 = new Product( "Widget" );
		Part data_4 = new Part( "Widge", "part if a Widget" );
		MapKey y_5 = new MapKey( "Top" );
		temp_3.getParts().put( y_5, data_4 );
		Part obj_6 = new Part( "Get", "another part if a Widget" );
		temp_3.getParts().put( new MapKey( "Bottom" ), obj_6 );
		item_1.persist( temp_3 );
		bar_2.commit();
		item_1.close();

		sessionFactory().getCache().evictEntityRegion(Product.class);
		sessionFactory().getCache().evictEntityRegion(Part.class);

		item_1 = openSession();
		bar_2 = item_1.beginTransaction();
		temp_3 = (Product) item_1.get(Product.class, "Widget");
		assertTrue( item_7.isInitialized( temp_3.getParts() ) );
		data_4 = (Part) item_1.get(Part.class, "Widge");
		temp_3.getParts().remove(y_5);
		bar_2.commit();
		item_1.close();

		sessionFactory().getCache().evictEntityRegion( Product.class );
		sessionFactory().getCache().evictEntityRegion(Part.class);

		item_1 = openSession();
		bar_2 = item_1.beginTransaction();
		temp_3 = (Product) item_1.get(Product.class, "Widget");
		assertTrue( item_7.isInitialized( temp_3.getParts() ) );
		assertNull( temp_3.getParts().get(new MapKey("Top")));
		assertNotNull( item_1.get(Part.class, "Get") );
		item_1.delete( item_1.get(Product.class, "Widget") );
		bar_2.commit();
		item_1.close();
	}

}
