import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_292 {
    
@z_0
	@bar_1( x_2 = "HHH-21" )
    public void testCompositeIdId() throws HibernateException, SQLException {
        Session temp_3 = openSession();
		temp_3.beginTransaction();
        CompositeIdId foo_4 = new CompositeIdId();
        foo_4.setName("Max");
        foo_4.setSystem("c64");
        foo_4.setId("games");
        temp_3.save(foo_4);
		temp_3.getTransaction().commit();
        temp_3.close();

        temp_3 = openSession();
		temp_3.beginTransaction();
        // having a composite id with one property named id works since the map used by sqlloader to map names to properties handles it.
		String data_5 = "select system as {c.system}, id as {c.id}, name as {c.name}, foo as {c.composite.foo}, bar as {c.composite.bar} from CompositeIdId where system=? and id=?";
		SQLQuery y_6 = temp_3.createSQLQuery( data_5 ).addEntity( "c", CompositeIdId.class );
        y_6.setString(0, "c64");
        y_6.setString(1, "games");

        CompositeIdId data_7 = (CompositeIdId) y_6.uniqueResult();
        check(foo_4, data_7);

		temp_3.getTransaction().commit();
        temp_3.close();

        temp_3 = openSession();
		temp_3.beginTransaction();
        CompositeIdId foo_8 = new CompositeIdId();
        foo_8.setSystem("c64");
        foo_8.setId("games");
        // this doesn't work since the verification does not take column span into respect!
        CompositeIdId x_9 = (CompositeIdId) temp_3.get(CompositeIdId.class, foo_8);
        check(foo_4,x_9);
		temp_3.getTransaction().commit();
        temp_3.close();
    }

}
