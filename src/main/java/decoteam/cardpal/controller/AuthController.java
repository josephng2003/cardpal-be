package decoteam.cardpal.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "Auth Controller", description = "Sign in and sign up controller, support authentication and authorization")
public class AuthController {

    @PostMapping("/sign-in")
    public void signIn () {

    }

    @PostMapping("/sign-up")
    public void signUp () {

    }

}
