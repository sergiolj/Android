package ucsal.edu.br.hello.dao;

import java.util.ArrayList;

import ucsal.edu.br.hello.model.Contact;

public class ContactDao {
    private final ArrayList<Contact> contactsList;
    private static ContactDao instance = null;

    private ContactDao(){
       contactsList  = new ArrayList<>();
       createList();
    }

    public static ContactDao getInstance(){
        if(instance == null){
            instance = new ContactDao();
        }
        return instance;
    }
    public void createList(){
        contactsList.add(new Contact("Tony Stark", "tony@stark.ind", "55-5552553"));
        contactsList.add(new Contact("Natasha Romanov", "blackwidow@shield.gov", "55-23245132"));
        contactsList.add(new Contact("Bruce Banner", "strongestAvenger@stark.ind", "55-3424324"));
        contactsList.add(new Contact("Nick Fury", "fury@shield.gov", "55-27382783"));
        contactsList.add(new Contact("Steve Rogers", "rogers@shield.gov", "55-273811283"));
        contactsList.add(new Contact("Thor Odinson", "mightthor@shield.gov", "55-2112273"));
        contactsList.add(new Contact("Clint Barton", "hawk@shield.gov", "55-11223273"));
        contactsList.add(new Contact("Octo Octávius", "octo@oscorp.com", "55-232811283"));
        contactsList.add(new Contact("Norman Osborn", "norman@oscorp.com", "55-332112273"));
        contactsList.add(new Contact("Petter Parker", "pparker@dailybugle.com", "55-323431273"));
    }

    public void reset(){
        contactsList.clear();
        createList();
    }

    public ArrayList<Contact> getContactsList() {
        return contactsList;
    }
}
