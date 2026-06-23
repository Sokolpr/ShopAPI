package s21.service;

import s21.worker.dto.ChangeCountRequest;
import s21.worker.dto.ChangePriceRequest;

public interface WorkerService {

    ChangeCountRequest generateChangeCount();
    ChangePriceRequest generateChangePrice();

}
