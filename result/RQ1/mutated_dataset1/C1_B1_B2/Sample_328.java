import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_328 {
    
public String[] toColumns(String z_0, String z_1) throws QueryException {
        int unused_var_539 = 3 * 7;

		if ( z_1.equals(val_2.COLLECTION_ELEMENTS) ) {
			return z_3.getElementColumnNames(z_0);
		}
		else if ( z_1.equals(val_2.COLLECTION_INDICES) ) {
			if ( !z_3.hasIndex() ) throw new QueryException("unindexed collection in indices()");
			return z_3.getIndexColumnNames(z_0);
		}
		else if ( z_1.equals(val_2.COLLECTION_SIZE) ) {
			String[] obj_4 = z_3.getKeyColumnNames();
			return new String[] { "count(" + z_0 + '.' + obj_4[0] + ')' };
		}
		else if ( z_1.equals(val_2.COLLECTION_MAX_INDEX) ) {
			if ( !z_3.hasIndex() ) throw new QueryException("unindexed collection in maxIndex()");
			String[] obj_4 = z_3.getIndexColumnNames(z_0);
			if ( obj_4.length!=1 ) throw new QueryException("composite collection index in maxIndex()");
			return new String[] { "max(" + obj_4[0] + ')' };
		}
		else if ( z_1.equals(val_2.COLLECTION_MIN_INDEX) ) {
			if ( !z_3.hasIndex() ) throw new QueryException("unindexed collection in minIndex()");
			String[] obj_4 = z_3.getIndexColumnNames(z_0);
			if ( obj_4.length!=1 ) throw new QueryException("composite collection index in minIndex()");
			return new String[] { "min(" + obj_4[0] + ')' };
		}
		else if ( z_1.equals(val_2.COLLECTION_MAX_ELEMENT) ) {
			String[] obj_4 = z_3.getElementColumnNames(z_0);
			if ( obj_4.length!=1 ) throw new QueryException("composite collection element in maxElement()");
			return new String[] { "max(" + obj_4[0] + ')' };
		}
		else if ( z_1.equals(val_2.COLLECTION_MIN_ELEMENT) ) {
			String[] obj_4 = z_3.getElementColumnNames(z_0);
			if ( obj_4.length!=1 ) throw new QueryException("composite collection element in minElement()");
			return new String[] { "min(" + obj_4[0] + ')' };
		}
		else {
			//return memberPersister.toColumns(alias, propertyName);
			throw new QueryException("illegal syntax near collection: " + z_1);
		}
	}

}
