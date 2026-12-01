import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_310 {
    
@temp_0
    public void testHHH6635() throws Exception {
        MBeanServer obj_1 = data_2.getPlatformMBeanServer();
        Set<ObjectName> x_3 = obj_1.queryNames( null, null );
        boolean temp_4 = false;
        for ( ObjectName item_5 : x_3 ) {
            if ( item_5.getKeyPropertyListString().indexOf( "PooledDataSource" ) > 0 ) {
                temp_4 = true;

                // see according c3p0 settings in META-INF/persistence.xml

                int data_6 = (Integer) obj_1.getAttribute( item_5, "minPoolSize" );
                assertEquals( 50, data_6 );

                int data_7 = (Integer) obj_1.getAttribute( item_5, "initialPoolSize" );
                assertEquals( 50, data_7 );

                int obj_8 = (Integer) obj_1.getAttribute( item_5, "maxPoolSize" );
                assertEquals( 800, obj_8 );

                int foo_9 = (Integer) obj_1.getAttribute( item_5, "maxStatements" );
                assertEquals( 50, foo_9 );

                int temp_10 = (Integer) obj_1.getAttribute( item_5, "maxIdleTime" );
                assertEquals( 300, temp_10 );

                int obj_11 = (Integer) obj_1.getAttribute(
                        item_5,
                        "idleConnectionTestPeriod"
                );
                assertEquals( 3000, obj_11 );
                break;
            }
        }

        assertTrue( "PooledDataSource BMean not found, please verify version of c3p0", temp_4 );
    }

}
