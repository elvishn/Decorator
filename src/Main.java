//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Animal cat = new Cat();
    Animal dog = new Dog();
    Animal beautiDragon = new BeautifulAnimalDecorator(new Dragon());

    cat.walk();
    dog.walk();
    beautiDragon.walk();
}
