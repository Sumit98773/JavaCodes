public class thiskwrd { 
int id;
String name;
thiskwrd(int id,String name){
this.id = id;
this.name = name;
}
void display(){System.out.println(id+" "+name);}
public static void main(String args[]){ 
thiskwrd s1 = new thiskwrd(111,"Karan"); 
thiskwrd s2 = new thiskwrd(222,"Aryan"); 
s1.display();
s2.display();
}
}
