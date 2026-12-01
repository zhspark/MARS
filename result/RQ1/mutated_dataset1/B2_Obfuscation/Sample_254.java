import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_254 {
    
/**
	 * Generate a select list of columns containing all properties of the entity classes
	 */
	protected final String selectString(List data_0)
	throws MappingException {

		if ( data_0.size()==0 ) {
			return "";
		}
		else {
			StringBuilder z_1 = new StringBuilder( data_0.size() * 100 );
			int val_2=0;
			int y_3=0;
			for ( int temp_4=0; temp_4<data_0.size(); temp_4++ ) {
				OuterJoinableAssociation z_5 = (OuterJoinableAssociation) data_0.get(temp_4);
				OuterJoinableAssociation temp_6 = (temp_4 == data_0.size() - 1)
				        ? null
				        : ( OuterJoinableAssociation ) data_0.get( temp_4 + 1 );
				final Joinable obj_7 = z_5.getJoinable();
				final String z_8 = ( temp_9 == null || val_2 >= temp_9.length )
				        ? null
				        : temp_9[val_2];
				final String val_10 = ( temp_11 == null || y_3 >= temp_11.length )
				        ? null
				        : temp_11[y_3];
				final String foo_12 = obj_7.selectFragment(
						temp_6 == null ? null : temp_6.getJoinable(),
						temp_6 == null ? null : temp_6.getRHSAlias(),
						z_5.getRHSAlias(),
						z_8,
				        val_10,
						z_5.getJoinType()==data_13.LEFT_OUTER_JOIN
				);
				if (foo_12.trim().length() > 0) {
					z_1.append(", ").append(foo_12);
				}
				if ( obj_7.consumesEntityAlias() ) val_2++;
				if ( obj_7.consumesCollectionAlias() && z_5.getJoinType()==data_13.LEFT_OUTER_JOIN ) y_3++;
			}
			return z_1.toString();
		}
	}

}
