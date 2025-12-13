package ci.youstra.digitalbanking.service;

import ci.youstra.digitalbanking.entity.User;

public interface UserService {
    boolean isPasswordValid(User user, String password);

    void updateConnectedUserPassword(String oldPassword, String newPassword);
}
