public class UserService {

    public boolean register(User user) {

        if (user == null) {
            return false;
        }

        if (user.getName() == null || user.getName().isBlank()) {
            return false;
        }

        if (user.getAge() < 18) {
            return false;
        }

        if (user.getEmail() == null || !user.getEmail().contains("@")) {
            return false;
        }

        return true;
    }
}
