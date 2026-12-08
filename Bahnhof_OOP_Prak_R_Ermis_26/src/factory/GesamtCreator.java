package factory;

import java.io.IOException;

public class GesamtCreator extends Creator {

	@Override
	public Product factoryMethode(String typ) throws IOException {
		
		if(typ.equals("csv")) {
			return new ReaderCsv();	
			
		}else if(typ.equals("txt")) {
			return new ReaderText();
			
		}else
			throw new IllegalArgumentException("Ungültig");
			
			
		
	}
	
	
}
