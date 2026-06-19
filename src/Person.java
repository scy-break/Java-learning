/*
封装：将属性私有化，提供公共的get和set方法来访问和修改属性的值。
为什么要封装？
1.提高了代码的重用性：通过封装，我们可以将一些通用的代码封装成一个类，
其他类可以通过调用这个类的方法来实现相同的功能，从而提高了代码的重用性。
2.提高了代码的可维护性：封装后的类，如果属性发生改变，
那么只需要修改封装类中的属性。
3.封装隐藏了细节，对于使用者来说，我们只需要知道这个类有哪些属性和方法，
而不需要关心这个类是如何实现的，这样就提高了代码的可读性和可维护性。
 */
public class Person {
    private String name;
    private int age;
    private  String secret;
    public Person(String name,int age,String secret){
        this.name=name;
        this.age=age;
        this.secret=secret;
    }
    public String getname(){
      return name;
    }
    public void setName(String name ){
        this.name =name;
    }
    public int getage(){
      return age;
    }
    public void setAge(int age) {
        if (age <= 0) {
            System.out.println("您输入的年龄不合法，必须大于0");
            return;
        } else {
            System.out.println("您输入的合法");
            this.age = age;
        }
    }
    public String getsecret(){
      return secret;
    }

    public void setsecret(String secret) {
        this.secret = secret;
    }
}
