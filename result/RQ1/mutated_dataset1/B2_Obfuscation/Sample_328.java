import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_328 {
    
public String[] toColumns(String temp_0, String x_1) throws QueryException {
		if ( x_1.equals(x_2.COLLECTION_ELEMENTS) ) {
			return data_3.getElementColumnNames(temp_0);
		}
		else if ( x_1.equals(x_2.COLLECTION_INDICES) ) {
			if ( !data_3.hasIndex() ) throw new QueryException("unindexed collection in indices()");
			return data_3.getIndexColumnNames(temp_0);
		}
		else if ( x_1.equals(x_2.COLLECTION_SIZE) ) {
			String[] z_4 = data_3.getKeyColumnNames();
			return new String[] { "count(" + temp_0 + '.' + z_4[0] + ')' };
		}
		else if ( x_1.equals(x_2.COLLECTION_MAX_INDEX) ) {
			if ( !data_3.hasIndex() ) throw new QueryException("unindexed collection in maxIndex()");
			String[] z_4 = data_3.getIndexColumnNames(temp_0);
			if ( z_4.length!=1 ) throw new QueryException("composite collection index in maxIndex()");
			return new String[] { "max(" + z_4[0] + ')' };
		}
		else if ( x_1.equals(x_2.COLLECTION_MIN_INDEX) ) {
			if ( !data_3.hasIndex() ) throw new QueryException("unindexed collection in minIndex()");
			String[] z_4 = data_3.getIndexColumnNames(temp_0);
			if ( z_4.length!=1 ) throw new QueryException("composite collection index in minIndex()");
			return new String[] { "min(" + z_4[0] + ')' };
		}
		else if ( x_1.equals(x_2.COLLECTION_MAX_ELEMENT) ) {
			String[] z_4 = data_3.getElementColumnNames(temp_0);
			if ( z_4.length!=1 ) throw new QueryException("composite collection element in maxElement()");
			return new String[] { "max(" + z_4[0] + ')' };
		}
		else if ( x_1.equals(x_2.COLLECTION_MIN_ELEMENT) ) {
			String[] z_4 = data_3.getElementColumnNames(temp_0);
			if ( z_4.length!=1 ) throw new QueryException("composite collection element in minElement()");
			return new String[] { "min(" + z_4[0] + ')' };
		}
		else {
			//return memberPersister.toColumns(alias, propertyName);
			throw new QueryException("illegal syntax near collection: " + x_1);
		}
	}

}
