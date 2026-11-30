public class GradeTracker {

    public static void main (String[] args) {
    
        Student s1 = new Student ("Harry", "1015", new int[] {70, 90, 80});
        Student s2 = new Student ("Ronald", "1017", new int[] {88, 95, 92});
        Student s3 = new Student ("Hermoine", "1019", new int[] {85, 90, 78});

        System.out.println (s1.name + " average: " + s1.average ());
        System.out.println (s2.name + " average: " + s2.average ());
        System.out.println (s3.name + " average: " + s3.average ());
    }
}
