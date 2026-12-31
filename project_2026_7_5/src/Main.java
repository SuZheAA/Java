import java.util.Objects;

class Person{
    public String id;

    public Person(String id){
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return Objects.equals(id, person.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
public class Main {

    public static void main(String[] args) {
//        HashBuck hashBuck = new HashBuck();
//        hashBuck.push(1,1);
//        hashBuck.push(11,11);
//        hashBuck.push(14,14);
//        hashBuck.push(4,4);
//        hashBuck.push(2,2);
//        hashBuck.push(15,15);
//        hashBuck.push(6,6);
//        hashBuck.push(5,5);
//
//        System.out.println(hashBuck.getVal(11));
        Person person1 = new Person("1234");
        Person person2 = new Person("1234");

        System.out.println(person1.hashCode());
        System.out.println(person2.hashCode());

        System.out.println(person1.equals(person2));

    }
}