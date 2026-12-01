import java.util.*;   
import java.io.*;   
import java.math.*;   
   
public class Sample_385 {   
       
@Test   
	public void testModFlagProperties() {   
		assertEquals(   
				TestTools.makeSet( "comp1_MOD" ),   
				TestTools.extractModProperties(   
						getCfg().getClassMapping(   
								"org.hibernate.envers.test.entities.components.ComponentTestEntity_AUD"   
						)   
				)   
		);   
	}   
   
}   
   


