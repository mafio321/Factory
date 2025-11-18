package edu.io;

public class TokenFactory {
    public static EmptyToken createEmptyToken(){
        return new EmptyToken(0);
    }
    public static GoldToken createGoldToken(){
        return new GoldToken(5);
    }
    public static GoldToken createGoldToken(int amount){
        return new GoldToken(amount);
    }
    public static FoodToken createFoodToken(){
        return new FoodToken(5);
    }
    public static FoodToken createFoodToken(int amount){
        return new FoodToken(amount);
    }
    public static ShovelToken createShovelToken(){
        return new ShovelToken(5);
    }
    public static ShovelToken createShovelToken(int durability){
        return new ShovelToken(durability);
    }
}