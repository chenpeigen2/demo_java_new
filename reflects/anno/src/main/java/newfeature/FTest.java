package newfeature;

import java.util.ArrayList;
import java.util.List;

public class FTest {
    public static void main(String[] args) {
        List<@Test Comparable> list1 = new ArrayList<>();


        List<? extends Comparable> list2 = new ArrayList<@Test Comparable>();

        @Test String text;

        text = (@Test String) new Object();

        java.util.@Test Scanner console;

        console = new java.util.@Test Scanner(System.in);
    }
}
