package com.example.spring_boot_demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


@Controller
public class Mycalculators {
@GetMapping("/")
public String loadCalci()
{
	return "calculator.html";
}
	@GetMapping("/{op}")	
	public String calculate(@PathVariable String op, @RequestParam("num1") int a,@RequestParam("num2") int b, RedirectAttributes attributes )
	
	{
//	System.err.println("Calculator-logic performed")	;
//	attributes.addFlashAttribute("a",a);
//	attributes.addFlashAttribute("b",b);
//	attributes.addFlashAttribute("result",op.equals("add")?(a+b):op.equals("subtract")?(a-b):op.equals("multiply")?(a*b):(a/b));
		
//		if(op.equals("add")) {
//			attributes.addFlashAttribute("result", a+b);
//		}
//		if(op.equals("subtract")) {
//			attributes.addFlashAttribute("result", a-b);
//		}
//		if(op.equals("divide")) {
//			attributes.addFlashAttribute("result", a/b);
//		}x
//		if(op.equals("multiply")) {
//			attributes.addFlashAttribute("result", a*b);
//		}
	
		

			System.err.println("Calculator-logic performed")	;
			attributes.addFlashAttribute("a",a);
			attributes.addFlashAttribute("b",b);
			attributes.addFlashAttribute("result",op.equals("add")?(a+b):op.equals("subtract")?(a-b):op.equals("multiply")?(a*b):(a/b));
			return "redirect:/";
			}
//		switch (op) {
//		case add:
//			System.out.println("add"+a+b);
//			break;
//
//		default:
//			break;
//		}
//		
//		
//		
//	return "redirect:/";
//	}
	
	
	
//@GetMapping("/")
//public String loadCalci() {
//	return  "calculator.html";
//}
//@GetMapping("/add")
//public String add(ModelMap map, @RequestParam("num1") int x,@RequestParam("num2") int y )
//{
//	map.put("x", x);
//	map.put("y", y);
//	map.put("result", x+y);
//	return "calculator.html";
//}
//@GetMapping("/subtract")
//public String subtract(ModelMap map, @RequestParam("num1") int x,@RequestParam("num2") int y )
//{
//	map.put("x", x);
//	map.put("y", y);
//	map.put("result", x-y);
//	return "calculator.html";
//}
//@GetMapping("/multiply")
//public String multiply(ModelMap map, @RequestParam("num1") int x,@RequestParam("num2") int y )
//{
//	map.put("x", x);
//	map.put("y", y);
//	map.put("result", x*y);
//	return "calculator.html";
//}
//@GetMapping("/divide")
//public String divide(ModelMap map, @RequestParam("num1") int x,@RequestParam("num2") int y )
//{
//	map.put("x", x);
//	map.put("y", y);
//	map.put("result", x/y);
//	return "calculator.html";
//}
}
