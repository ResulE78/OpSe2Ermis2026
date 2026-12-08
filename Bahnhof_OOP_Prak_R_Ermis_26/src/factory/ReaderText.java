package factory;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReaderText extends Product {
	private BufferedReader ein;
	
	public ReaderText() throws IOException{
		ein= new BufferedReader(new FileReader("src/BahnhoefeAmt.txt"));
	}

	@Override
	public String[] leseAusDatei() throws IOException {
			String[] ergebnisZeile= new String[5];
			String zeile = ein.readLine();
			int i=0;
			while(i<ergebnisZeile.length) {
				ergebnisZeile[i]=zeile;
				zeile=ein.readLine();
				i++;
			}
			return ergebnisZeile;
	}

	@Override
	public void schlisseDatei() throws IOException {
		if(ein!=null) {
			ein.close();
		}
		
	}

}
