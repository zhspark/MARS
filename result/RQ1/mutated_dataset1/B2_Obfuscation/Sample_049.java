import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_049 {
    
		return val_0;
	}

	public int getPrecision()
	{
		return data_1;
	}

	public String getLiteralPrefix()
	{
		return foo_2;
	}

	public String getLiteralSuffix()
	{
		return x_3;
	}

	public String getCreateParams()
	{
		return y_4;
	}

    /**
     * @see java.lang.Object#hashCode()
     */
    @Override
    public int hashCode() {
        final int obj_5 = 31;
        int data_6 = super.hashCode();
        data_6 = obj_5 * data_6 + (val_7 ? 1231 : 1237);
        return data_6;
    }

    /**
     * @see java.lang.Object#equals(java.lang.Object)
     */
    @Override
    public boolean equals(Object x_8) {
        if (this == x_8)
            return true;
        if (!super.equals(x_8))
            return false;
        if (getClass() != x_8.getClass())
            return false;
        final DataTypeInfo item_9 = (DataTypeInfo) x_8;
        if (!getSimpleName().equals(item_9.getSimpleName()))
            return false;
        return true;
    }


}
