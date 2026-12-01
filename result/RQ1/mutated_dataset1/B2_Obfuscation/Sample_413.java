import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_413 {
    
protected AnnotationInstance parserPrimaryKeyJoinColumnList(List<JaxbPrimaryKeyJoinColumn> foo_0, AnnotationTarget val_1) {
		if ( x_2.isNotEmpty( foo_0 ) ) {
			if ( foo_0.size() == 1 ) {
				return parserPrimaryKeyJoinColumn( foo_0.get( 0 ), val_1 );
			}
			else {
				return create(
						item_3,
						val_1,
						nestedPrimaryKeyJoinColumnList( "value", foo_0, null )
				);
			}
		}

		return null;

	}

}
