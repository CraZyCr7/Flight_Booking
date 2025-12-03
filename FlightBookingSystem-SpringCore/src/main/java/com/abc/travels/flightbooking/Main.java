package com.abc.travels.flightbooking;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import com.abc.travels.flightbooking.controller.FlightBookingController;

public class Main {
    public static void main(String[] args) {

        ClassPathXmlApplicationContext ctx =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        FlightBookingController controller =
                ctx.getBean("flightBookingController", FlightBookingController.class);

        controller.start();
        ctx.close();
    }
}
