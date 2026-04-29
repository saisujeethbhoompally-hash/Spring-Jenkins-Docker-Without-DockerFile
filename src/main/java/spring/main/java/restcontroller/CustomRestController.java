package spring.main.java.restcontroller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value="/api")
public class CustomRestController {

	@GetMapping(value="/testdata")
	public String value() {
		return " just testing";
	}
}
