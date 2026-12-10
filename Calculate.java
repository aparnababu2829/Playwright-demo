public class Calculate{

  public void Add(int a, int b){
  int c=a+b;
  System.out.println(c);
  }
  public void Sub(int a, int b){
  int c=a-b;
  System.out.println(c);
  }
  public void Mul(int a, int b){
  int c=a*b;
  System.out.println(c);
  }
  public void div(int a, int b){
  int c=a/b;
  System.out.println(c);
  }
  public static void main (String[] args){

    Calculate obj=new Calculate();
    obj.Add(10,20);
    obj.Sub(20,50);
    obj.Mul(8,9);
    obj.div(10,20);
    
    
 
  }}
    
