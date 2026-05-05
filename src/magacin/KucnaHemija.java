package magacin;

import java.time.LocalDate;

public class KucnaHemija extends Artikl{
	private LocalDate datum;

	public LocalDate getDatum() {
		return datum;
	}

	public void setDatum(LocalDate datum) {
		this.datum = datum;
	}
	
	@Override
	public String toString() {
		return "Kucna hemija: " + super.toString() + "datum: " + datum;
	}
}
