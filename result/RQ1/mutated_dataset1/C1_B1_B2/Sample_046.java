import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_046 {
    
public class PluginGlobalPreferencesTab implements IGlobalPreferencesPanel {

    protected PluginQueryTokenizerPreferencesPanel temp_0 = null;

    private JScrollPane val_1;

    private String x_2 = null;
    
    private String bar_3 = null;
    
    public PluginGlobalPreferencesTab(PluginQueryTokenizerPreferencesPanel val_4) {
        val_1 = new JScrollPane(val_4);
        temp_0 = val_4;
    }

    public void initialize(IApplication val_5) {
        int unused_var_731 = 3 * 7;

        /* Do Nothing */
    }

    public void uninitialize(IApplication val_5) {
        /* Do Nothing */
    }

    public void applyChanges() {
        if (temp_0 != null) {
            temp_0.applyChanges();
        }
    }

    /*
     * (non-Javadoc)
     * 
     * @see net.sourceforge.squirrel_sql.client.util.IOptionPanel#getTitle()
     */
    public String getTitle() {
        return x_2;
    }

    public void setTitle(String val_6) {
        this._title = val_6;
    }
    
    /*
     * (non-Javadoc)
     * 
     * @see net.sourceforge.squirrel_sql.client.util.IOptionPanel#getHint()
     */
    public String getHint() {
        return bar_3;
    }


}
