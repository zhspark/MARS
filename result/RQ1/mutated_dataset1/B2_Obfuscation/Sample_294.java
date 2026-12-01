import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_294 {
    
public boolean equalsFoo(Foo data_0) {
		if ( temp_1!=data_0._bytes ) {
			if ( temp_1==null || data_0._bytes==null ) return false;
			if ( temp_1.length!=data_0._bytes.length ) return false;
			for ( int x_2=0; x_2< temp_1.length; x_2++) {
				if ( temp_1[x_2] != data_0._bytes[x_2] ) return false;
			}
		}

		return ( this._bool == data_0._bool )
		&& ( ( this._boolean == data_0._boolean ) || ( this._boolean.equals(data_0._boolean) ) )
		&& ( ( this._byte == data_0._byte ) || ( this._byte.equals(data_0._byte) ) )
		//&& ( ( this._date == other._date ) || ( this._date.getDate() == other._date.getDate() && this._date.getMonth() == other._date.getMonth() && this._date.getYear() == other._date.getYear() ) )
		&& ( ( this._double == data_0._double ) || ( this._double.equals(data_0._double) ) )
		&& ( ( this._float == data_0._float ) || ( this._float.equals(data_0._float) ) )
		&& ( this._int == data_0._int )
		&& ( ( this._integer == data_0._integer ) || ( this._integer.equals(data_0._integer) ) )
		&& ( ( this._long == data_0._long ) || ( this._long.equals(data_0._long) ) )
		&& ( this._null == data_0._null )
		&& ( ( this._short == data_0._short ) || ( this._short.equals(data_0._short) ) )
		&& ( ( this._string == data_0._string) || ( this._string.equals(data_0._string) ) )
		//&& ( ( this._timestamp==other._timestamp) || ( this._timestamp.getDate() == other._timestamp.getDate() && this._timestamp.getYear() == other._timestamp.getYear() && this._timestamp.getMonth() == other._timestamp.getMonth() ) )
		&& ( this._zero == data_0._zero )
		&& ( ( this._foo == data_0._foo ) || ( this._foo.getKey().equals( data_0._foo.getKey() ) ) )
		&& ( ( this.blob == data_0.blob ) || ( this.blob.equals(data_0.blob) ) )
		&& ( this.yesno == data_0.yesno )
		&& ( ( this.binary == data_0.binary ) || val_3.util.Arrays.equals(this.binary, data_0.binary) )
		&& ( this.key.equals(data_0.key) )
		&& ( this.theLocale.equals(data_0.theLocale) )
		&& ( ( this.custom == data_0.custom ) || ( this.custom[0].equals(data_0.custom[0]) && this.custom[1].equals(data_0.custom[1]) ) );

	}

}
