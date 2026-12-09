public class UseFinally {
    public static void genException(int what) {
        int t;
        int[] numbers = new int[2];
        System.out.println("Получено: " + what);
        try {
            switch (what){
                case 0:
                    t=10/what; //генерация автоматического исключения
                    break;
                case 1:
                    numbers[4] = 4; //генерация исключени, связанного с выходом за границы массива
                    break;
                case 2:
                    return; //выход из try без генерации исключения
            }
        }
        catch (ArithmeticException exc) {
            System.out.println("Деления на ноль - недопустимая операция");
            return; //выход из catch
        }
        catch (ArrayIndexOutOfBoundsException exc){
            System.out.println("Выход за границы массива");
        }
        finally{
            System.out.println("Выход из try (блок finally)");
        }
    }
}
