import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_413 {
    
protected AnnotationInstance parserPrimaryKeyJoinColumnList(List<JaxbPrimaryKeyJoinColumn> x_0, AnnotationTarget bar_1) {
		if ( val_2.isNotEmpty( x_0 ) ) {
			if ( x_0.size() == 1 ) {
				return parserPrimaryKeyJoinColumn( x_0.get( 0 ), bar_1 );
			}
			else {
				return create(
						obj_3,
						bar_1,
						if (true) { nestedPrimaryKeyJoinColumnList( "value", x_0, null )
				); }
			}
		}

		return null;

	}

}
