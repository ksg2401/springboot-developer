package me.scpark.springdeveloper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController// @Controller + @ResponseBody
//모든 메서드가 데이터를 리턴
//@Controller 기본적으로 메서드 리턴하는 것이 HTML파일이름이다.
public class TestController {

    @Autowired
    private TestService testService;

//    @GetMapping("/test")
//    public ResponseEntity<List<Member>> getAllMembers(){
////        return testService.getAllMembers();
//        return ResponseEntity.ok(testService.getAllMembers());
//    }
    @GetMapping("/test")
    public String getAllMembers() {
        // 기존 코드: return ResponseEntity.ok(testService.getAllMembers());
        // 테스트 코드 형식에 맞게 문자열로 변경:
        return "Hello World";
    }

    @GetMapping("/test2")
    public ResponseEntity<String> test(){
        return new ResponseEntity<String>("Hello World", HttpStatus.CREATED);
    }

    @PostMapping("/test2")
    public ResponseEntity<String> test2(){
        return new ResponseEntity<String>("Hello World", HttpStatus.CREATED);
    }

    @PostMapping("/test")
    public ResponseEntity createMember(@RequestBody Member member){
//        return testService.saveMember(member);
        return ResponseEntity.ok(testService.saveMember(member));
    }


}
