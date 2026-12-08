public class StudentList {
    private static class Node{ // klasik singly linked list node classımız, listedeki her düğümü temsil eder.
        Student data;
        Node next;
        Node (Student data){
            this.data = data;
            this.next = null;
        }
    }
    private  Node head;
    public StudentList(){
        this.head = null;}
    //Listeye yeni öğrenci eklememizi sağlayan kısım..
    public void addStudent(Student s){
        Node newNode = new Node(s);
        if(head == null){
            head = newNode;
            return;
        }
        Node current = head;
        while(current.next != null){
            current = current.next;
        }
        current.next = newNode; //Üst kısımdaki koşulu sağlamayan her türlü sonuncu olacağı için else eklemek yerine bu kısa satırla sona eklemeyi hallediyoruz.
    }
    public boolean removeStudent(int id){
        if(head == null){
            return false; //Liste boş olduğundan dolayı silinecek bir öğrenci yok.
        }
        if(head.data.getStudentId() == id){
            head = head.next;
            return true;//Silinecek öğrenci listenin ilk elemanıysa bu blok çalışacak.
        }
        Node current =head;
        while(current.next != null){
            if(current.next.data.getStudentId() == id){
                current.next = current.next.next; // Aradaki düğümü atlayıp direkt bir sonrakine bağlıyoruz ve silinmesini istediğimiz düğüm yok oluyor.
                return true;
            }
            current = current.next;// Bu satır liste içindeki hareketi sağlar ve eğer istenilen sonuç alınmazsa bir sonraki düğüm tekrar while döngüsüne girer.
        }

        return false; // ID listede bulunamadı
    }
    //Öğrenci ID si ile listeyi arar , Bulunca student nesnesini döndürür.
    public Student findStudent(int id){
        Node current = head;
        while(current != null){
            if(current.data.getStudentId() == id){
                return current.data;
            }
            current = current.next;
        }
        return null;
    }
    //Tüm listeyi ekrana yazdırır
    public void printList(){
        if(head == null){
            System.out.println("Student list is empty.");
            return;
        }

        Node current = head;
        while(current != null){
            System.out.println(current.data);
            current = current.next;
        }
    }
}

