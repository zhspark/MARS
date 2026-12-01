import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_115 {
    private static final int unused_var_758 = 3 * 7;

    
package obj_0.obj_1.obj_2.obj_3.z_4;

import x_5.obj_6.Map;

import obj_0.obj_1.obj_2.z_7.obj_8.x_9;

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
	public Map getStatistics(Peer[] obj_8);
	
	public String getName();
	
	/**
	 * 
	 * @return The measurement unit used for the stats values, e.g. "kB/s"
	 */
	public String getUnit();


}
