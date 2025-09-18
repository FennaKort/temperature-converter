package app;

public class Temperature {
	private double ftemp = 0.0;

	public Temperature(double fInput) {
		ftemp = fInput;
	}

	public void setFahrenheit(double ftemp) {
		this.ftemp = ftemp;
	}

	public double getFahrenheit() {
		return this.ftemp;
	}

	public double celsius() {
		double ftemp = getFahrenheit();
		double celsius = ((5.0 / 9.0) * (ftemp - 32.0));
		//learned I need to use decimal if i want it to be double not int, as per https://coderanch.com/t/684813/java/Double-division-stay
		return celsius;
	}

	public double kelvin() {
		double ftemp = getFahrenheit();
		double kelvin = (((5.0 / 9.0) * (ftemp - 32.0)) + 273.0);
		return kelvin;
	}
}
