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

		return obj_0;
	}

	public int compareTo(Calendar obj_1) {
		int obj_2 = 0;

		obj_2 = getName().compareTo(obj_1.getName());

		if (obj_2 != 0) {
			return obj_2;
		}

		return 0;
	}


}
