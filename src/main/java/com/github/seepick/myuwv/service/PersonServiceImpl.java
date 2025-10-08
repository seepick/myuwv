package com.github.seepick.myuwv.service;

import com.github.seepick.myuwv.model.NewPersonRequest;
import com.github.seepick.myuwv.model.Person;
import com.github.seepick.myuwv.model.PersonDbo;
import com.github.seepick.myuwv.model.PersonUtil;
import com.github.seepick.myuwv.persistence.PersonDboRepository;
import lombok.extern.java.Log;
import lombok.val;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Log
public class PersonServiceImpl implements PersonService {

    private final PersonDboRepository repository;

    public PersonServiceImpl(@Autowired PersonDboRepository repository) {
        this.repository = repository;
    }

    public List<Person> findAll() {
        log.info("findAll()");
        return repository.findAll().stream()
                .map(PersonUtil::dboToDomain)
                .toList();
    }

    public Optional<Person> findPersonById(Long id) {
        log.info("findPersonById(id=" + id + ")");
        return repository.findById(id).map(PersonUtil::dboToDomain);
    }

    @Override
    public Person create(NewPersonRequest personRequest) {
        log.info("create(personRequest="+personRequest+")");
        val person = new PersonDbo(null, personRequest.name(), personRequest.age());
        val saved = repository.saveAndFlush(person);
        return PersonUtil.dboToDomain(saved);
    }
}

/*
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    public Product updateProduct(Long id, Product productDetails) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        product.setName(productDetails.getName());
        product.setPrice(productDetails.getPrice());

        return productRepository.save(product);
    }

    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        productRepository.delete(product);
    }
 */
