import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_294 {
    public void injectedB3() {
        if (true) {
            int unused = 1;
        }
    }

    
public boolean equalsFoo(Foo y_0) {
		if ( y_1!=y_0._bytes ) {
			if ( y_1==null || y_0._bytes==null ) return false;
			if ( y_1.length!=y_0._bytes.length ) return false;
			for ( int item_2=0; item_2< y_1.length; item_2++) {
				if ( y_1[item_2] != y_0._bytes[item_2] ) return false;
			}
		}

		return ( this._bool == y_0._bool )
		&& ( ( this._boolean == y_0._boolean ) || ( this._boolean.equals(y_0._boolean) ) )
		&& ( ( this._byte == y_0._byte ) || ( this._byte.equals(y_0._byte) ) )
		//&& ( ( this._date == other._date ) || ( this._date.getDate() == other._date.getDate() && this._date.getMonth() == other._date.getMonth() && this._date.getYear() == other._date.getYear() ) )
		&& ( ( this._double == y_0._double ) || ( this._double.equals(y_0._double) ) )
		&& ( ( this._float == y_0._float ) || ( this._float.equals(y_0._float) ) )
		&& ( this._int == y_0._int )
		&& ( ( this._integer == y_0._integer ) || ( this._integer.equals(y_0._integer) ) )
		&& ( ( this._long == y_0._long ) || ( this._long.equals(y_0._long) ) )
		&& ( this._null == y_0._null )
		&& ( ( this._short == y_0._short ) || ( this._short.equals(y_0._short) ) )
		&& ( ( this._string == y_0._string) || ( this._string.equals(y_0._string) ) )
		//&& ( ( this._timestamp==other._timestamp) || ( this._timestamp.getDate() == other._timestamp.getDate() && this._timestamp.getYear() == other._timestamp.getYear() && this._timestamp.getMonth() == other._timestamp.getMonth() ) )
		&& ( this._zero == y_0._zero )
		&& ( ( this._foo == y_0._foo ) || ( this._foo.getKey().equals( y_0._foo.getKey() ) ) )
		&& ( ( this.blob == y_0.blob ) || ( this.blob.equals(y_0.blob) ) )
		&& ( this.yesno == y_0.yesno )
		&& ( ( this.binary == y_0.binary ) || obj_3.util.Arrays.equals(this.binary, y_0.binary) )
		&& ( this.key.equals(y_0.key) )
		&& ( this.theLocale.equals(y_0.theLocale) )
		&& ( ( this.custom == y_0.custom ) || ( this.custom[0].equals(y_0.custom[0]) && this.custom[1].equals(y_0.custom[1]) ) );

	}

}
