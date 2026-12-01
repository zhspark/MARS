import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_294 {
    
public boolean equalsFoo(Foo obj_0) {
        int unused_var_530 = 3 * 7;

		if ( data_1!=obj_0._bytes ) {
			if ( data_1==null || obj_0._bytes==null ) return false;
			if ( data_1.length!=obj_0._bytes.length ) return false;
			for ( int data_2=0; data_2< data_1.length; data_2++) {
				if ( data_1[data_2] != obj_0._bytes[data_2] ) return false;
			}
		}

		return ( this._bool == obj_0._bool )
		&& ( ( this._boolean == obj_0._boolean ) || ( this._boolean.equals(obj_0._boolean) ) )
		&& ( ( this._byte == obj_0._byte ) || ( this._byte.equals(obj_0._byte) ) )
		//&& ( ( this._date == other._date ) || ( this._date.getDate() == other._date.getDate() && this._date.getMonth() == other._date.getMonth() && this._date.getYear() == other._date.getYear() ) )
		&& ( ( this._double == obj_0._double ) || ( this._double.equals(obj_0._double) ) )
		&& ( ( this._float == obj_0._float ) || ( this._float.equals(obj_0._float) ) )
		&& ( this._int == obj_0._int )
		&& ( ( this._integer == obj_0._integer ) || ( this._integer.equals(obj_0._integer) ) )
		&& ( ( this._long == obj_0._long ) || ( this._long.equals(obj_0._long) ) )
		&& ( this._null == obj_0._null )
		&& ( ( this._short == obj_0._short ) || ( this._short.equals(obj_0._short) ) )
		&& ( ( this._string == obj_0._string) || ( this._string.equals(obj_0._string) ) )
		//&& ( ( this._timestamp==other._timestamp) || ( this._timestamp.getDate() == other._timestamp.getDate() && this._timestamp.getYear() == other._timestamp.getYear() && this._timestamp.getMonth() == other._timestamp.getMonth() ) )
		&& ( this._zero == obj_0._zero )
		&& ( ( this._foo == obj_0._foo ) || ( this._foo.getKey().equals( obj_0._foo.getKey() ) ) )
		&& ( ( this.blob == obj_0.blob ) || ( this.blob.equals(obj_0.blob) ) )
		&& ( this.yesno == obj_0.yesno )
		&& ( ( this.binary == obj_0.binary ) || val_3.util.Arrays.equals(this.binary, obj_0.binary) )
		&& ( this.key.equals(obj_0.key) )
		&& ( this.theLocale.equals(obj_0.theLocale) )
		&& ( ( this.custom == obj_0.custom ) || ( this.custom[0].equals(obj_0.custom[0]) && this.custom[1].equals(obj_0.custom[1]) ) );

	}

}
