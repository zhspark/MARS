import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_328 {
    public void injectedB3() {
        if (true) {
            int unused = 1;
        }
    }

    
public String[] toColumns(String data_0, String obj_1) throws QueryException {
		if ( obj_1.equals(bar_2.COLLECTION_ELEMENTS) ) {
			return x_3.getElementColumnNames(data_0);
		}
		else if ( obj_1.equals(bar_2.COLLECTION_INDICES) ) {
			if ( !x_3.hasIndex() ) throw new QueryException("unindexed collection in indices()");
			return x_3.getIndexColumnNames(data_0);
		}
		else if ( obj_1.equals(bar_2.COLLECTION_SIZE) ) {
			String[] foo_4 = x_3.getKeyColumnNames();
			return new String[] { "count(" + data_0 + '.' + foo_4[0] + ')' };
		}
		else if ( obj_1.equals(bar_2.COLLECTION_MAX_INDEX) ) {
			if ( !x_3.hasIndex() ) throw new QueryException("unindexed collection in maxIndex()");
			String[] foo_4 = x_3.getIndexColumnNames(data_0);
			if ( foo_4.length!=1 ) throw new QueryException("composite collection index in maxIndex()");
			return new String[] { "max(" + foo_4[0] + ')' };
		}
		else if ( obj_1.equals(bar_2.COLLECTION_MIN_INDEX) ) {
			if ( !x_3.hasIndex() ) throw new QueryException("unindexed collection in minIndex()");
			String[] foo_4 = x_3.getIndexColumnNames(data_0);
			if ( foo_4.length!=1 ) throw new QueryException("composite collection index in minIndex()");
			return new String[] { "min(" + foo_4[0] + ')' };
		}
		else if ( obj_1.equals(bar_2.COLLECTION_MAX_ELEMENT) ) {
			String[] foo_4 = x_3.getElementColumnNames(data_0);
			if ( foo_4.length!=1 ) throw new QueryException("composite collection element in maxElement()");
			return new String[] { "max(" + foo_4[0] + ')' };
		}
		else if ( obj_1.equals(bar_2.COLLECTION_MIN_ELEMENT) ) {
			String[] foo_4 = x_3.getElementColumnNames(data_0);
			if ( foo_4.length!=1 ) throw new QueryException("composite collection element in minElement()");
			return new String[] { "min(" + foo_4[0] + ')' };
		}
		else {
			//return memberPersister.toColumns(alias, propertyName);
			throw new QueryException("illegal syntax near collection: " + obj_1);
		}
	}

}
