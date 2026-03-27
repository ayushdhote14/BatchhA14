package PomHrm;

import java.io.IOException;

import org.testng.annotations.Test;

public class FirstLogin extends BaseForHRM{
	@Test
	public void main() throws IOException, InterruptedException {
		preconditions();
		login();
		Thread.sleep(3000);
		logout();
		postCondition();
	}
}
