import java.util.Arrays;
void main(){
 
String name = IO.readln("Enter the String");
String name1[]= name.split("/");
String userName = name1[0];
String pwd = name1[1];

 
IO.println(name);
IO.println(Arrays.toString(name1));
IO.println(userName);
System.out.println(pwd);



}