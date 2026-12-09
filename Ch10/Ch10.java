import java.io.*;
public class Ch10 {
    public static void main(String[] args) throws IOException {
        System.out.println("Классы ввода-вывода");
        /*Чтение массива байтов с клавиатуры
        byte[] data = new byte[10];
        System.out.println("Введите последовательность символов в одну строку");
        System.in.read(data);
        System.out.print("Введенные символы: ");
        for(int i = 0; i < data.length; i++)
            System.out.print((char) data[i]);
        System.out.println();

        //Использование метода Sytam.out.write()
        int b;
        b = 'X';
        System.out.write(b);
        System.out.write('\n');


        //Отображение содержимого текстового файла
        int i;
        FileInputStream fin;
        //Проверяется параметр при запуске программы
        if(args.length != 1) {
            System.out.println("Запуск программы: java Pr10 <имя_файла>");
            return;
        }
        try {
            fin = new FileInputStream(args[0]);
        }
        catch (FileNotFoundException exc) {
            System.out.println("Не удалось открыть файл " + args[0]);
            return;
        }
        try {
            //Чтение байтов последовательно до признака окончания файла
            System.out.println("Содержимое файла " + args[0] + ":");
            do {
                i = fin.read();
                if(i != -1)
                    System.out.print((char) i);
            } while (i != -1);
    }
        catch (IOException exc) {
            System.out.println("Произошла ошибка при чтении файла " + args[0]);
        }
        try{
            fin.close();
        }
        catch (IOException exc) {
            System.out.println("Не удалось закрыть файл");
        }

        //закрытие файла при помощи инструкции finally

        int i;
        //Инициализация переменной fin
        FileInputStream fin = null;
        //Проверяется параметр при запуске программы
        if(args.length != 1) {
            System.out.println("Запуск программы: java Pr10 <имя_файла>");
            return;
        }
        try {
            fin = new FileInputStream(args[0]);
        }
        catch (FileNotFoundException exc) {
            System.out.println("Не удалось открыть файл " + args[0]);
            return;
        }
        try {
            //Чтение байтов последовательно до признака окончания файла
            System.out.println("Содержимое файла " + args[0] + ":");
            do {
                i = fin.read();
                if(i != -1)
                    System.out.print((char) i);
            } while (i != -1);
        }
        catch (IOException exc) {
            System.out.println("Произошла ошибка при чтении файла " + args[0]);
        }
        finally {
            //Закрытие файла при возникновении любого исключения или при завершении программы
            try {
                if(fin != null)
                    fin.close();
            }
            catch (IOException exc) {
                System.out.println("Ошибка при закрытии файла");
            }


        //Запись и чтение двоичных данных
        int i =10;
        double d = 1023.56;
        boolean b = true;
        try (DataOutputStream dataOut = new DataOutputStream (new FileOutputStream ("testdata.txt"))) {
            System.out.println("Записывается " + 1);
            dataOut.writeInt(i);

            System.out.println("Записывается " + d);
            dataOut.writeDouble(d);

            System.out.println("Записывается " + b);
            dataOut.writeBoolean(b);

            System.out.println("Записывается " + 12.2 * 7.4);
            dataOut.writeDouble(12.2 * 7.4);
        }
        */

        //Сравнение файлов

        int i, j = 0;
        //Проверка параметров запуска программы
        if(args.length != 2) {
            System.out.println("Запуск программы: java Pr10 <Имя 1-го файла> <Имя 2-го файла>");
            return;
        }
        //Процесс сравнения
        try (InputStream f1 = new FileInputStream(args[0]);
        FileInputStream f2 = new FileInputStream(args[1])) {

            do {
                i = f1.read();
                j = f2.read();
                if (i != j)
                    break;
            }
            while (i != -1 && j != -1);
            if (i != j)
                System.out.println("Содержимое файлов отличаются");
            else
                System.out.println("Содержимое файлов совпадает");
        }
        catch (IOException exc) {
            System.out.println("Ошибка ввода-вывода");
        }
    }
}


