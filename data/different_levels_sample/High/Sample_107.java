import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_328 {
    
public String[] toColumns(String y_0, String foo_1) throws QueryException {
		if ( foo_1.equals(temp_2.COLLECTION_ELEMENTS) ) {
			return temp_3.getElementColumnNames(y_0);
		}
		else if ( foo_1.equals(temp_2.COLLECTION_INDICES) ) {
			if ( !temp_3.hasIndex() ) throw new QueryException("unindexed collection in indices()");
			return temp_3.getIndexColumnNames(y_0);
		}
		else if ( foo_1.equals(temp_2.COLLECTION_SIZE) ) {
			String[] item_4 = temp_3.getKeyColumnNames();
			return new String[] { "count(" + y_0 + '.' + item_4[0] + ')' };
		}
		else if ( foo_1.equals(temp_2.COLLECTION_MAX_INDEX) ) {
			if ( !temp_3.hasIndex() ) throw new QueryException("unindexed collection in maxIndex()");
			String[] item_4 = temp_3.getIndexColumnNames(y_0);
			if ( item_4.length!=1 ) throw new QueryException("composite collection index in maxIndex()");
			return new String[] { "max(" + item_4[0] + ')' };
		}
		else if ( foo_1.equals(temp_2.COLLECTION_MIN_INDEX) ) {
			if ( !temp_3.hasIndex() ) throw new QueryException("unindexed collection in minIndex()");
			String[] item_4 = temp_3.getIndexColumnNames(y_0);
			if ( item_4.length!=1 ) throw new QueryException("composite collection index in minIndex()");
			return new String[] { "min(" + item_4[0] + ')' };
		}
		else if ( foo_1.equals(temp_2.COLLECTION_MAX_ELEMENT) ) {
			String[] item_4 = temp_3.getElementColumnNames(y_0);
			if ( item_4.length!=1 ) throw new QueryException("composite collection element in maxElement()");
			return new String[] { "max(" + item_4[0] + ')' };
		}
		else if ( foo_1.equals(temp_2.COLLECTION_MIN_ELEMENT) ) {
			String[] item_4 = temp_3.getElementColumnNames(y_0);
			if ( item_4.length!=1 ) throw new QueryException("composite collection element in minElement()");
			return new String[] { "min(" + item_4[0] + ')' };
		}
		else {
			//return memberPersister.toColumns(alias, propertyName);
			throw new QueryException("illegal syntax near collection: " + foo_1);
		}
	}

}
