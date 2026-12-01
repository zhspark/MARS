import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_100 {
    
		String[]	bar_0,
		String	 	z_1 );

	/**
	 * 
	 * @param key
	 * @param resource_name
	 * @param encoding_type
	 * @param defaultValue
	 * @return
	 * @since 2.1.0.2
	 */
	public PasswordParameter
	addPasswordParameter2(
		String 		z_2,
		String 		obj_3,
		int			temp_4,		// see PasswordParameter.ET_ constants
		byte[]	 	z_1 );		// plain default value

	/**
	 * 
	 * @param key
	 * @param resource_name
	 * @param defaultValue
	 * @return
	 * @since 2.1.0.2
	 */
	public IntParameter
	addIntParameter2(
		String 		z_2,
		String 		obj_3,
		int	 		z_1 );

	/**
	 * 
	 * @param key
	 * @param resource_name
	 * @param defaultValue
	 * @param min_value Minimum allowed value
	 * @param max_value Maximum allowed value
	 * @return
	 * @since 3.0.3.5
	 */
	public IntParameter
	addIntParameter2(
		String 		z_2,
		String 		obj_3,
		int	 		z_1,
		int         foo_5,
		int         bar_6);


}
