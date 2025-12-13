public class BeautifulAnimalDecorator extends AnimalDecorator {
    public BeautifulAnimalDecorator(Animal decoratedAnimal) {
        super(decoratedAnimal);
    }

    @Override
    public void walk() {
        decoratedAnimal.walk();
        setBeautifulWalk(decoratedAnimal);
    }

    private void setBeautifulWalk(Animal decoratedAnimal) {
        System.out.println("This is setBeautifulWalk! And now animal walk very beautiful");
    }
}
