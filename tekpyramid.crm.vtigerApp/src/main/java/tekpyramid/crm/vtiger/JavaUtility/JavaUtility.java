package tekpyramid.crm.vtiger.JavaUtility;

import java.util.Random;

public class JavaUtility {
	public int getRandomNumber() {
		Random random = new Random();
		 int rand = random.nextInt(5000);
		 return rand;
	}
}
