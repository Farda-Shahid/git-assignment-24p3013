public class Student {

    String name;
    String roll_number;
    int[] marks;

    public Student (String name, String roll_number, int[] marks) {
        
        this.name = name;
        this.roll_number = roll_number;
        this.marks = marks;
    }

    public double average () {
        
        int sum = 0;
        
        for (int i = 0; i < marks.length; i++) {
            
            sum += marks [i];
        }
        
        return (double) sum / marks.length;
    }
}
