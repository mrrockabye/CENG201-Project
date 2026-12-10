public class RegistrationQueue {
    private static class Node {
        Student data;
        Node next;
        Node(Student data){
            this.data = data;
            this.next = null;
       }
    }
    //Tanımlamaları yapıyoruz
    private Node front;
    private Node rear;
    public RegistrationQueue(){
        this.front = null;
        this.rear = null;
    }
    //Sıraya yeni öğrenci ekliyoruz
    public void enqueue(Student s){
        Node newNode = new Node(s);
    if(rear == null){
        front = newNode;
        rear = newNode;
        return;
      }
    rear.next = newNode;
    rear = newNode;
    }
    //Sıradan öğrenci çıkarıyoruz, queuede first in first out mantığı olduğundan ilk öğrenci ilk çıkıyor.
    public Student dequeue(){
        if(front == null){
            System.out.println("The queue is empty, no student to process.");
                    return null;
        }
        Student removedStudent = front.data;
        front = front.next;
        if(front == null){
            rear = null;
        }
        return removedStudent;
    }
    //Sadece en üstteki öğrenciyi görmek için kullanacağımız blok
     public Student peek(){
        if(front == null){
            return null;
        }
        return front.data;
     }
     //Tüm sırayı yazdırmak için kullanacağımız blok
     public void printQueue(){
        if(front == null){
            System.out.println("There is no students in the queue to print.");
            return;
        }
        Node current = front;
        while(current!= null){
            System.out.println(current.data + " ");
            current = current.next;
        }
     }


}
