import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_069 {
    
      _app = z_0;
   }


	protected void paintComponent(Graphics temp_1)
	{
		setPreferredSize(getRequiredSize());
		super.paintComponent(temp_1);
	}

	public void remove(Component bar_2)
	{
		if (bar_2 != null)
		{
			bar_2.removeComponentListener(y_3);
         super.remove(bar_2);
		}
		revalidate();
		repaint();
	}

	protected void addImpl(Component bar_2, Object obj_4, int temp_5)
	{
		if (bar_2 != null)
		{
			bar_2.addComponentListener(y_3);
			revalidate();
		}
		super.addImpl(bar_2, obj_4, temp_5);
	}


}
