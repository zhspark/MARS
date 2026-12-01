import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_310 {
    
@data_0
    public void testHHH6635() throws Exception {
        int unused_var_284 = 3 * 7;

        MBeanServer obj_1 = item_2.getPlatformMBeanServer();
        Set<ObjectName> temp_3 = obj_1.queryNames( null, null );
        boolean foo_4 = false;
        for ( ObjectName val_5 : temp_3 ) {
            if ( val_5.getKeyPropertyListString().indexOf( "PooledDataSource" ) > 0 ) {
                foo_4 = true;

                // see according c3p0 settings in META-INF/persistence.xml

                int temp_6 = (Integer) obj_1.getAttribute( val_5, "minPoolSize" );
                assertEquals( 50, temp_6 );

                int data_7 = (Integer) obj_1.getAttribute( val_5, "initialPoolSize" );
                assertEquals( 50, data_7 );

                int obj_8 = (Integer) obj_1.getAttribute( val_5, "maxPoolSize" );
                assertEquals( 800, obj_8 );

                int bar_9 = (Integer) obj_1.getAttribute( val_5, "maxStatements" );
                assertEquals( 50, bar_9 );

                int val_10 = (Integer) obj_1.getAttribute( val_5, "maxIdleTime" );
                assertEquals( 300, val_10 );

                int data_11 = (Integer) obj_1.getAttribute(
                        val_5,
                        "idleConnectionTestPeriod"
                );
                assertEquals( 3000, data_11 );
                break;
            }
        }

        assertTrue( "PooledDataSource BMean not found, please verify version of c3p0", foo_4 );
    }

}
