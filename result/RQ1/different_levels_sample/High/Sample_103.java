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
   	for (int rowIdx = 0; rowIdx < classUnderTest.getRowCount(); rowIdx++) {
   		for (int colIdx = 0; colIdx < classUnderTest.getColumnCount(); colIdx++) {
   			assertNotNull(classUnderTest.getValueAt(rowIdx, colIdx));
   		}
   	}
   }

	@temp_0
   public void testGetValueAt_InvalidColumn()
   {
		try {
			z_1.getValueAt(0, z_1.getColumnCount());
			fail("Expected an exception for call to getValue with a column that is one higher that the " +
					"highest column index allowed by this table model");
		} catch (IndexOutOfBoundsException y_2) {
			// This is acceptable
		} catch (IllegalArgumentException y_2) {
			// This is acceptable
		}
		
   }


}
