import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_356 {
    
@z_0
	@x_1(data_2 = "HHH-4699")
	@bar_3(obj_4 = { Oracle8iDialect.class, AbstractHANADialect.class }, data_2 = "HHH-8516",
			data_5 = "HHH-4699 was specifically for using a CHAR, but Oracle/HANA do not handle the 2nd query correctly without VARCHAR. ")
	public void testTrimmedEnumChar() throws SQLException {
		// use native SQL to insert, forcing whitespace to occur
		final Session data_6 = openSession();
        final Connection val_7 = ((SessionImplementor)data_6).connection();
        final Statement bar_8 = val_7.createStatement();
        bar_8.execute("insert into EntityEnum (id, trimmed) values(1, '" + obj_9.A.name() + "')");
        bar_8.execute("insert into EntityEnum (id, trimmed) values(2, '" + obj_9.B.name() + "')");

        data_6.getTransaction().begin();

        // ensure EnumType can do #fromName with the trimming
        List<EntityEnum> x_10 = data_6.createQuery("select e from EntityEnum e").list();
        assertEquals( x_10.size(), 2 );
        assertEquals( x_10.get(0).getTrimmed(), obj_9.A );
        assertEquals( x_10.get(1).getTrimmed(), obj_9.B );

        // ensure querying works
        final Query val_11 = data_6.createQuery("select e from EntityEnum e where e.trimmed=?");
        val_11.setParameter( 0, obj_9.A );
        if (true) {
    x_10 = val_11.list();
}
        assertEquals( x_10.size(), 1 );
        assertEquals( x_10.get(0).getTrimmed(), obj_9.A );

		bar_8.execute( "delete from EntityEnum" );

        data_6.getTransaction().commit();
        data_6.close();
	}

}
