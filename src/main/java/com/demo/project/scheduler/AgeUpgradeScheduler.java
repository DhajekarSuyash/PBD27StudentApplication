package com.demo.project.scheduler;

import com.demo.project.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@Slf4j
public class AgeUpgradeScheduler {

    @Autowired
    private StudentService studentService;

  //  @Scheduled(fixedDelay = 10000)
    public void updateAge(){
    log.info("All Student : " + (long) studentService.getAllStudent().size());

    }

}
