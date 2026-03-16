package webbanhang.webbanhang.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import webbanhang.webbanhang.service.UserService;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserService userService;

    @Override
    public void run(String... args) {
        userService.createDefaultAdminIfMissing("Administrator", "admin@shoppro.local", "Admin@123");
    }
}
