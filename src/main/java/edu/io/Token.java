package edu.io;

public abstract class Token {
  private final int label;
  public Token(int label) {
    this.label = label;
  }
  public int getLabel(){
    return this.label;
  }
}