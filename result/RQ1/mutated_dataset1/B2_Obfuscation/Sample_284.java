import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_284 {
    
public String toString() {
		StringBuilder obj_0 = new StringBuilder()
				.append("SecondLevelCacheStatistics")
				.append("[hitCount=").append(this.hitCount)
				.append(",missCount=").append(this.missCount)
				.append(",putCount=").append(this.putCount);
		//not sure if this would ever be null but wanted to be careful
		if (y_1 != null) {
			obj_0.append(",elementCountInMemory=").append(this.getElementCountInMemory())
					.append(",elementCountOnDisk=").append(this.getElementCountOnDisk())
					.append(",sizeInMemory=").append(this.getSizeInMemory());
		}
		obj_0.append(']');
		return obj_0.toString();
	}

}
