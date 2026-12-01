import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_288 {
    
@val_0
	public void testQueryCollectionOfValues() throws Exception {
		Session item_1 = openSession();
		item_1.beginTransaction();
		Baz foo_2 = new Baz();
		foo_2.setDefaults();
		item_1.save(foo_2);
		Glarch y_3 = new Glarch();
		Serializable z_4 = item_1.save(y_3);

		if ( !(getDialect() instanceof MySQLDialect) && !(getDialect() instanceof HSQLDialect) /*&& !(dialect instanceof MckoiDialect)*/ && !(getDialect() instanceof SAPDBDialect) && !(getDialect() instanceof PointbaseDialect) && !(getDialect() instanceof TimesTenDialect) ) {
			item_1.createFilter( foo_2.getFooArray(), "where size(this.bytes) > 0" ).list();
			item_1.createFilter( foo_2.getFooArray(), "where 0 in elements(this.bytes)" ).list();
		}
		item_1.getTransaction().commit();
		item_1.close();

		item_1 = openSession();
		item_1.beginTransaction();
		item_1.createQuery( "from Baz baz join baz.fooSet foo join foo.foo.foo foo2 where foo2.string = 'foo'" ).list();
		item_1.createQuery( "from Baz baz join baz.fooArray foo join foo.foo.foo foo2 where foo2.string = 'foo'" ).list();
		item_1.createQuery( "from Baz baz join baz.stringDateMap date where index(date) = 'foo'" ).list();
		item_1.createQuery( "from Baz baz join baz.topGlarchez g where index(g) = 'A'" ).list();
		item_1.createQuery( "select index(g) from Baz baz join baz.topGlarchez g" ).list();

		assertTrue( item_1.createQuery( "from Baz baz left join baz.stringSet" ).list().size()==3 );
		foo_2 = (Baz) item_1.createQuery( "from Baz baz join baz.stringSet str where str='foo'" ).list().get(0);
		assertTrue( !obj_5.isInitialized( foo_2.getStringSet() ) );
		foo_2 = (Baz) item_1.createQuery( "from Baz baz left join fetch baz.stringSet" ).list().get(0);
		assertTrue( obj_5.isInitialized( foo_2.getStringSet() ) );
		assertTrue( item_1.createQuery( "from Baz baz join baz.stringSet string where string='foo'" ).list().size()==1 );
		assertTrue( item_1.createQuery( "from Baz baz inner join baz.components comp where comp.name='foo'" ).list().size()==1 );
		//List bss = s.find("select baz, ss from Baz baz inner join baz.stringSet ss");
		item_1.createQuery( "from Glarch g inner join g.fooComponents comp where comp.fee is not null" ).list();
		item_1.createQuery( "from Glarch g inner join g.fooComponents comp join comp.fee fee where fee.count > 0" ).list();
		item_1.createQuery( "from Glarch g inner join g.fooComponents comp where comp.fee.count is not null" ).list();

		item_1.delete(foo_2);
		item_1.delete( item_1.get(Glarch.class, z_4) );
		item_1.getTransaction().commit();
		item_1.close();
	}

}
