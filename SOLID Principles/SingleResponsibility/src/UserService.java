public class UserService {
    private final UserRepository userRepository = new UserRepository();
    private final EmailService emailService = new EmailService();

    public void register(String email) {
        userRepository.save(email);
        emailService.sendWelcomeEmail(email);
    }
}
