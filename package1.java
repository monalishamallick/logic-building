package package 1;
public class  hello{
public void say hello(){
system.out.println("hello from package 1")
 }
}
package package 2;
import package 1,hello;
public class example {
hello.hello=new hello();
hello.say hello();
}
}