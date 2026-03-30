import org.mindrot.jbcrypt.BCrypt;

public class GenerateHash {
    public static void main(String[] args) {
        System.out.println("Generating bcrypt hashes...");
        
        String[] passwords = {"admin", "manager", "user1", "password"};
        
        for (String pwd : passwords) {
            String hash = BCrypt.hashpw(pwd, BCrypt.gensalt());
            System.out.println("Password: " + pwd);
            System.out.println("Hash: " + hash);
            System.out.println();
        }
    }
}
