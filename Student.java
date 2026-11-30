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
    
    public String grade () {
    
        double avg = average ();
        
        if (avg >= 85) {        // Changed 80 -> 85 resolved conflict (main branch)
            return "A";
        }
        
        else if (avg >= 70) {
            return "B";
        }
        
        else if (avg >= 60) {
            return "C";
        } 
        
        else {
            return "F";
        }
    }
}
