package s21.service;

import s21.producer.dto.ChangeCountRequest;
import s21.producer.dto.ChangePriceRequest;

public interface WorkerService {

    ChangeCountRequest generateChangeCount();
    ChangePriceRequest generateChangePrice();

}
