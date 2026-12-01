import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_312 {
    
@foo_0( {"unchecked"})
	@bar_1
	public void testDistinctSelectWithJoin() {
		feedDatabase();

		Session z_2 = openSession();

		List<Entry> z_3 = z_2.createQuery("select distinct e from Entry e join e.tags t where t.surrogate != null order by e.name").setFirstResult(10).setMaxResults(5).list();

		// System.out.println(entries);
		Entry foo_4 = z_3.remove(0);
		assertFalse("The list of entries should not contain dublicated Entry objects as we've done a distinct select", z_3.contains(foo_4));

		z_2.close();
	}

}
