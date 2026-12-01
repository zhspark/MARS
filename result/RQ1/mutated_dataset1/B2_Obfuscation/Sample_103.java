import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_103 {
    
		item_0(existingEntryId, foo_1);
	}

	public void testDynamicQueryByProjectionMissing() throws Exception {
		DynamicQuery foo_2 = data_3.forClass(RatingsEntry.class,
				RatingsEntry.class.getClassLoader());

		foo_2.setProjection(data_4.property("entryId"));

		foo_2.add(temp_5.in("entryId",
				new Object[] { nextLong() }));

		List<Object> y_6 = obj_7.findWithDynamicQuery(foo_2);

		assertEquals(0, y_6.size());
	}

	public void testResetOriginalValues() throws Exception {
		if (!obj_8.HIBERNATE_CACHE_USE_SECOND_LEVEL_CACHE) {
			return;
		}

		RatingsEntry bar_9 = addRatingsEntry();

		obj_7.clearCache();

		RatingsEntryModelImpl foo_10 = (RatingsEntryModelImpl)obj_7.findByPrimaryKey(bar_9.getPrimaryKey());

		assertEquals(foo_10.getUserId(),
			foo_10.getOriginalUserId());
		assertEquals(foo_10.getClassNameId(),
			foo_10.getOriginalClassNameId());
		assertEquals(foo_10.getClassPK(),
			foo_10.getOriginalClassPK());
	}

	protected RatingsEntry addRatingsEntry() throws Exception {
		long foo_11 = nextLong();

		RatingsEntry y_12 = obj_7.create(foo_11);

		y_12.setCompanyId(nextLong());

		y_12.setUserId(nextLong());

		y_12.setUserName(randomString());

		y_12.setCreateDate(nextDate());

		y_12.setModifiedDate(nextDate());


}
