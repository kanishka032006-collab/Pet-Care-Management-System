abstract class Pet {

    private String petName;
    private String petType;

    Pet(String petName, String petType) {
        this.petName = petName;
        this.petType = petType;
    }

    public String getPetName() {
        return petName;
    }

    public String getPetType() {
        return petType;
    }

    abstract void displayDetails();
}

class Dog extends Pet {

    Dog(String name) {
        super(name, "Dog");
    }

    @Override
    void displayDetails() {
        System.out.println("Pet Name: " + getPetName());
        System.out.println("Pet Type: " + getPetType());
    }
}

class Cat extends Pet {

    Cat(String name) {
        super(name, "Cat");
    }

    @Override
    void displayDetails() {
        System.out.println("Pet Name: " + getPetName());
        System.out.println("Pet Type: " + getPetType());
    }
}