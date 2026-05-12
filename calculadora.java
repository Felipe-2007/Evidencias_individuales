import javax.swing.JOptionPane;

public class calculadora {
    protected double resultado;
public static void main(String[]args){
    String elegir = JOptionPane.showInputDialog("seleccione la operacion : \n " +
        "1=suma \n " + 
        "2=resta \n " +
        " 3=multiplicacion \n " +
        "4=division \n " +
        "5=promedio \n " 
); 

String mensaje_1 = JOptionPane.showInputDialog("ingrese un el primer numero : ");
double num_1= Double.parseDouble(mensaje_1);
String mensaje_2 = JOptionPane.showInputDialog("ingrese el segundo numero :");
double num_2= Double.parseDouble(mensaje_2); 

switch (elegir) {
    case "1":
        suma suma1= new suma();
            suma1.suma_1(num_1,num_2);
            suma1.mostrar_resultados(num_1,num_2);

        break;
    case "2":
        resta resta1= new resta();
        resta1.resta_1(num_1,num_2);
        resta1.mostrar_resultados(num_1,num_2);
        break;
    case "3":
        multiplicacion mult_1= new multiplicacion();
        mult_1.multiplicacion_1(num_1,num_2);
        mult_1.mostrar_resultados(num_1,num_2);
        break;
    case "4":
        division div_1= new division();
        div_1.division_1(num_1,num_2);
        div_1.mostrar_resultados(num_1,num_2);
        break;
    case "5":
        promedio prom_1= new promedio();
        prom_1.promedio_1(num_1,num_2);
        prom_1.mostrar_resultados(num_1,num_2);
        break;
    default:
        JOptionPane.showMessageDialog(null, "Opción no válida");
}

  
    
    
    }
public  void mostrar_resultados(double num_1, double num_2){
    JOptionPane.showMessageDialog( null , "el resultado de la operacion es : "+ resultado );

}
}
