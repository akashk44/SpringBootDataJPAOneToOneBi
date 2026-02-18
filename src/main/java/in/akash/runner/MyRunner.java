package in.akash.runner;

import in.akash.entity.Passport;
import in.akash.entity.Person;
import in.akash.service.PassportService;
import in.akash.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class MyRunner implements ApplicationRunner {

    @Autowired
    PassportService passportService;

    @Autowired
    PersonService personService;


    @Override
    public void run(ApplicationArguments args) throws Exception {

        //personFunction();
        //passportFunction();
        persondelete();


    }

    private void persondelete() {
        personService.deleteById(1);
    }

    private void passportFunction() {

        Passport passport = new Passport();
        passport.setPassportId("113344");
        passport.setExpiryDate(LocalDate.of(2026,02,18));

        Person person1 = new Person();
        person1.setName("Ajit");

        passport.setPerson(person1);
        passportService.save(passport);
    }

    private void personFunction() {
        Person person = new Person();
        person.setName("akash");

        Passport passport = new Passport();
        passport.setPassportId("112233");
        passport.setExpiryDate(LocalDate.of(2026,02,17));
        person.setPassport(passport);
        personService.save(person);
    }
}
