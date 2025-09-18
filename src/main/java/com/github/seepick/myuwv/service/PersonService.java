package com.github.seepick.myuwv.service;

import com.github.seepick.myuwv.model.Person;
import com.github.seepick.myuwv.model.PersonDbo;
import com.github.seepick.myuwv.model.PersonDto;
import com.github.seepick.myuwv.model.PersonUtil;
import com.github.seepick.myuwv.persistence.PersonDboRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonService {
    private final PersonDboRepository repository;

    public PersonService(@Autowired PersonDboRepository repository) {
        this.repository = repository;
    }

    public List<Person> findAll() {
        if(true) {
            throw new PersonInvalidException("artificial throw");
        }
        return repository.findAll().stream()
                .map(PersonUtil::dboToDomain)
                .toList();
    }
}

/*
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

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
