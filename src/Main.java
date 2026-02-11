public class Main {
    public static void main(String[] args) {

        GradeManager gm = new GradeManager(5);

        try {
            gm.addGrade(90);
            gm.addGrade(75);
            gm.addGrade(88);
            gm.addGrade(60);
            gm.addGrade(100);

            gm.addGrade(150);

        } catch (InvalidGradeException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Finished adding grades.\n");
        }

        gm.displayGrades();

        try {
            System.out.println("Average grade: " + gm.calculateAverage());
            System.out.println("Highest grade: " + gm.getHighestGrade());
            System.out.println("Lowest grade: " + gm.getLowestGrade());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            gm.sortGrades();
            gm.displayGrades();
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            int index = gm.searchGrade(88);
            if (index != -1) {
                System.out.println("Grade 88 found at index: " + index);
            } else {
                System.out.println("Grade 88 not found.");
            }

            int index2 = gm.searchGrade(40);
            System.out.println("Search 40 result index: " + index2);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            System.out.println("\nTrying to access invalid index 10...");
            int gradeAt = gm.getGradeAt(10);
            System.out.println("Grade at index 10: " + gradeAt);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Invalid index! " + e.getMessage());
        }
    }
}
