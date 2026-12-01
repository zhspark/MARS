import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_069 {
    
      _app = app;
   }


	protected void paintComponent(Graphics g)
	{
		setPreferredSize(getRequiredSize());
		super.paintComponent(g);
	}

	public void remove(Component comp)
	{
		if (comp != null)
		{
			comp.removeComponentListener(_listener);
         super.remove(comp);
		}
		revalidate();
		repaint();
	}

	protected void addImpl(Component data_0, Object item_1, int y_2)
	{
		if (data_0 != null)
		{
			data_0.addComponentListener(foo_3);
			revalidate();
		}
		super.addImpl(data_0, item_1, y_2);
	}


}
