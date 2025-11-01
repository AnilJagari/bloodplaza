package com.bloodplaza.bloodplaza.config;

import com.bloodplaza.bloodplaza.model.State;
import com.bloodplaza.bloodplaza.model.District;
import com.bloodplaza.bloodplaza.model.Mandal;
import com.bloodplaza.bloodplaza.repository.StateRepository;
import com.bloodplaza.bloodplaza.repository.DistrictRepository;
import com.bloodplaza.bloodplaza.repository.MandalRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(StateRepository stateRepo,
                                   DistrictRepository districtRepo,
                                   MandalRepository mandalRepo) {
        return args -> {

            // ✅ Avoid duplicating data if already present
            if (stateRepo.count() == 0) {
                // Add states
                State ts = new State();
                ts.setName("Telangana");
                stateRepo.save(ts);

                State ap = new State();
                ap.setName("Andhra Pradesh");
                stateRepo.save(ap);

                // Add districts for Telangana
                District nalgonda = new District();
                nalgonda.setName("Nalgonda");
                nalgonda.setState(ts);
                districtRepo.save(nalgonda);

                District hyderabad = new District();
                hyderabad.setName("Hyderabad");
                hyderabad.setState(ts);
                districtRepo.save(hyderabad);

                // Add districts for Andhra Pradesh
                District guntur = new District();
                guntur.setName("Guntur");
                guntur.setState(ap);
                districtRepo.save(guntur);

                District vijayawada = new District();
                vijayawada.setName("Vijayawada");
                vijayawada.setState(ap);
                districtRepo.save(vijayawada);

                // Add mandals for Nalgonda
                Mandal chityal = new Mandal();
                chityal.setName("Chityal");
                chityal.setDistrict(nalgonda);
                mandalRepo.save(chityal);

                Mandal devarakonda = new Mandal();
                devarakonda.setName("Devarakonda");
                devarakonda.setDistrict(nalgonda);
                mandalRepo.save(devarakonda);

                // Mandals for Hyderabad
                Mandal ameerpet = new Mandal();
                ameerpet.setName("Ameerpet");
                ameerpet.setDistrict(hyderabad);
                mandalRepo.save(ameerpet);

                Mandal kukatpally = new Mandal();
                kukatpally.setName("Kukatpally");
                kukatpally.setDistrict(hyderabad);
                mandalRepo.save(kukatpally);

                // Mandals for Guntur
                Mandal mangalagiri = new Mandal();
                mangalagiri.setName("Mangalagiri");
                mangalagiri.setDistrict(guntur);
                mandalRepo.save(mangalagiri);

                Mandal tenali = new Mandal();
                tenali.setName("Tenali");
                tenali.setDistrict(guntur);
                mandalRepo.save(tenali);

                // Mandals for Vijayawada
                Mandal penamaluru = new Mandal();
                penamaluru.setName("Penamaluru");
                penamaluru.setDistrict(vijayawada);
                mandalRepo.save(penamaluru);

                Mandal poranki = new Mandal();
                poranki.setName("Poranki");
                poranki.setDistrict(vijayawada);
                mandalRepo.save(poranki);

                System.out.println("✅ Sample states, districts, and mandals added successfully!");
            } else {
                System.out.println("✅ Location data already present — skipping initialization.");
            }
        };
    }

}
