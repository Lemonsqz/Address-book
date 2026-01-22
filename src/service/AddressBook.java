package service;

import model.Contact;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class AddressBook {
    HashMap<Integer, Contact> contacts = new HashMap<>();
    private Integer arrayLentgh = 0;
    Scanner scanner = new Scanner(System.in);

    // Добавление\Изменение контакта
    public void addContact() {

        System.out.println("Новый контакт");
        System.out.println("Введите Ф. И. О. контакта: ");
        String name = scanner.nextLine();
        System.out.println("Должность: ");
        String position = scanner.nextLine();
        System.out.println("Дата рождения: ");
        String bornData = scanner.nextLine();
        System.out.println("Номер телефона: ");
        String phoneNumber = scanner.nextLine();
        System.out.println("Адрес электронной почты: ");
        String Email = scanner.nextLine();

        Integer existId = null;
        for (Map.Entry<Integer, Contact> entry : contacts.entrySet()) {
            // проверка совпадения имени, убрав все пробелы+нижний регистр
            if (entry.getValue().getName().toLowerCase().replaceAll(" ", "").equals(name.toLowerCase().replaceAll(" ", ""))) {
                existId = entry.getKey();
            }
        }
        Contact addPerson = new Contact(name, position, bornData, phoneNumber, Email);
        if (existId != null) {
            // если имя есть в списке, изменяем контакт
            contacts.put(existId, addPerson);
            System.out.println("Пользователь " + addPerson.getName() + " уже присутствует в списке контактов,\n" +
                    "он будет обновлен в соответсвии с новыми данными");

        } else {
            // если имени нет в списке, то добавляем в список
            contacts.put(arrayLentgh, addPerson);
            System.out.println("Новый контакт добавлен");
            arrayLentgh++;
        }


    }

    // вывод всех контактов
    public void getAllContacts() {
        for (Map.Entry<Integer, Contact> entry : contacts.entrySet()) {
            System.out.println("ID: " + entry.getKey() +
                    "\nФ.И.О.: " + entry.getValue().getName() +
                    "\nДолжность: " + entry.getValue().getPosition() +
                    "\nДата рождения: " + entry.getValue().getBornData() +
                    "\nНомер телефона: " + entry.getValue().getPhoneNumber() +
                    "\nАдрес электронной почты: " + entry.getValue().getEmail() + "\n");
        }

    }

    // удаление контакта по ID
    public void deleteContact(int id) {

        if (contacts.containsKey(id)) {
            contacts.remove(id);
            System.out.println("Контакт с ID: " + id + " удален");
        } else {
            System.out.println("Контакт с ID: " + id + " не найден");
        }

    }


}
