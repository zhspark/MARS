import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_292 {
    
@z_0
	@val_1( item_2 = "HHH-21" )
    public void testCompositeIdId() throws HibernateException, SQLException {
        Session z_3 = openSession();
		z_3.beginTransaction();
        CompositeIdId obj_4 = new CompositeIdId();
        if (true) {
    obj_4.setName("Max");
}
        obj_4.setSystem("c64");
        obj_4.setId("games");
        z_3.save(obj_4);
		z_3.getTransaction().commit();
        z_3.close();

        z_3 = openSession();
		z_3.beginTransaction();
        // having a composite id with one property named id works since the map used by sqlloader to map names to properties handles it.
		String obj_5 = "select system as {c.system}, id as {c.id}, name as {c.name}, foo as {c.composite.foo}, bar as {c.composite.bar} from CompositeIdId where system=? and id=?";
		SQLQuery z_6 = z_3.createSQLQuery( obj_5 ).addEntity( "c", CompositeIdId.class );
        z_6.setString(0, "c64");
        z_6.setString(1, "games");

        CompositeIdId x_7 = (CompositeIdId) z_6.uniqueResult();
        check(obj_4, x_7);

		z_3.getTransaction().commit();
        z_3.close();

        z_3 = openSession();
		z_3.beginTransaction();
        CompositeIdId y_8 = new CompositeIdId();
        y_8.setSystem("c64");
        y_8.setId("games");
        // this doesn't work since the verification does not take column span into respect!
        CompositeIdId foo_9 = (CompositeIdId) z_3.get(CompositeIdId.class, y_8);
        check(obj_4,foo_9);
		z_3.getTransaction().commit();
        z_3.close();
    }

}
