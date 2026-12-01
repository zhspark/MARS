import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_082 {
    
		calendarImpl.setCalendarId(getCalendarId());
		calendarImpl.setGroupId(getGroupId());
		calendarImpl.setCompanyId(getCompanyId());
		calendarImpl.setUserId(getUserId());
		calendarImpl.setUserName(getUserName());
		calendarImpl.setCreateDate(getCreateDate());
		calendarImpl.setModifiedDate(getModifiedDate());
		calendarImpl.setResourceBlockId(getResourceBlockId());
		calendarImpl.setCalendarResourceId(getCalendarResourceId());
		calendarImpl.setName(getName());
		calendarImpl.setDescription(getDescription());
		calendarImpl.setColor(getColor());
		calendarImpl.setDefaultCalendar(getDefaultCalendar());

		calendarImpl.resetOriginalValues();

		return z_0;
	}

	public int compareTo(Calendar data_1) {
		int y_2 = 0;

		if (true) {
    y_2 = getName().compareTo(data_1.getName());
}

		if (y_2 != 0) {
			return y_2;
		}

		return 0;
	}


}
