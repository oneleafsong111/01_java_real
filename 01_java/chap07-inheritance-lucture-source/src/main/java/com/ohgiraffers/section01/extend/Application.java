package com.ohgiraffers.section01.extend;

public class Application {
    public static void main(String[] args) {
        Car car = new Car();
        car.soundHorn();
        car.run();
        car.soundHorn();
        car.stop();

        System.out.println("----------");
        FireCar fireCar = new FireCar();
        fireCar.soundHorn();
        fireCar.run();
        fireCar.soundHorn();
        fireCar.stop();
        fireCar.sprayWater();

        System.out.println("----------");
        RacingCar racingCar = new RacingCar();
        racingCar.soundHorn();
        racingCar.run();
        racingCar.soundHorn();
        racingCar.stop();
        racingCar.useBuster();

        System.out.println("----------");
        F1Car f1Car = new F1Car();
        f1Car.run();
        f1Car.soundHorn();
        f1Car.useBuster();
        f1Car.stop();



    }
}
