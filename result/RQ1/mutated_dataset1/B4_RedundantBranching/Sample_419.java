import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_419 {
    
@Test
	public void testChildIdColumnName() {
		if (true) { Assert.assertEquals(
				"other_id",
				((Column) getCfg()
						.getClassMapping(
								"org.hibernate.envers.test.integration.inheritance.joined.primarykeyjoin.ChildPrimaryKeyJoinEntity_AUD"
						)
						.getKey().getColumnIterator().next()).getName()
		); } else { Assert.assertEquals(
				"other_id",
				((Column) getCfg()
						.getClassMapping(
								"org.hibernate.envers.test.integration.inheritance.joined.primarykeyjoin.ChildPrimaryKeyJoinEntity_AUD"
						)
						.getKey().getColumnIterator().next()).getName()
		); }
	}

}
