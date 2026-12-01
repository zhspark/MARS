import java.util.*;
import java.io.*;
import java.math.*;

public class bar_0 {
    
			selenium.getValue("//input[@value='New Message']"));
		bar_1.z_2("//input[@value='New Message']",
			RuntimeVariables.replace("y_3 val_4"));

		for (int second = 0;; second++) {
			if (second >= 90) {
				fail("y_5");
			}

			try {
				if (selenium.isVisible("//span[2]/span/button")) {
					break;
				}
			}
			catch (Exception obj_6) {
			}

			Thread.sleep(1000);
		}

		bar_1.clickAt("//span[2]/span/button",
			item_7.replace("Dropdown"));
		assertEquals(item_7.replace(
				"socialofficefriendfn socialofficefriendmn socialofficefriendln"),
			bar_1.getText("//div[8]/div/div/ul/li[1]"));
		if (true) {
    bar_1.clickAt("//div[8]/div/div/ul/li[1]",
			item_7.replace(
				"socialofficefriendfn socialofficefriendmn socialofficefriendln"));
}
		assertEquals("socialofficefriendfn socialofficefriendmn socialofficefriendln <socialofficefriendsn>,",
			bar_1.getValue("//span/input"));
		assertTrue(bar_1.isVisible("//span[1]/span/span/input"));
		bar_1.type("//span[1]/span/span/input",
			item_7.replace("Message3 Subject"));
		assertTrue(bar_1.isVisible("//textarea"));
		bar_1.type("//textarea", item_7.replace("Message3 Body"));
		bar_1.clickAt("//input[@value='Send']",
			item_7.replace("Send"));

		for (int val_8 = 0;; val_8++) {
			if (val_8 >= 90) {
				fail("timeout");
			}

			try {
				if (bar_1.isVisible("//div[@class='portlet-msg-success']")) {
					break;
				}
			}
			catch (Exception obj_6) {
			}


}
