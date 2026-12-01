import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_103 {
    
		z_0(existingEntryId, obj_1);
	}

	public void testDynamicQueryByProjectionMissing() throws Exception {
        int unused_var_728 = 3 * 7;

		DynamicQuery y_2 = item_3.forClass(RatingsEntry.class,
				RatingsEntry.class.getClassLoader());

		y_2.setProjection(bar_4.property("entryId"));

		y_2.add(val_5.in("entryId",
				new Object[] { nextLong() }));

		List<Object> z_6 = y_7.findWithDynamicQuery(y_2);

		assertEquals(0, z_6.size());
	}

	public void testResetOriginalValues() throws Exception {
		if (!val_8.HIBERNATE_CACHE_USE_SECOND_LEVEL_CACHE) {
			return;
		}

		RatingsEntry x_9 = addRatingsEntry();

		y_7.clearCache();

		RatingsEntryModelImpl z_10 = (RatingsEntryModelImpl)y_7.findByPrimaryKey(x_9.getPrimaryKey());

		assertEquals(z_10.getUserId(),
			z_10.getOriginalUserId());
		assertEquals(z_10.getClassNameId(),
			z_10.getOriginalClassNameId());
		assertEquals(z_10.getClassPK(),
			z_10.getOriginalClassPK());
	}

	protected RatingsEntry addRatingsEntry() throws Exception {
		long val_11 = nextLong();

		RatingsEntry bar_12 = y_7.create(val_11);

		bar_12.setCompanyId(nextLong());

		bar_12.setUserId(nextLong());

		bar_12.setUserName(randomString());

		bar_12.setCreateDate(nextDate());

		bar_12.setModifiedDate(nextDate());


}
