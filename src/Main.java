import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        calculator();
    }
    public static void calculator(){
        Scanner sc = new Scanner(System.in);
        boolean isOn=true;
        while(isOn){
            double num1=0;
            double num2=0;
            double result=0;
            boolean isActionRight=false;
            boolean isNum2Correct=false;
            boolean isCorrectOn=false;
            char action=' ';
            System.out.println("Введите первое число: ");
            num1=sc.nextInt();
            sc.nextLine();
            while(!isActionRight){
                System.out.println("Выберите действие(+,-,*,/): ");
                action=sc.nextLine().charAt(0);
                if(action!='+'&& action!='-'&& action!='*'&& action!='/'){
                    System.out.println("Неправильное действие!выберите подходящее ");
                }else{
                    isActionRight=true;
                }
            }
            while(!isNum2Correct){
                System.out.println("Введите второе число: ");
                num2=sc.nextInt();
                sc.nextLine();
                if((action=='/' && num2!=0)|| action!='/'){
                    isNum2Correct=true;
                }else{
                    System.out.println("На ноль делить нельзя!Введите другое число");
                    System.out.println();
                }
            }
            if(action=='+'){
                result=num1+num2;
            }else if(action=='-'){
                result=num1-num2;
            }else if(action=='*'){
                result=num1*num2;
            }else if(action=='/'){
                result=num1/num2;
            }
            System.out.println();
            System.out.println(num1+" "+action+" "+num2+" = "+result);
            int choice=0;
            while(!isCorrectOn){
                System.out.println("Продолжить?\n1: Да\n2: Нет");
                choice=sc.nextInt();
                sc.nextLine();
                if(choice!=1&&choice!=2){
                    System.out.println("Неккоректный ввод!выберите подходящий ответ ");
                }else{
                    isCorrectOn=true;
                }
            }
            if(choice==2){
                System.out.println("Завершение работы калькулятора...");
                isOn=false;
            }
        }
    }
}