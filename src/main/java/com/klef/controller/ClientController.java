package com.klef.controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController()
@RequestMapping("/exam")

public class ClientController {
@GetMapping("/")
public String hello()
{
	return "HI Welcome to Jenkins Backend";
}
@GetMapping("/demo")
public List numbers()
{
	return Arrays.asList(1,2,3,4,5);
}
@GetMapping("/todaydate")
public String today()
{
	return "today date is 16-10-2025";
}
@GetMapping("/date")
public String date()
{
	return "TOday date " + LocalDate.now();
	
}
@GetMapping("/time")
public String time()
{
  return "Today time :"+ LocalTime.now().withNano(0);
}

@GetMapping("/greet/{name}")
public String greet(@PathVariable String name)
{
 return "Hello" + name;	
}
}
