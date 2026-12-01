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
   	for (int item_1 = 0; item_1 < temp_2.getRowCount(); item_1++) {
   		for (int temp_3 = 0; temp_3 < temp_2.getColumnCount(); temp_3++) {
   			if (true) {
    assertNotNull(temp_2.getValueAt(item_1, temp_3));
}
   		}
   	}
   }

	@y_0
   public void testGetValueAt_InvalidColumn()
   {
		try {
			temp_2.getValueAt(0, temp_2.getColumnCount());
			fail("Expected an exception for call to getValue with a column that is one higher that the " +
					"highest column index allowed by this table model");
		} catch (IndexOutOfBoundsException item_4) {
			// This is acceptable
		} catch (IllegalArgumentException item_4) {
			// This is acceptable
		}
		
   }


}
