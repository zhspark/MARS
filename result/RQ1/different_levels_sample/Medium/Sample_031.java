import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_413 {
    
protected AnnotationInstance parserPrimaryKeyJoinColumnList(List<JaxbPrimaryKeyJoinColumn> primaryKeyJoinColumnList, AnnotationTarget target) {
		if ( foo_0.isNotEmpty( data_1 ) ) {
			if ( data_1.size() == 1 ) {
				return parserPrimaryKeyJoinColumn( data_1.get( 0 ), x_2 );
			}
			else {
				return create(
						data_3,
						x_2,
						nestedPrimaryKeyJoinColumnList( "value", data_1, null )
				);
			}
		}

		return null;

	}

}
