package be.kdg.integration3.spinealign;

import be.kdg.integration3.spinealign.model.repositories.MeasurementRepo;
import be.kdg.integration3.spinealign.model.repositories.UserRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class JDBCRunner implements CommandLineRunner {

    UserRepo userRepo;
    MeasurementRepo msmtRepo;

    public JDBCRunner(UserRepo userRepo, MeasurementRepo msmtRepo) {
        this.userRepo = userRepo;
        this.msmtRepo = msmtRepo;
    }

    @Override
    public void run(String... args) throws Exception {

        userRepo.createUserTable();
        msmtRepo.createMsmtTable();

    }
}
