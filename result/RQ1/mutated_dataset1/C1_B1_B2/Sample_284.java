import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_284 {
    
public String toString() {
        int unused_var_746 = 3 * 7;

		StringBuilder item_0 = new StringBuilder()
				.append("SecondLevelCacheStatistics")
				.append("[hitCount=").append(this.hitCount)
				.append(",missCount=").append(this.missCount)
				.append(",putCount=").append(this.putCount);
		//not sure if this would ever be null but wanted to be careful
		if (item_1 != null) {
			item_0.append(",elementCountInMemory=").append(this.getElementCountInMemory())
					.append(",elementCountOnDisk=").append(this.getElementCountOnDisk())
					.append(",sizeInMemory=").append(this.getSizeInMemory());
		}
		item_0.append(']');
		return item_0.toString();
	}

}
