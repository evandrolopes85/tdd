package dev.evandro.estudoTdd.model;

public class Dollar {
	private int amount;
	
	public Dollar(int amount) {
		this.amount = amount;
	}
	
	public Dollar times(int multiplier) {
		return new Dollar(this.amount * multiplier);
	}
	
	public boolean equals(Object object) {
		if(object == null) return false;
		
		if(!(object instanceof Dollar)) {
			return false;
		}
		Dollar dollar = (Dollar)object;
		return amount == dollar.amount;
	}
}
