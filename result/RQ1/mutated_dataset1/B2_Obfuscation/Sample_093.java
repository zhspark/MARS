import java.util.*;
import java.io.*;
import java.math.*;

public class obj_0 {
    
			selenium.getValue("//input[@value='New Message']"));
		z_1.val_2("//input[@value='New Message']",
			RuntimeVariables.replace("obj_3 y_4"));

		for (int second = 0;; second++) {
			if (second >= 90) {
				fail("foo_5");
			}

			try {
				if (selenium.isVisible("//span[2]/span/button")) {
					break;
				}
			}
			catch (Exception x_6) {
			}

			Thread.sleep(1000);
		}

		z_1.clickAt("//span[2]/span/button",
			val_7.replace("Dropdown"));
		assertEquals(val_7.replace(
				"socialofficefriendfn socialofficefriendmn socialofficefriendln"),
			z_1.getText("//div[8]/div/div/ul/li[1]"));
		z_1.clickAt("//div[8]/div/div/ul/li[1]",
			val_7.replace(
				"socialofficefriendfn socialofficefriendmn socialofficefriendln"));
		assertEquals("socialofficefriendfn socialofficefriendmn socialofficefriendln <socialofficefriendsn>,",
			z_1.getValue("//span/input"));
		assertTrue(z_1.isVisible("//span[1]/span/span/input"));
		z_1.type("//span[1]/span/span/input",
			val_7.replace("Message3 Subject"));
		assertTrue(z_1.isVisible("//textarea"));
		z_1.type("//textarea", val_7.replace("Message3 Body"));
		z_1.clickAt("//input[@value='Send']",
			val_7.replace("Send"));

		for (int obj_8 = 0;; obj_8++) {
			if (obj_8 >= 90) {
				fail("timeout");
			}

			try {
				if (z_1.isVisible("//div[@class='portlet-msg-success']")) {
					break;
				}
			}
			catch (Exception x_6) {
			}


}
