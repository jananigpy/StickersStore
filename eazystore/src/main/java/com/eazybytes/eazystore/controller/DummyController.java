package com.eazybytes.eazystore.controller;
import com.eazybytes.eazystore.dto.UserDto;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.RequestEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/v1/dummy")
@Validated

public class DummyController {
    @PostMapping("/create-user")
    public String CreateUser(@RequestBody UserDto userDto){
        System.out.println(userDto);
       return "User Created Successfully";
    }

    @PostMapping("/request-entity")
    public String CreateUserWithEntity(RequestEntity<UserDto> requestEntity){
        HttpHeaders headers = requestEntity.getHeaders();
        UserDto userDto = requestEntity.getBody();

        return "User Created Successfully";
    }

    @GetMapping("/headers")
    public String readHeaders(@RequestHeader(name="user-agent") String userAgent,
                              @RequestHeader(name="user-Location", required=false) String userLocation){

        return "Received headers with value: "+ userAgent + " Received headers with location "+ userLocation;
    }
    @GetMapping("/header")
    public String readHeaders(@RequestHeader HttpHeaders headers){
         List<String> location = headers.get("User-Location");
        return "Received headers with value: "+ headers.toString();
    }
    @GetMapping("/search")
    public String SearchUser(@Size(min=5,max=30) @RequestParam(required=false, defaultValue = "Guest",name="name") String userName){

        return "Searching for user: "+ userName;
    }

    @GetMapping("/multiple-search")
    public String multipleSearch(@RequestParam Map<String,String> params){

        return "Searching for user: "+ params.get("firstName") + " "+ params.get("lastName");
    }

    @GetMapping({"/user/{userId}/posts/{postId}","/user/{userId}"})
    public String getUser(@PathVariable(name="userId") String id,@PathVariable(required = false) String postId){

        return "Searching for user: "+ id+"and post: "+postId;
    }

    @GetMapping({"/user/map/{userId}/posts/{postId}","/user/map/{userId}"})
    public String getUserUsingMap(@PathVariable Map<String,String> pathVariables){

        return "Searching for user: "+ pathVariables.get("userId")+" postid "+ pathVariables.get("postId");
    }

}
