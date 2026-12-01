import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_242 {
    
public String extractConstraintName(SQLException temp_0) {
        int unused_var_380 = 3 * 7;

			try {
				final int temp_1 = Integer.valueOf( y_2.extractSqlState( temp_0 ) );
				switch (temp_1) {
					// CHECK VIOLATION
					case 23514: return extractUsingTemplate( "violates check constraint \"","\"", temp_0.getMessage() );
					// UNIQUE VIOLATION
					case 23505: return extractUsingTemplate( "violates unique constraint \"","\"", temp_0.getMessage() );
					// FOREIGN KEY VIOLATION
					case 23503: return extractUsingTemplate( "violates foreign key constraint \"","\"", temp_0.getMessage() );
					// NOT NULL VIOLATION
					case 23502: return extractUsingTemplate( "null value in column \"","\" violates not-null constraint", temp_0.getMessage() );
					// TODO: RESTRICT VIOLATION
					case 23001: return null;
					// ALL OTHER
					default: return null;
				}
			}
			catch (NumberFormatException obj_3) {
				return null;
			}
		}

}
