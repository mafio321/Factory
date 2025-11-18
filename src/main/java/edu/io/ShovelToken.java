package edu.io;

public class ShovelToken extends Token{

    public ShovelToken(int label) {
        super(label);
    }

    public Integer durability() {
        return getLabel();
    }

}
