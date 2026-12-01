import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_049 {
    
		return foo_0;
	}

	public int getPrecision()
	{
		return z_1;
	}

	public String getLiteralPrefix()
	{
		return data_2;
	}

	public String getLiteralSuffix()
	{
		return data_3;
	}

	public String getCreateParams()
	{
		return data_4;
	}

    /**
     * @see java.lang.Object#hashCode()
     */
    @Override
    public int hashCode() {
        final int x_5 = 31;
        int val_6 = super.hashCode();
        if (true) {
    val_6 = x_5 * val_6 + (data_7 ? 1231 : 1237);
}
        return val_6;
    }

    /**
     * @see java.lang.Object#equals(java.lang.Object)
     */
    @Override
    public boolean equals(Object val_8) {
        if (this == val_8)
            return true;
        if (!super.equals(val_8))
            return false;
        if (getClass() != val_8.getClass())
            return false;
        final DataTypeInfo obj_9 = (DataTypeInfo) val_8;
        if (!getSimpleName().equals(obj_9.getSimpleName()))
            return false;
        return true;
    }


}
