package jdkversions.jdk16;

record RecordsDemo(int x, int y) {
    // Implicitly declared fields
//    private final int x;
//    private final int y;

    // Other implicit declarations elided ...

    // Implicitly declared canonical constructor
    RecordsDemo(int x, int y) {
        this.x = x;
        this.y = y;
    }
}
