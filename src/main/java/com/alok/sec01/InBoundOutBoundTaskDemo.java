package com.alok.sec01;

import ch.qos.logback.core.testUtil.RunnableWithCounterAndDone;

import java.util.concurrent.CountDownLatch;

public class InBoundOutBoundTaskDemo {
    private static final int MAX_THREAD = 10;

    public static void main(String[] args) throws InterruptedException {
        platformThreadDemon();
    }

    /**
     *  to create a simple java platform thread.
     */
    private static void platformThreadDemoOld() {
        for (int i = 0; i < MAX_THREAD; i++) {
            int j = i;
            new Thread(() -> Task.toIntensive(j)).start();
        }
    }

    /**
     * to create java platform thread using Thread.Builder.
     */
    private static void platformThreadDemo() {
        var builder = Thread.ofPlatform().name("alok", 1);
        for (int i = 0; i < MAX_THREAD; i++) {
            int j = i;
            Thread thread = builder
                    .unstarted(() -> Task.toIntensive(j));
            thread.start();
        }
    }

    /**
     * to create java demon thread using Thread.Builder  and countDownLatch.
     * @throws InterruptedException
     */
    private static void platformThreadDemon() throws InterruptedException {
        CountDownLatch countDownLatch = new CountDownLatch(MAX_THREAD);
        var builder = Thread.ofPlatform().daemon().name("demon", 1);
        for (int i = 0; i < MAX_THREAD; i++) {
            int j = i;
            Thread thread = builder
                    .unstarted(() -> {
                        Task.toIntensive(j);
                        countDownLatch.countDown();
                    });
            thread.start();
        }
        countDownLatch.await();
    }
}
