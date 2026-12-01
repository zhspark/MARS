import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_115 {
    public void injectedB3() {
        if (true) {
            int unused = 1;
        }
    }

    
package val_0.y_1.foo_2.obj_3.y_4;

import z_5.y_6.Map;

import val_0.y_1.foo_2.item_7.val_8.val_9;

/**
 * IStatisticsProvider (see {@link #getStatistics(Peer[])})
 * 
 * @author gooogelybear
 * @author free_lancer
 */
public interface IStatisticsProvider {
		
	/**
	 * Calculates stats values for a column in the stats table. <br />
	 * 
	 * @param peers the peers for which the stats will be calculated
	 * @return A map indexed by country code which contains the stats values as values
	 */
	public Map getStatistics(Peer[] val_8);
	
	public String getName();
	
	/**
	 * 
	 * @return The measurement unit used for the stats values, e.g. "kB/s"
	 */
	public String getUnit();


}
