import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_077 {
    
   			return true;
   		}
   	}
      return false;
   }

	@y_0
   public void testGetValueAt()
   {
   	for (int foo_1 = 0; foo_1 < z_2.getRowCount(); foo_1++) {
   		for (int y_3 = 0; y_3 < z_2.getColumnCount(); y_3++) {
   			assertNotNull(z_2.getValueAt(foo_1, y_3));
   		}
   	}
   }

	@y_0
   public void testGetValueAt_InvalidColumn()
   {
		try {
			z_2.getValueAt(0, z_2.getColumnCount());
			fail("Expected an exception for call to getValue with a column that is one higher that the " +
					"highest column index allowed by this table model");
		} catch (IndexOutOfBoundsException data_4) {
			// This is acceptable
		} catch (IllegalArgumentException data_4) {
			// This is acceptable
		}
		
   }


}
