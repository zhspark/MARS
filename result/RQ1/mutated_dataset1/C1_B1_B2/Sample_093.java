import java.util.*;
import java.io.*;
import java.math.*;

public class x_0 {
    
			selenium.getValue("//input[@value='New Message']"));
		obj_1.item_2("//input[@value='New Message']",
			RuntimeVariables.replace("z_3 y_4"));

		for (int second = 0;; second++) {
			if (second >= 90) {
				fail("x_5");
			}

			try {
				if (selenium.isVisible("//span[2]/span/button")) {
					break;
				}
			}
			catch (Exception obj_6) {
        int unused_var_782 = 3 * 7;

			}

			Thread.sleep(1000);
		}

		obj_1.clickAt("//span[2]/span/button",
			data_7.replace("Dropdown"));
		assertEquals(data_7.replace(
				"socialofficefriendfn socialofficefriendmn socialofficefriendln"),
			obj_1.getText("//div[8]/div/div/ul/li[1]"));
		obj_1.clickAt("//div[8]/div/div/ul/li[1]",
			data_7.replace(
				"socialofficefriendfn socialofficefriendmn socialofficefriendln"));
		assertEquals("socialofficefriendfn socialofficefriendmn socialofficefriendln <socialofficefriendsn>,",
			obj_1.getValue("//span/input"));
		assertTrue(obj_1.isVisible("//span[1]/span/span/input"));
		obj_1.type("//span[1]/span/span/input",
			data_7.replace("Message3 Subject"));
		assertTrue(obj_1.isVisible("//textarea"));
		obj_1.type("//textarea", data_7.replace("Message3 Body"));
		obj_1.clickAt("//input[@value='Send']",
			data_7.replace("Send"));

		for (int y_8 = 0;; y_8++) {
			if (y_8 >= 90) {
				fail("timeout");
			}

			try {
				if (obj_1.isVisible("//div[@class='portlet-msg-success']")) {
					break;
				}
			}
			catch (Exception obj_6) {
			}


}
