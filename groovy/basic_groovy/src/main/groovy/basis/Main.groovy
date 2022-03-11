package basis

class Main {
    static void main(String[] args) {
        def str1 = '单引号'
        def str2 = "双引号"

        String a = "hello world"
//
        println("hello from ${str1}   ${str2}")
        println 'hello world from 1'
        println "hello world from 2"

//        java.util.ArrayList
        def numList = [1, 2, 3, 4, 5, 6]
        println(numList.class.name)

//        java.util.LinkedHashMap
        def map1 = ["width": 1024, "height": 768]
        print(map1.getClass().name)

        System.out.println("hello from java we are fucking amazing")
    }

    private def method1(int a, int b) {
        return a + b
    }

    def method2(def a, def b) {
        return a + b
    }
}
