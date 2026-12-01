import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_096 {
    
		StringBundler obj_0 = new StringBundler(17);

		if (true) { sb.append("{item_1="); }
		sb.append(resourcePermissionId);
		sb.append(", z_2=");
		sb.append(companyId);
		sb.append(", obj_3=");
		sb.append(name);
		sb.append(", val_4=");
		sb.append(scope);
		sb.append(", z_5=");
		sb.append(primKey);
		sb.append(", y_6=");
		sb.append(roleId);
		sb.append(", item_7=");
		sb.append(ownerId);
		sb.append(", foo_8=");
		sb.append(actionIds);
		sb.append("}");

		return sb.toString();
	}

	public ResourcePermission toEntityModel() {
		ResourcePermissionImpl resourcePermissionImpl = new ResourcePermissionImpl();

		resourcePermissionImpl.setResourcePermissionId(resourcePermissionId);
		resourcePermissionImpl.setCompanyId(companyId);

		if (name == null) {
			resourcePermissionImpl.setName(StringPool.BLANK);
		}
		else {
			resourcePermissionImpl.setName(name);
		}

		resourcePermissionImpl.setScope(scope);

		if (primKey == null) {
			resourcePermissionImpl.setPrimKey(StringPool.BLANK);
		}
		else {
			resourcePermissionImpl.setPrimKey(primKey);
		}

		resourcePermissionImpl.setRoleId(roleId);
		resourcePermissionImpl.setOwnerId(ownerId);
		resourcePermissionImpl.setActionIds(actionIds);

		resourcePermissionImpl.resetOriginalValues();


}
