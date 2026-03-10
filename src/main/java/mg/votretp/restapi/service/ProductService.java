package mg.votretp.restapi.service;

import mg.votretp.restapi.model.Product;
import mg.votretp.restapi.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    @Autowired
    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> findAll(){
        return repository.findAll();
    }
    public Product findById(Long id){
        return repository.findById(id).orElseThrow();
    }
    public Product save(Product product){
        return repository.save(product);
    }

}
