package ci.youstra.digitalbanking.service;

import ci.youstra.digitalbanking.entity.User;
import ci.youstra.digitalbanking.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public boolean isPasswordValid(User user, String password) {

        if (user != null) {
            // Utilisez une méthode de hachage sécurisée pour comparer les mots de passe
            return new BCryptPasswordEncoder().matches(password, user.getPassword());
        }

        return false;
    }

    @Override
    public void updateConnectedUserPassword(String oldPassword, String newPassword) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = null;
        try {
            user = userRepository.findByEmail(authentication.getName()).orElseThrow(() -> new Exception("Aucun utilisateur rencontré avec les informations fournies"));
            if(!isPasswordValid(user, oldPassword)) {
                throw new Exception("L'ancien mot de passe saisi n'est pas valide");
            }

            user.setPassword(new BCryptPasswordEncoder().encode(newPassword));
            userRepository.save(user);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
