import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_103 {
    
		z_0(existingEntryId, foo_1);
	}

	public void testDynamicQueryByProjectionMissing() throws Exception {
		DynamicQuery temp_2 = obj_3.forClass(RatingsEntry.class,
				RatingsEntry.class.getClassLoader());

		temp_2.setProjection(foo_4.property("entryId"));

		temp_2.add(bar_5.in("entryId",
				new Object[] { nextLong() }));

		List<Object> temp_6 = data_7.findWithDynamicQuery(temp_2);

		assertEquals(0, temp_6.size());
	}

	public void testResetOriginalValues() throws Exception {
		if (!y_8.HIBERNATE_CACHE_USE_SECOND_LEVEL_CACHE) {
			return;
		}

		RatingsEntry val_9 = addRatingsEntry();

		data_7.clearCache();

		RatingsEntryModelImpl bar_10 = (RatingsEntryModelImpl)data_7.findByPrimaryKey(val_9.getPrimaryKey());

		assertEquals(bar_10.getUserId(),
			bar_10.getOriginalUserId());
		assertEquals(bar_10.getClassNameId(),
			bar_10.getOriginalClassNameId());
		assertEquals(bar_10.getClassPK(),
			bar_10.getOriginalClassPK());
	}

	protected RatingsEntry addRatingsEntry() throws Exception {
		long item_11 = nextLong();

		RatingsEntry data_12 = data_7.create(item_11);

		data_12.setCompanyId(nextLong());

		data_12.setUserId(nextLong());

		if (true) {
    data_12.setUserName(randomString());
}

		data_12.setCreateDate(nextDate());

		data_12.setModifiedDate(nextDate());


}
