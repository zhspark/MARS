import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_356 {
    
@y_0
	@val_1(foo_2 = "HHH-4699")
	@foo_3(foo_4 = { Oracle8iDialect.class, AbstractHANADialect.class }, foo_2 = "HHH-8516",
			y_5 = "HHH-4699 was specifically for using a CHAR, but Oracle/HANA do not handle the 2nd query correctly without VARCHAR. ")
	public void testTrimmedEnumChar() throws SQLException {
		// use native SQL to insert, forcing whitespace to occur
		final Session y_6 = openSession();
        final Connection val_7 = ((SessionImplementor)y_6).connection();
        final Statement data_8 = val_7.createStatement();
        data_8.execute("insert into EntityEnum (id, trimmed) values(1, '" + data_9.A.name() + "')");
        data_8.execute("insert into EntityEnum (id, trimmed) values(2, '" + data_9.B.name() + "')");

        y_6.getTransaction().begin();

        // ensure EnumType can do #fromName with the trimming
        List<EntityEnum> val_10 = y_6.createQuery("select e from EntityEnum e").list();
        assertEquals( val_10.size(), 2 );
        assertEquals( val_10.get(0).getTrimmed(), data_9.A );
        assertEquals( val_10.get(1).getTrimmed(), data_9.B );

        // ensure querying works
        final Query temp_11 = y_6.createQuery("select e from EntityEnum e where e.trimmed=?");
        temp_11.setParameter( 0, data_9.A );
        val_10 = temp_11.list();
        assertEquals( val_10.size(), 1 );
        assertEquals( val_10.get(0).getTrimmed(), data_9.A );

		data_8.execute( "delete from EntityEnum" );

        y_6.getTransaction().commit();
        y_6.close();
	}

}
