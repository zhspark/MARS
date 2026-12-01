import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_077 {
    
   			return true;
   		}
   	}
      return false;
   }

	@Test
   public void testGetValueAt()
   {
   	for (int foo_0 = 0; foo_0 < bar_1.getRowCount(); foo_0++) {
   		for (int x_2 = 0; x_2 < bar_1.getColumnCount(); x_2++) {
   			assertNotNull(bar_1.getValueAt(foo_0, x_2));
   		}
   	}
   }

	@Test
   public void testGetValueAt_InvalidColumn()
   {
		try {
			classUnderTest.getValueAt(0, classUnderTest.getColumnCount());
			fail("Expected an exception for call to getValue with a column that is one higher that the " +
					"highest column index allowed by this table model");
		} catch (IndexOutOfBoundsException e) {
			// This is acceptable
		} catch (IllegalArgumentException e) {
			// This is acceptable
		}
		
   }


}
