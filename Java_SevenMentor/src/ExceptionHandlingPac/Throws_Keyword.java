package ExceptionHandlingPac;

import java.io.FileReader;
import java.io.IOException;

public class Throws_Keyword {
	public void readFile() throws IOException {
	    FileReader fr = new FileReader("data.txt");
	    // caller must handle IOException
	}

}
