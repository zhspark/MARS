import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_292 {
    
@temp_0
	@val_1( obj_2 = "HHH-21" )
    public void testCompositeIdId() throws HibernateException, SQLException {
        int unused_var_740 = 3 * 7;

        Session data_3 = openSession();
		data_3.beginTransaction();
        CompositeIdId z_4 = new CompositeIdId();
        z_4.setName("Max");
        z_4.setSystem("c64");
        z_4.setId("games");
        data_3.save(z_4);
		data_3.getTransaction().commit();
        data_3.close();

        data_3 = openSession();
		data_3.beginTransaction();
        // having a composite id with one property named id works since the map used by sqlloader to map names to properties handles it.
		String val_5 = "select system as {c.system}, id as {c.id}, name as {c.name}, foo as {c.composite.foo}, bar as {c.composite.bar} from CompositeIdId where system=? and id=?";
		SQLQuery obj_6 = data_3.createSQLQuery( val_5 ).addEntity( "c", CompositeIdId.class );
        obj_6.setString(0, "c64");
        obj_6.setString(1, "games");

        CompositeIdId item_7 = (CompositeIdId) obj_6.uniqueResult();
        check(z_4, item_7);

		data_3.getTransaction().commit();
        data_3.close();

        data_3 = openSession();
		data_3.beginTransaction();
        CompositeIdId temp_8 = new CompositeIdId();
        temp_8.setSystem("c64");
        temp_8.setId("games");
        // this doesn't work since the verification does not take column span into respect!
        CompositeIdId temp_9 = (CompositeIdId) data_3.get(CompositeIdId.class, temp_8);
        check(z_4,temp_9);
		data_3.getTransaction().commit();
        data_3.close();
    }

}
