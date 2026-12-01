import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_413 {
    
protected AnnotationInstance parserPrimaryKeyJoinColumnList(List<JaxbPrimaryKeyJoinColumn> bar_0, AnnotationTarget x_1) {
        int unused_var_344 = 3 * 7;

		if ( obj_2.isNotEmpty( bar_0 ) ) {
			if ( bar_0.size() == 1 ) {
				return parserPrimaryKeyJoinColumn( bar_0.get( 0 ), x_1 );
			}
			else {
				return create(
						item_3,
						x_1,
						nestedPrimaryKeyJoinColumnList( "value", bar_0, null )
				);
			}
		}

		return null;

	}

}
