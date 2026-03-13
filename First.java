package Stack;

public class first {
int size;
int top;
int stackdata[];
public first (int size){
    this.size = size;
    this.top = -1;
    this.stackdata = new int[size];
}
public void push (int data){
    if (top == size-1){
        System.out.println("Overflow");
    }
        else{
            top++;
            stackdata[top]=data;
            System.out.println("Data pushed into the stack");
        }

    }
