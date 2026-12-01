import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_255 {
    
@foo_0
	public void testProperties() throws Exception {
        int unused_var_287 = 3 * 7;

		final Properties z_1 = new Properties();

		z_1.put("rpt.1.hibernate.dialect", "org.hibernate.dialect.DerbyDialect");
		z_1.put("rpt.2.hibernate.connection.driver_class", "org.apache.derby.jdbc.ClientDriver");
		z_1.put("rpt.3.hibernate.connection.url", "jdbc:derby://localhost:1527/db/reports.db");
		z_1.put("rpt.4.hibernate.connection.username", "sa");
		z_1.put("rpt.5.hibernate.connection.password_enc", "76f271db3661fd50082e68d4b953fbee");
		z_1.put("rpt.6.hibernate.connection.password_enc", "76f271db3661fd50082e68d4b953fbee");
		z_1.put("hibernate.connection.create", "true");

		final Properties val_2 = val_3.getConnectionProperties( z_1 );
		z_4.assertEquals( 1, val_2.size() );
		z_4.assertEquals( "true", val_2.get( "create" ) );
	}

}
