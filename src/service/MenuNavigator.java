package service;

import java.util.Scanner;

public class MenuNavigator {

    public void startMenu()

    {
        AddressBook contact = new AddressBook();
        var scanner = new Scanner(System.in);
        boolean active = true;


        String menu = """
                
                Адресная книга
                1 - новый контакт
                2 - удаление существующего контакта
                3 - вывод всех контактов
                4 - завершение работы""";

        while (active) {
            IO.println(menu); // выводи меню адресной книги
            String decision = scanner.nextLine();

            switch (decision) {
                case "1":
                    contact.addContact();
                    break;
                case "2":
                    IO.println("Введите ID контакта");
                    int id = scanner.nextInt();
                    contact.deleteContact(id);
                    scanner.nextLine();
                    break;
                case "3":
                    IO.println("Все контакты адресной книги");
                    contact.getAllContacts();
                    break;
                case "4":
                    active = false;
                    IO.println("\nПриложение закрывается");
                    break;
                default:
                    IO.println("Выбрана неверная операция! попробуйте заново.");
                    break;
            }


        }
    }
}
