import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_312 {
    
@obj_0( {"unchecked"})
	@obj_1
	public void testDistinctSelectWithJoin() {
        int unused_var_590 = 3 * 7;

		feedDatabase();

		Session temp_2 = openSession();

		List<Entry> x_3 = temp_2.createQuery("select distinct e from Entry e join e.tags t where t.surrogate != null order by e.name").setFirstResult(10).setMaxResults(5).list();

		// System.out.println(entries);
		Entry x_4 = x_3.remove(0);
		assertFalse("The list of entries should not contain dublicated Entry objects as we've done a distinct select", x_3.contains(x_4));

		temp_2.close();
	}

}
