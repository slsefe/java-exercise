import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

public class MyClassLoader extends ClassLoader {
    private final String classPath; // 类路径

    public MyClassLoader(String classPath) {
        this.classPath = classPath;
    }

    public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        String classPath = "/Users/baiyin/projects/java-exercise/target/classes/TestClass.class";
        // 创建自定义类加载器
        ClassLoader myClassLoader = new MyClassLoader(classPath);
        // 使用自定义类加载器加载TestClass
        Class<?> clazz = myClassLoader.loadClass("TestClass");
        // 打印类加载器
        System.out.println(clazz.getClassLoader());
    }

    @Override
    public Class<?> loadClass(String name) throws ClassNotFoundException {
        // 对于TestClass，打破双亲委派机制，自己加载
        if (name.equals("TestClass")) {
            return findClass(name);
        }
        return super.loadClass(name);// 委托父类加载
    }

    @Override
    protected Class<?> findClass(String name) throws ClassNotFoundException {
        byte[] classData = null;
        try (FileInputStream fis = new FileInputStream(classPath);
             ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
            byte[] buffer = new byte[1024];
            int len;
            while ((len = fis.read(buffer)) != -1) {
                bos.write(buffer, 0, len);
            }
            classData = bos.toByteArray();
        } catch (IOException e) {
            e.printStackTrace();
        }
        if (classData == null) {
            throw new ClassNotFoundException();
        }
        return defineClass(name, classData, 0, classData.length);
    }
}