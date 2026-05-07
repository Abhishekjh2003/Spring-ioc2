package Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class jio  implements Sim{
	
	
	@Qualifier("airtel")
	@Autowired
	Sim s1;
	@Override
	public void insert() {
	System.out.println("jio sim added");
		
	}

	
	}
	


