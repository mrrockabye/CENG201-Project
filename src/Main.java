public class Main{
    public static void main(String[] args){
        System.out.println("-/ Task 1 : Singly Linked List Test /-");
        StudentList studentList = new StudentList();
        // Öğrencileri ekleyelim
        studentList.addStudent(new Student(101 , "Tony Soprano" , "Waste Management" , 4.00 , 45));
        studentList.addStudent(new Student(102 , "Efe Tercan" , "Computer Engineering" , 2.00 , 42));
        studentList.addStudent(new Student(103 , "Kübra Gökce" , "Nursing" , 2.70 , 43));
        studentList.addStudent(new Student(104 , "Ferzan Özkan" , "Computer Engineering" , 2.23 , 35));
        studentList.addStudent(new Student(105 , "Berat Gönülaçar" ,"Business" , 1.83 , 13));

        System.out.println("\n--- Initial Student List (5 Students) ---");
        studentList.printList();

        // findStudent
        System.out.println("\n--- Searching for Student ID 103 ---");
        Student found = studentList.findStudent(103);
        if (found != null) {
            System.out.println("Found: " + found);
        } else {
            System.out.println("Student not found.");
        }

        // removeStudent
        System.out.println("\n--- Removing Student ID 105 ---");
        boolean removed = studentList.removeStudent(105);
        System.out.println("Removal status: " + removed);

        // printList
        System.out.println("\n--- Updated Student List (After Removal) ---");
        studentList.printList();


        System.out.println("-/ Task 2: Registration Queue (FIFO) /-");
        RegistrationQueue queue = new RegistrationQueue();
        queue.enqueue(new Student(201 , "Christopher Moltisanti" , "Stockbroker" , 4.00 , 40));
        queue.enqueue(new Student(202 , "Sümeyya Çakırgöz" , "Nursing" , 2.93 , 53));
        queue.enqueue(new Student(203 , "Merve Tekin" , "International Logistics" , 2.47 , 22));
        queue.enqueue(new Student(204 , "Onur Kavlak" , "Public Finance" , 2.83 , 42));
        //Sırayı yazdırma
        System.out.println("\n---Initial Registration Queue (4 Students)---");
        queue.printQueue();
        // Sıranın en önüne bakma
        System.out.println("\n--- Next Student in Line (Peek) ---");
        System.out.println(queue.peek());

        // İlk iki öğrenciyi kuyruktan çıkarıyoruz
        System.out.println("\n---  Removing First Two Students from the Queue ---");
        System.out.println("Processed: " + queue.dequeue());
        System.out.println("Processed: " + queue.dequeue());

        // Öğrenciler çıktıktan sonraki kuyruk
        System.out.println("\n--- Remaining Queue ---");
        queue.printQueue();
    }
}
