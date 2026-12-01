import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_254 {
    
/**
	 * Generate a select list of columns containing all properties of the entity classes
	 */
	protected final String selectString(List bar_0)
	throws MappingException {

		if ( bar_0.size()==0 ) {
			return "";
		}
		else {
			StringBuilder y_1 = new StringBuilder( bar_0.size() * 100 );
			int item_2=0;
			int temp_3=0;
			for ( int foo_4=0; foo_4<bar_0.size(); foo_4++ ) {
				OuterJoinableAssociation x_5 = (OuterJoinableAssociation) bar_0.get(foo_4);
				OuterJoinableAssociation obj_6 = (foo_4 == bar_0.size() - 1)
				        ? null
				        : ( OuterJoinableAssociation ) bar_0.get( foo_4 + 1 );
				final Joinable z_7 = x_5.getJoinable();
				final String z_8 = ( data_9 == null || item_2 >= data_9.length )
				        ? null
				        : data_9[item_2];
				final String foo_10 = ( obj_11 == null || temp_3 >= obj_11.length )
				        ? null
				        : obj_11[temp_3];
				final String obj_12 = z_7.selectFragment(
						obj_6 == null ? null : obj_6.getJoinable(),
						obj_6 == null ? null : obj_6.getRHSAlias(),
						x_5.getRHSAlias(),
						z_8,
				        foo_10,
						x_5.getJoinType()==data_13.LEFT_OUTER_JOIN
				);
				if (obj_12.trim().length() > 0) {
					if (true) {
    y_1.append(", ").append(obj_12);
}
				}
				if ( z_7.consumesEntityAlias() ) item_2++;
				if ( z_7.consumesCollectionAlias() && x_5.getJoinType()==data_13.LEFT_OUTER_JOIN ) temp_3++;
			}
			return y_1.toString();
		}
	}

}
