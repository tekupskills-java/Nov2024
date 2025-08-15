package Interface;

interface AA{
    void test1(int a);
    void test2();
}

abstract class TestAbstract implements AA{

}
public class AbstractClassImplementsInterface implements AA{

    @Override
    public void test1(int a) {

    }

    @Override
    public void test2() {

    }
}
