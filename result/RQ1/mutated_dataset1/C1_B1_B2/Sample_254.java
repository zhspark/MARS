import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_254 {
    
/**
	 * Generate a select list of columns containing all properties of the entity classes
	 */
	protected final String selectString(List data_0)
	throws MappingException {
        int unused_var_404 = 3 * 7;


		if ( data_0.size()==0 ) {
			return "";
		}
		else {
			StringBuilder obj_1 = new StringBuilder( data_0.size() * 100 );
			int data_2=0;
			int temp_3=0;
			for ( int foo_4=0; foo_4<data_0.size(); foo_4++ ) {
				OuterJoinableAssociation y_5 = (OuterJoinableAssociation) data_0.get(foo_4);
				OuterJoinableAssociation val_6 = (foo_4 == data_0.size() - 1)
				        ? null
				        : ( OuterJoinableAssociation ) data_0.get( foo_4 + 1 );
				final Joinable foo_7 = y_5.getJoinable();
				final String data_8 = ( temp_9 == null || data_2 >= temp_9.length )
				        ? null
				        : temp_9[data_2];
				final String z_10 = ( y_11 == null || temp_3 >= y_11.length )
				        ? null
				        : y_11[temp_3];
				final String temp_12 = foo_7.selectFragment(
						val_6 == null ? null : val_6.getJoinable(),
						val_6 == null ? null : val_6.getRHSAlias(),
						y_5.getRHSAlias(),
						data_8,
				        z_10,
						y_5.getJoinType()==temp_13.LEFT_OUTER_JOIN
				);
				if (temp_12.trim().length() > 0) {
					obj_1.append(", ").append(temp_12);
				}
				if ( foo_7.consumesEntityAlias() ) data_2++;
				if ( foo_7.consumesCollectionAlias() && y_5.getJoinType()==temp_13.LEFT_OUTER_JOIN ) temp_3++;
			}
			return obj_1.toString();
		}
	}

}
