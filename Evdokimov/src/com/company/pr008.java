package com.company;
//Генерация исключений "вручную"
public class pr008 {
    public static void main(String[] args) {

            try {
                System.out.println("Перед генерацией исключения");
                throw new ArithmeticException();
            }
            catch (ArrayIndexOutOfBoundsException exc) {

            }
    }
}
