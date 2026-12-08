package factory;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReaderCsv extends Product {
	private BufferedReader ein;
	
	public ReaderCsv() throws IOException{
		ein= new BufferedReader(new FileReader("src/Bahnhof.csv"));
	}

	@Override
	public String[] leseAusDatei() throws IOException {
		return ein.readLine().split(";");
	}

	@Override
	public void schlisseDatei() throws IOException {
		if(ein!=null) {
			ein.close();
		}
		
	}
	

}
