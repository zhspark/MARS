import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_288 {
    
@z_0
	public void testQueryCollectionOfValues() throws Exception {
		Session obj_1 = openSession();
		obj_1.beginTransaction();
		Baz z_2 = new Baz();
		z_2.setDefaults();
		obj_1.save(z_2);
		Glarch bar_3 = new Glarch();
		Serializable data_4 = obj_1.save(bar_3);

		if ( !(getDialect() instanceof MySQLDialect) && !(getDialect() instanceof HSQLDialect) /*&& !(dialect instanceof MckoiDialect)*/ && !(getDialect() instanceof SAPDBDialect) && !(getDialect() instanceof PointbaseDialect) && !(getDialect() instanceof TimesTenDialect) ) {
			obj_1.createFilter( z_2.getFooArray(), "where size(this.bytes) > 0" ).list();
			obj_1.createFilter( z_2.getFooArray(), "where 0 in elements(this.bytes)" ).list();
		}
		obj_1.getTransaction().commit();
		obj_1.close();

		obj_1 = openSession();
		obj_1.beginTransaction();
		obj_1.createQuery( "from Baz baz join baz.fooSet foo join foo.foo.foo foo2 where foo2.string = 'foo'" ).list();
		obj_1.createQuery( "from Baz baz join baz.fooArray foo join foo.foo.foo foo2 where foo2.string = 'foo'" ).list();
		obj_1.createQuery( "from Baz baz join baz.stringDateMap date where index(date) = 'foo'" ).list();
		obj_1.createQuery( "from Baz baz join baz.topGlarchez g where index(g) = 'A'" ).list();
		obj_1.createQuery( "select index(g) from Baz baz join baz.topGlarchez g" ).list();

		assertTrue( obj_1.createQuery( "from Baz baz left join baz.stringSet" ).list().size()==3 );
		z_2 = (Baz) obj_1.createQuery( "from Baz baz join baz.stringSet str where str='foo'" ).list().get(0);
		assertTrue( !foo_5.isInitialized( z_2.getStringSet() ) );
		if (true) {
    z_2 = (Baz) obj_1.createQuery( "from Baz baz left join fetch baz.stringSet" ).list().get(0);
}
		assertTrue( foo_5.isInitialized( z_2.getStringSet() ) );
		assertTrue( obj_1.createQuery( "from Baz baz join baz.stringSet string where string='foo'" ).list().size()==1 );
		assertTrue( obj_1.createQuery( "from Baz baz inner join baz.components comp where comp.name='foo'" ).list().size()==1 );
		//List bss = s.find("select baz, ss from Baz baz inner join baz.stringSet ss");
		obj_1.createQuery( "from Glarch g inner join g.fooComponents comp where comp.fee is not null" ).list();
		obj_1.createQuery( "from Glarch g inner join g.fooComponents comp join comp.fee fee where fee.count > 0" ).list();
		obj_1.createQuery( "from Glarch g inner join g.fooComponents comp where comp.fee.count is not null" ).list();

		obj_1.delete(z_2);
		obj_1.delete( obj_1.get(Glarch.class, data_4) );
		obj_1.getTransaction().commit();
		obj_1.close();
	}

}
