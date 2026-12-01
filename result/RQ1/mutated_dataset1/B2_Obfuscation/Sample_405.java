import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_405 {
    
@x_0
	public void testRevisionsCounts() {
		assertEquals(
				bar_1.asList( 1, 2, 3, 4 ), getAuditReader().getRevisions(
				ChildIndexedListJoinColumnBidirectionalRefIngEntity.class,
				temp_2
		)
		);
		assertEquals(
				bar_1.asList( 1, 2, 4 ), getAuditReader().getRevisions(
				ChildIndexedListJoinColumnBidirectionalRefIngEntity.class,
				bar_3
		)
		);

		assertEquals(
				bar_1.asList( 1, 3, 4 ), getAuditReader().getRevisions(
				ParentOwnedIndexedListJoinColumnBidirectionalRefEdEntity.class,
				data_4
		)
		);
		assertEquals(
				bar_1.asList( 1, 2, 4 ), getAuditReader().getRevisions(
				ParentOwnedIndexedListJoinColumnBidirectionalRefEdEntity.class,
				obj_5
		)
		);
		assertEquals(
				bar_1.asList( 1, 2, 3, 4 ), getAuditReader().getRevisions(
				ParentOwnedIndexedListJoinColumnBidirectionalRefEdEntity.class,
				obj_6
		)
		);
	}

}
