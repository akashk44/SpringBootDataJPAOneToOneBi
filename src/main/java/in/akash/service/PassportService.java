package in.akash.service;

import in.akash.entity.Passport;
import in.akash.repository.passportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PassportService {

    @Autowired
    passportRepository passportRepository;

    public Passport save(Passport passport)
    {
        return passportRepository.save(passport);
    }

    public Passport findbyId(String Id)
    {
        return passportRepository.findById(Id).get();
    }

    public void deleteById(String Id)
    {
        passportRepository.deleteById(Id);
    }
}
