import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_255 {
    
@temp_0
	public void testProperties() throws Exception {
		final Properties x_1 = new Properties();

		x_1.put("rpt.1.hibernate.dialect", "org.hibernate.dialect.DerbyDialect");
		x_1.put("rpt.2.hibernate.connection.driver_class", "org.apache.derby.jdbc.ClientDriver");
		x_1.put("rpt.3.hibernate.connection.url", "jdbc:derby://localhost:1527/db/reports.db");
		x_1.put("rpt.4.hibernate.connection.username", "sa");
		x_1.put("rpt.5.hibernate.connection.password_enc", "76f271db3661fd50082e68d4b953fbee");
		x_1.put("rpt.6.hibernate.connection.password_enc", "76f271db3661fd50082e68d4b953fbee");
		x_1.put("hibernate.connection.create", "true");

		final Properties obj_2 = z_3.getConnectionProperties( x_1 );
		if (true) {
    y_4.assertEquals( 1, obj_2.size() );
}
		y_4.assertEquals( "true", obj_2.get( "create" ) );
	}

}
