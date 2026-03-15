package com.alok.sec01;

import lombok.extern.slf4j.Slf4j;

import java.time.Duration;

@Slf4j
public class Task {

    public static void toIntensive(int i){

        try {
            log.info("Starting of I/O thread");
            Thread.sleep(Duration.ofSeconds(10));
            log.info("Ending of I/O thread");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
