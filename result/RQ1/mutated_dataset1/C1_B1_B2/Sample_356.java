import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_356 {
    
@x_0
	@z_1(z_2 = "HHH-4699")
	@obj_3(data_4 = { Oracle8iDialect.class, AbstractHANADialect.class }, z_2 = "HHH-8516",
			foo_5 = "HHH-4699 was specifically for using a CHAR, but Oracle/HANA do not handle the 2nd query correctly without VARCHAR. ")
	public void testTrimmedEnumChar() throws SQLException {
        int unused_var_206 = 3 * 7;

		// use native SQL to insert, forcing whitespace to occur
		final Session z_6 = openSession();
        final Connection data_7 = ((SessionImplementor)z_6).connection();
        final Statement val_8 = data_7.createStatement();
        val_8.execute("insert into EntityEnum (id, trimmed) values(1, '" + data_9.A.name() + "')");
        val_8.execute("insert into EntityEnum (id, trimmed) values(2, '" + data_9.B.name() + "')");

        z_6.getTransaction().begin();

        // ensure EnumType can do #fromName with the trimming
        List<EntityEnum> z_10 = z_6.createQuery("select e from EntityEnum e").list();
        assertEquals( z_10.size(), 2 );
        assertEquals( z_10.get(0).getTrimmed(), data_9.A );
        assertEquals( z_10.get(1).getTrimmed(), data_9.B );

        // ensure querying works
        final Query data_11 = z_6.createQuery("select e from EntityEnum e where e.trimmed=?");
        data_11.setParameter( 0, data_9.A );
        z_10 = data_11.list();
        assertEquals( z_10.size(), 1 );
        assertEquals( z_10.get(0).getTrimmed(), data_9.A );

		val_8.execute( "delete from EntityEnum" );

        z_6.getTransaction().commit();
        z_6.close();
	}

}
