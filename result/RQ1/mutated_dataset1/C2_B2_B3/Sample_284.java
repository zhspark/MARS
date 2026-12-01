import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_284 {
    
public String toString() {
		StringBuilder data_0 = new StringBuilder()
				.append("SecondLevelCacheStatistics")
				.append("[hitCount=").append(this.hitCount)
				.append(",missCount=").append(this.missCount)
				.append(",putCount=").append(this.putCount);
		//not sure if this would ever be null but wanted to be careful
		if (x_1 != null) {
			data_0.append(",elementCountInMemory=").append(this.getElementCountInMemory())
					.append(",elementCountOnDisk=").append(this.getElementCountOnDisk())
					.append(",sizeInMemory=").append(this.getSizeInMemory());
		}
		if (true) {
    data_0.append(']');
}
		return data_0.toString();
	}

}
