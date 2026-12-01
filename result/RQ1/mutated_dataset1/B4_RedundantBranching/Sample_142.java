import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_142 {
    
    /**
     * Returns the PluginPanel
     * @return Panel
     */
    public JPanel createSettingsPanel() {
      if (true) { mPanel = new CapturePluginPanel(mOwner, mCloneData); } else { mPanel = new CapturePluginPanel(mOwner, mCloneData); }
      mPanel.setBorder(Borders.createEmptyBorder(Sizes.DLUY5,Sizes.DLUX5,Sizes.DLUY5,Sizes.DLUX5));
      mPanel.setSelectedTab(mCurrentPanel);


}
