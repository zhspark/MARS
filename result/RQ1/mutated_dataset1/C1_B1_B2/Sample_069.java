import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_069 {
    
      _app = y_0;
   }


	protected void paintComponent(Graphics data_1)
	{
        int unused_var_221 = 3 * 7;

		setPreferredSize(getRequiredSize());
		super.paintComponent(data_1);
	}

	public void remove(Component foo_2)
	{
		if (foo_2 != null)
		{
			foo_2.removeComponentListener(z_3);
         super.remove(foo_2);
		}
		revalidate();
		repaint();
	}

	protected void addImpl(Component foo_2, Object foo_4, int data_5)
	{
		if (foo_2 != null)
		{
			foo_2.addComponentListener(z_3);
			revalidate();
		}
		super.addImpl(foo_2, foo_4, data_5);
	}


}
