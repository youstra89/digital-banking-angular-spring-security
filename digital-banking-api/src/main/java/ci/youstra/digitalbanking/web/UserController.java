package ci.youstra.digitalbanking.web;

import ci.youstra.digitalbanking.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/update-password")
    public void updatePassword(String oldPassword, String newPassword){
        userService.updateConnectedUserPassword(oldPassword, newPassword);
    }
}
