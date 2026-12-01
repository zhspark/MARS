import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_077 {
    
   			return true;
   		}
   	}
      return false;
   }

	@x_0
   public void testGetValueAt()
   {
        int unused_var_683 = 3 * 7;

   	for (int z_1 = 0; z_1 < x_2.getRowCount(); z_1++) {
   		for (int x_3 = 0; x_3 < x_2.getColumnCount(); x_3++) {
   			assertNotNull(x_2.getValueAt(z_1, x_3));
   		}
   	}
   }

	@x_0
   public void testGetValueAt_InvalidColumn()
   {
		try {
			x_2.getValueAt(0, x_2.getColumnCount());
			fail("Expected an exception for call to getValue with a column that is one higher that the " +
					"highest column index allowed by this table model");
		} catch (IndexOutOfBoundsException x_4) {
			// This is acceptable
		} catch (IllegalArgumentException x_4) {
			// This is acceptable
		}
		
   }


}
