public class QueueDemo {
    int size;
    int front, rear;
    int QData[];

    public QueueDemo(int size) {
        this.size = size;
        this.front = -1;
        this.rear = -1;
        this.QData = new int[size];
    }

    public void enqueue(int data) {
        if (rear == size - 1) {
            System.out.println("Overflow");
        } else {
            if (front == -1) {
                front++;
            }
            rear++;
            QData[rear] = data;
        }
    }

}
