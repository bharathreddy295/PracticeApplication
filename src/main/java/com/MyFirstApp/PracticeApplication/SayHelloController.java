package com.MyFirstApp.PracticeApplication;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class SayHelloController {
    @RequestMapping("say-hello")
    @ResponseBody
    public String sayHello(){
        return "Hello! what are you learning today? ";
    }
    @RequestMapping("say-hello-html")
    @ResponseBody
    public String sayHelloHtml() {
        String sb = "<html>" +
                "<head>" +
                "<title> My First HTML Page - Changed</title>" +
                "</head>" +
                "<body>" +
                "My first html page with body - Changed" +
                "</body>" +
                "</html>";

        return sb;
    }
}
// http://localhost:8080/say-hello
