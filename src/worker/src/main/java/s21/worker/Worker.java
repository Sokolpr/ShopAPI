package s21.worker;


import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import s21.di.SchedulingConfiguration;
import s21.service.WorkerService;

import java.util.concurrent.TimeUnit;

@Component
@RequiredArgsConstructor
public class Worker {
    private  final WorkerService service;
    private final SchedulingConfiguration schedulingConfiguration;


    @Scheduled(
            initialDelayString = "${scheduler.initial-delay-seconds}",
            fixedDelayString = "${scheduler.fixed-delay-seconds}",
            timeUnit = TimeUnit.SECONDS
    )
    public void generatePriceEvent(){
        if(schedulingConfiguration.enabled()){
            service.generateChangePrice();
        }
    }

    @Scheduled(
            initialDelayString = "${scheduler.initial-delay-seconds}",
            fixedDelayString = "${scheduler.fixed-delay-seconds}",
            timeUnit = TimeUnit.SECONDS
    )
    public void generateCountEvent(){
        if(schedulingConfiguration.enabled()){
            service.generateChangeCount();
        }
    }


}
