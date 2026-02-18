package in.akash.service;

import in.akash.entity.Person;
import in.akash.repository.personRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PersonService {

    @Autowired
    personRepository personRepository;

    public Person save(Person person)
    {
        return personRepository.save(person);
    }

    public Person findById(Integer Id)
    {
        return personRepository.findById(Id).get();
    }
    public void deleteById(Integer Id)
    {
         personRepository.deleteById(Id);
    }
}
