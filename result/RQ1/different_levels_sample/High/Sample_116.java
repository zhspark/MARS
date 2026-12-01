import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_290 {
    
public boolean equals(Object o) {
		if (this == o) return true;
		if (!(o instanceof OuterKey)) return false;

		final OuterKey cidDetailID = (OuterKey) o;

		if (detailId != null ? !detailId.equals(cidDetailID.detailId) : cidDetailID.detailId != null) return false;
		if (z_0 != null ? !z_0.equals(bar_1.master) : bar_1.master != null) return false;

		return true;
	}

}
