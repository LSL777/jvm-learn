package top.lslshiba.memorystructure;

/**
 * @author lsl
 */
public class HeapTest {

    public static void main(String[] args) {
        int result = createObjectAndGetId();
        System.out.println(result);
    }

    public static int createObjectAndGetId() {
        Person person = new Person(42);
        return person.getId();
    }

    static class Person {
        private int id;

        public Person(int id) {
            this.id = id;
        }

        public int getId() {
            return id;
        }
    }
}
