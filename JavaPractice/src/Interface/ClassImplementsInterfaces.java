package Interface;

interface A{
    void test();
}

interface B {
    void show();
}

interface Z{
    void multiply();
}

interface C extends A,B, Z{
    int addition();
    //total abstract methods?   =>
}

class ABCDE implements A, B, C{

    @Override
    public void test() {

    }

    @Override
    public void show() {

    }

    @Override
    public int addition() {
        return 0;
    }

    @Override
    public void multiply() {

    }
}
public class ClassImplementsInterfaces implements C{

    public void test() {

    }

    public void show() {

    }

    public int addition() {
        return 0;
    }

    @Override
    public void multiply() {

    }
}

