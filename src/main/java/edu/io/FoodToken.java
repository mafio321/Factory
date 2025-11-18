package edu.io;

public class FoodToken extends Token{

    public FoodToken(int label) {
        super(label);
    }

    public Integer amount() {
        return getLabel();
    }

}
