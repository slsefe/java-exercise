public class Demo57_1 {
    //默认父类加载器为AppClassLoader
    public static class ClassLoaderA extends ClassLoader {}

    //通过构造函数指定父类加载器
    public static class ClassLoaderB extends ClassLoader {
        public ClassLoaderB(ClassLoader parent) {
            super(parent);
        }
    }

    public static void main(String[] args) {
        ClassLoaderB loader = new ClassLoaderB(new ClassLoaderA());

        //demo.Demo57_1$ClassLoaderB@70dea4e
        System.out.println(loader);

        //demo.Demo57_1$ClassLoaderA@5c647e05
        System.out.println(loader.getParent());

        //sun.misc.Launcher$AppClassLoader@2a139a55
        System.out.println(loader.getParent().getParent());

        //sun.misc.Launcher$ExtClassLoader@33909752
        System.out.println(loader.getParent().getParent().getParent());

        //null
        System.out.println(loader.getParent().getParent().getParent().getParent());
    }
}