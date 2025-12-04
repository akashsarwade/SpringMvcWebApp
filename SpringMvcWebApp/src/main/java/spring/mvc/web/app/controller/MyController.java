package spring.mvc.web.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class MyController {

//	@RequestMapping(value = "/helloPage", method = RequestMethod.GET)
	@RequestMapping("/helloPage")
	public ModelAndView openHelloPage() {

		System.out.println("Hello Page opened and method executed...");
		ModelAndView model = new ModelAndView();
		model.setViewName("hello");
		return model;
	}

}
