package Controller;

import org.springframework.stereotype.Component;

@Component
public class Airtel implements Sim {

	@Override
	public void insert() {
		System.out.println("Airtel sim added");
		
	}

}
