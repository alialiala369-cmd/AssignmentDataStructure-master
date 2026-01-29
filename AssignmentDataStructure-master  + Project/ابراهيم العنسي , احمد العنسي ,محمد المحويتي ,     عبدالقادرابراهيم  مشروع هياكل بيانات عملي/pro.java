// ------------------------------------------
//    مشروع: إدارة الطلاب
//    باستخدام Linked List في Java
// ------------------------------------------

class StudentNode {
    int studentId;
    String name;
    int age;
    StudentNode next;

    public StudentNode(int studentId, String name, int age) {
        this.studentId = studentId;
        this.name = name;
        this.age = age;
        this.next = null;
    }
}

class StudentList {
    private StudentNode head;

    public StudentList() {
        head = null;
    }

    // ------------------------------------------
    // 1. دالة الإضافة (Insert)
    // ------------------------------------------
    public void addStudent(int studentId, String name, int age) {
        StudentNode newNode = new StudentNode(studentId, name, age);

        if (head == null) {
            head = newNode;
        } else {
            StudentNode current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }

        System.out.println("✔ تمت إضافة الطالب: " + name);
    }

    // ------------------------------------------
    // 2. دالة العرض (Display)
    // ------------------------------------------
    public void displayStudents() {
        if (head == null) {
            System.out.println("⚠ لا يوجد طلاب لعرضهم.");
            return;
        }

        System.out.println("\n--- قائمة الطلاب ---");
        StudentNode current = head;

        while (current != null) {
            System.out.println("ID: " + current.studentId 
                + ", الاسم: " + current.name 
                + ", العمر: " + current.age);
            current = current.next;
        }
    }

    // ------------------------------------------
    // 3. دالة البحث (Search)
    // ------------------------------------------
    public StudentNode searchStudent(int studentId) {
        StudentNode current = head;

        while (current != null) {
            if (current.studentId == studentId) {
                System.out.println("✔ تم العثور على الطالب: " + current.name);
                return current;
            }
            current = current.next;
        }

        System.out.println("✘ الطالب غير موجود.");
        return null;
    }

    // ------------------------------------------
    // 4. دالة التعديل (Update)
    // ------------------------------------------
    public void updateStudent(int studentId, String newName, Integer newAge) {
        StudentNode student = searchStudent(studentId);

        if (student != null) {
            if (newName != null) student.name = newName;
            if (newAge != null) student.age = newAge;

            System.out.println("✔ تم تعديل بيانات الطالب.");
        }
    }

    // ------------------------------------------
    // 5. دالة الحذف (Delete)
    // ------------------------------------------
    public void deleteStudent(int studentId) {
        if (head == null) {
            System.out.println("✘ القائمة فارغة.");
            return;
        }

        if (head.studentId == studentId) {
            head = head.next;
            System.out.println("✔ تم حذف الطالب.");
            return;
        }

        StudentNode current = head;
        while (current.next != null) {
            if (current.next.studentId == studentId) {
                current.next = current.next.next;
                System.out.println("✔ تم حذف الطالب.");
                return;
            }
            current = current.next;
        }

        System.out.println("✘ الطالب غير موجود.");
    }
}

// ------------------------------------------
//      دالة التشغيل الرئيسية (Main)
// ------------------------------------------

public class Main {
    public static void main(String[] args) {

        StudentList students = new StudentList();

        students.addStudent(1, "Ali", 20);
        students.addStudent(2, "Sara", 22);
        students.addStudent(3, "Hassan", 19);

        students.displayStudents();

        students.searchStudent(2);
        students.updateStudent(2, "Sara Ahmed", 23);

        students.deleteStudent(3);

        students.displayStudents();
    }
}
