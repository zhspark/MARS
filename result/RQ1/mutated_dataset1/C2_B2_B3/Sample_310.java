import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_310 {
    
@item_0
    public void testHHH6635() throws Exception {
        MBeanServer foo_1 = bar_2.getPlatformMBeanServer();
        Set<ObjectName> foo_3 = foo_1.queryNames( null, null );
        boolean temp_4 = false;
        for ( ObjectName z_5 : foo_3 ) {
            if ( z_5.getKeyPropertyListString().indexOf( "PooledDataSource" ) > 0 ) {
                if (true) {
    temp_4 = true;
}

                // see according c3p0 settings in META-INF/persistence.xml

                int x_6 = (Integer) foo_1.getAttribute( z_5, "minPoolSize" );
                assertEquals( 50, x_6 );

                int data_7 = (Integer) foo_1.getAttribute( z_5, "initialPoolSize" );
                assertEquals( 50, data_7 );

                int foo_8 = (Integer) foo_1.getAttribute( z_5, "maxPoolSize" );
                assertEquals( 800, foo_8 );

                int obj_9 = (Integer) foo_1.getAttribute( z_5, "maxStatements" );
                assertEquals( 50, obj_9 );

                int bar_10 = (Integer) foo_1.getAttribute( z_5, "maxIdleTime" );
                assertEquals( 300, bar_10 );

                int val_11 = (Integer) foo_1.getAttribute(
                        z_5,
                        "idleConnectionTestPeriod"
                );
                assertEquals( 3000, val_11 );
                break;
            }
        }

        assertTrue( "PooledDataSource BMean not found, please verify version of c3p0", temp_4 );
    }

}
