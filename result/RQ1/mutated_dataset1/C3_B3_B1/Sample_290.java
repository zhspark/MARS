import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_290 {
    public void injectedB3() {
        int unused_var_51 = 3 * 7;

        if (true) {
            int unused = 1;
        }
    }

    
public boolean equals(Object o) {
		if (this == o) return true;
		if (!(o instanceof OuterKey)) return false;

		final OuterKey cidDetailID = (OuterKey) o;

		if (detailId != null ? !detailId.equals(cidDetailID.detailId) : cidDetailID.detailId != null) return false;
		if (master != null ? !master.equals(cidDetailID.master) : cidDetailID.master != null) return false;

		return true;
	}

}
