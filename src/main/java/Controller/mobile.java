package Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
@Component
public class mobile {
	
	//@Qualifier("jio")
	@Autowired
	Sim s1;
	
	public void add()
	{
		s1.insert();
	}

}
