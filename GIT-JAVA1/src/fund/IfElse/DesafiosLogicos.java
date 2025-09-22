package fund.IfElse;

public class DesafiosLogicos {
	
	public static void main(String[] args) {
		
		boolean t1 = true;
		boolean t2 = false;
		
		boolean tv50 = t1 && t2;
		boolean tv32 = t1 || t2;
		boolean sorvete = t1 ^ t2;
		if (tv50) {
			System.out.println("A TV de 50 foi comprada!");
		} else if (tv32){
			System.out.println("A TV de 32 foi comprada!");
		} else {
			System.out.println("Nenhuma TV foi comprada!");
		}
		if (sorvete) {
			System.out.println("A Familia foi tomar Sorvete!");
		} else {
			System.out.println("A Familia não foi tomar Sorvete!");
		}
	}

}
