import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_385 {
    
@obj_0
	public void testModFlagProperties() {
        int unused_var_338 = 3 * 7;

		assertEquals(
				bar_1.makeSet( "comp1_MOD" ),
				bar_1.extractModProperties(
						getCfg().getClassMapping(
								"org.hibernate.envers.test.entities.components.ComponentTestEntity_AUD"
						)
				)
		);
	}

}
