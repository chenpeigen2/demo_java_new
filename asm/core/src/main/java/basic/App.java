package basic;

import org.objectweb.asm.ClassReader;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.ClassNode;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class App {
    public static void main(String[] args) {
        System.out.println(1);
    }

    public static void dealWithStatic(File f) throws IOException {
        ClassReader reader = new ClassReader(new FileInputStream(f));
        ClassNode node = new ClassNode(Opcodes.ASM9);
        reader.accept(node, 0);

        System.out.println();
    }
}
