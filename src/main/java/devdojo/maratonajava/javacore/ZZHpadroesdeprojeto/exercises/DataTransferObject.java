package main.java.devdojo.maratonajava.javacore.ZZHpadroesdeprojeto.exercises;

public class DataTransferObject {
    private String fullName;
    private String email;
    private String city;


    public static final class DataTransferObjectBuilder {
        private String fullName;
        private String email;
        private String city;

        private DataTransferObjectBuilder() {
        }

        public static DataTransferObjectBuilder builder() {
            return new DataTransferObjectBuilder();
        }

        public DataTransferObjectBuilder fullName(String fullName) {
            this.fullName = fullName;
            return this;
        }

        public DataTransferObjectBuilder email(String email) {
            this.email = email;
            return this;
        }

        public DataTransferObjectBuilder city(String city) {
            this.city = city;
            return this;
        }

        public DataTransferObject build() {
            DataTransferObject dataTransferObject = new DataTransferObject();
            dataTransferObject.fullName = this.fullName;
            dataTransferObject.city = this.city;
            dataTransferObject.email = this.email;
            return dataTransferObject;
        }
    }

    public static DataTransferObject toDto(Person person, Address address){
        return DataTransferObjectBuilder.builder()
                .fullName(person.getFirstName() + " " + person.getLastName())
                .city(address.getCity())
                .email(person.getEmail())
                .build();
    }


    @Override
    public String toString() {
        return "DataTransferObject{" +
                "fullName='" + fullName + '\'' +
                ", email='" + email + '\'' +
                ", city='" + city + '\'' +
                '}';
    }
}

class Person {
    private String firstName;
    private String lastName;
    private String email;
    private String password;



    private Person(String firstName, String lastName, String email, String password) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
    }

    public static final class PersonBuilder {
        private String firstName;
        private String lastName;
        private String email;
        private String password;

        private PersonBuilder() {
        }

        public static PersonBuilder builder() {
            return new PersonBuilder();
        }

        public PersonBuilder firstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        public PersonBuilder lastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        public PersonBuilder email(String email) {
            this.email = email;
            return this;
        }

        public PersonBuilder password(String password) {
            this.password = password;
            return this;
        }

        public Person build() {
            return new Person(firstName, lastName, email, password);
        }
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
}

class Address {
    private String street;
    private String city;
    private String zipCode;

    public Address(String street, String city, String zipCode) {
        this.street = street;
        this.city = city;
        this.zipCode = zipCode;
    }

    public String getStreet() {
        return street;
    }

    public String getCity() {
        return city;
    }

    public String getZipCode() {
        return zipCode;
    }
}

class PersonResponseDTO {
    public static void main(String[] args) {
        Person person = Person.PersonBuilder.builder().firstName("Breno").lastName("Pamponé").email("breno.pampone@gmail.com").password("devdojo").build();
        Address address = new Address("Soares Lopes", "Jequié", "0060-4");
        DataTransferObject dto = DataTransferObject.toDto(person, address);
        System.out.println(dto);
    }
}
