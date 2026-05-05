package magacin;

import java.time.LocalDate;

public class KucnaHemija extends Artikl{
	private LocalDate datum;

	public LocalDate getDatum() {
		return datum;
	}

	public void setDatum(LocalDate datum) throws Exception {
		if (datum.isBefore(LocalDate.now())) {
			throw new Exception("Rok trajanja ne sme da bude iz proslosti");
		}
	}
	
	@Override
	public String toString() {
		return "Kucna hemija: " + super.toString() + "datum: " + datum;
	}
}
