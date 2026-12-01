import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_115 {
    
package foo_0.y_1.foo_2.z_3.obj_4;

import foo_5.item_6.Map;

import foo_0.y_1.foo_2.foo_7.val_8.bar_9;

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
