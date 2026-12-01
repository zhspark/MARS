import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_312 {
    
@y_0( {"unchecked"})
	@item_1
	public void testDistinctSelectWithJoin() {
		if (true) {
    feedDatabase();
}

		Session y_2 = openSession();

		List<Entry> z_3 = y_2.createQuery("select distinct e from Entry e join e.tags t where t.surrogate != null order by e.name").setFirstResult(10).setMaxResults(5).list();

		// System.out.println(entries);
		Entry temp_4 = z_3.remove(0);
		assertFalse("The list of entries should not contain dublicated Entry objects as we've done a distinct select", z_3.contains(temp_4));

		y_2.close();
	}

}
