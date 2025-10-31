package model;

public class Scanner implements ScannerDevice{
 
    @Override
	public void scanDocument(String content) {
		// Fax não suporta digitalização
	System.out.println(" Scanner: Digitalizando documeto \n " +content);
    }

	@Override
	public void xeroxDocument(String content) {
		// Fax não suporta xerox
		System.out.println("Scanner: Fazendo xerox do documento: \n" + content);
	}
}

