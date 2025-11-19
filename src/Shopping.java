
import java.util.Arrays;
import java.util.Scanner;

public class Shopping {

    public static void main(String[] args) {
        System.out.println("Вас приветствует список покупок!");

        // создадим массив для хранения товаров
        String[] shoppingList = new String[2];
        boolean isExisted = false;
        int productCount = 0;

        // Создаем сканнер
        Scanner scanner = new Scanner(System.in);


        while (!isExisted) {
            System.out.println("Выберите одну из команд:");
            System.out.println("1. Добавить товар в список");
            System.out.println("2. Показать список");
            System.out.println("3. Очистить список");
            System.out.println("4. Завершить работу");

            String actionNumber = scanner.nextLine();

            switch (actionNumber) {
                case "1": {
                    String newItem = scanner.nextLine();
                    boolean isPresent = false;

                    for(String item : shoppingList) {
                        if(item != null && item.equalsIgnoreCase(newItem)) {
                            isPresent = true;
                            System.out.printf("Товар %s уже добавлен в список!\n", item);
                            System.out.println("--------------------------------------------");
                            break;
                        }
                    }
                    if(isPresent) {
                        break;
                    }

                    // Копируем один массив в другой с длинной в два раза больше исходного и перезаписываем ссылку
                    if (productCount >= shoppingList.length) {
                        shoppingList = Arrays.copyOf(shoppingList, 2 * shoppingList.length);
                    }
                    shoppingList[productCount++] = newItem;

                    System.out.printf("Товар %s добавлен в список под номером %d \n", newItem, productCount);
                    System.out.println("--------------------------------------------");
                    break;
                }
                case "2": {
                    if (productCount == 0) {
                        System.out.println("Ваш список товаров пуст.");
                    }
                    for (int i = 0; i < productCount; i++) {
                        System.out.printf("%d. %s \n", i + 1, shoppingList[i]);
                    }
                    System.out.println("--------------------------------------------");
                    break;
                }
                case "3": {
                    shoppingList = new String[8];
                    productCount = 0;
                    System.out.println("--------------------------------------------");
                    break;
                }
                case "4": {
                    isExisted = true;
                    break;
                }
                default: {
                    System.out.println("Неизвестная комманда!");
                    System.out.println("--------------------------------------------");
                }
            }
        }
    }
}