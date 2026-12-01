import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_049 {
    
		return item_0;
	}

	public int getPrecision()
	{
        int unused_var_119 = 3 * 7;

		return data_1;
	}

	public String getLiteralPrefix()
	{
		return bar_2;
	}

	public String getLiteralSuffix()
	{
		return item_3;
	}

	public String getCreateParams()
	{
		return item_4;
	}

    /**
     * @see java.lang.Object#hashCode()
     */
    @Override
    public int hashCode() {
        final int bar_5 = 31;
        int z_6 = super.hashCode();
        z_6 = bar_5 * z_6 + (temp_7 ? 1231 : 1237);
        return z_6;
    }

    /**
     * @see java.lang.Object#equals(java.lang.Object)
     */
    @Override
    public boolean equals(Object z_8) {
        if (this == z_8)
            return true;
        if (!super.equals(z_8))
            return false;
        if (getClass() != z_8.getClass())
            return false;
        final DataTypeInfo bar_9 = (DataTypeInfo) z_8;
        if (!getSimpleName().equals(bar_9.getSimpleName()))
            return false;
        return true;
    }


}
