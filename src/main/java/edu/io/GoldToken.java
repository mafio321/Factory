package edu.io;

public class GoldToken extends Token{
    public GoldToken(int label) {
        super(label);
    }
    public Integer amount() {
        return getLabel();
    }

}
