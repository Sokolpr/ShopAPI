package s21.service;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import s21.repository.ProductRepository;
import s21.producer.dto.ChangeCountRequest;
import s21.producer.dto.ChangePriceRequest;

import java.util.Random;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WorkerServiceImpl implements WorkerService {
    private final ProductRepository repository;
    private final Random random = new Random();


    @Override
    public ChangeCountRequest generateChangeCount() {
        var id = getRandomId();

        var count = repository.getCountForProductById(id);

        var changeCount = random.nextInt(21)-10;

        if(count-changeCount>=0){
            return new ChangeCountRequest(id,count-changeCount);
        }
        throw new  RuntimeException ("Кол-во товара не может быть отрицательным");

    }

    @Override
    public ChangePriceRequest generateChangePrice() {
        var id = getRandomId();

        var price = repository.getPriceForProductById(id);

        var changePrice = random.nextInt(101)-50;
        int delta = price-changePrice;
        if(price-changePrice>=0){
            return new ChangePriceRequest(id,delta);
        }
        throw new  RuntimeException ("Цена товара не может быть отрицательным");
    }

    private UUID getRandomId(){
    var list = repository.getAllIdOfProduct();
    return  list.get(random.nextInt(list.size()));
    }


}
