package me.scpark.springdeveloper;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldController {

//    @GetMapping("/hello")
//    public String hello(){
//        return "권순규";
//    }


//    @GetMapping("/student")
//    public Student getStudent(){
//        return new Student("sungyu", "kwon");
//    }

    // http://localhost8080/student?firstName=sun&lastName=kwon
    @GetMapping("/student")
    public Student getStudent(@RequestParam("firstName") String firstName, @RequestParam("lastName") String lastName){
        return new Student(firstName, lastName);
    }

//    http://localhost8080/student/sun/kwon
    @GetMapping("/student/{firstName}/{lastName}")
    public Student getStudent2(@PathVariable("firstName") String firstName, @PathVariable("lastName") String lastName){
        return new Student(firstName, lastName);
    }

    @GetMapping("/hello")
    public String getName(@RequestParam("name") String name){
        return "반갑습니다."+name+"님!";
    }
}
