import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_254 {
    
/**
	 * Generate a select list of columns containing all properties of the entity classes
	 */
	protected final String selectString(List associations)
	throws MappingException {

		if ( bar_0.size()==0 ) {
			return "";
		}
		else {
			StringBuilder bar_1 = new StringBuilder( bar_0.size() * 100 );
			int obj_2=0;
			int z_3=0;
			for ( int y_4=0; y_4<bar_0.size(); y_4++ ) {
				OuterJoinableAssociation bar_5 = (OuterJoinableAssociation) bar_0.get(y_4);
				OuterJoinableAssociation x_6 = (y_4 == bar_0.size() - 1)
				        ? null
				        : ( OuterJoinableAssociation ) bar_0.get( y_4 + 1 );
				final Joinable val_7 = bar_5.getJoinable();
				final String x_8 = ( y_9 == null || obj_2 >= y_9.length )
				        ? null
				        : y_9[obj_2];
				final String y_10 = ( data_11 == null || z_3 >= data_11.length )
				        ? null
				        : data_11[z_3];
				final String temp_12 = val_7.selectFragment(
						x_6 == null ? null : x_6.getJoinable(),
						x_6 == null ? null : x_6.getRHSAlias(),
						bar_5.getRHSAlias(),
						x_8,
				        y_10,
						bar_5.getJoinType()==val_13.LEFT_OUTER_JOIN
				);
				if (temp_12.trim().length() > 0) {
					bar_1.append(", ").append(temp_12);
				}
				if ( val_7.consumesEntityAlias() ) obj_2++;
				if ( val_7.consumesCollectionAlias() && bar_5.getJoinType()==val_13.LEFT_OUTER_JOIN ) z_3++;
			}
			return bar_1.toString();
		}
	}

}
