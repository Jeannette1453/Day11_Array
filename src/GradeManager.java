import java.util.Arrays;

public class GradeManager {
    private int[] grades;
    private int size;
    public GradeManager(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than 0!");
        }
        grades = new int[capacity];
        size = 0;
    }

    public void addGrade(int grade) throws InvalidGradeException {
        if (grade < 0 || grade > 100) {
            throw new InvalidGradeException("Grade must be between 0 and 100!");
        }
        if (size >= grades.length) {
            throw new IllegalArgumentException("Grade list is full! Cannot add more grades.");
        }
        grades[size] = grade;
        size++;
        System.out.println("Grade added: " + grade);
    }

    public int getGradeAt(int index) {
        return grades[index]; // may throw ArrayIndexOutOfBoundsException
    }

    public double calculateAverage() {
        if (size == 0) {
            throw new IllegalArgumentException("No grades available to calculate average.");
        }
        int sum = 0;
        for (int i = 0; i < size; i++) sum += grades[i];
        return (double) sum / size;
    }

    public int getHighestGrade() {
        if (size == 0) {
            throw new IllegalArgumentException("No grades available to find highest grade.");
        }
        int max = grades[0];
        for (int i = 1; i < size; i++) {
            if (grades[i] > max) max = grades[i];
        }
        return max;
    }

    public int getLowestGrade() {
        if (size == 0) {
            throw new IllegalArgumentException("No grades available to find lowest grade.");
        }
        int min = grades[0];
        for (int i = 1; i < size; i++) {
            if (grades[i] < min) min = grades[i];
        }
        return min;
    }

    public void sortGrades() {
        if (size == 0) {
            throw new IllegalArgumentException("No grades available to sort.");
        }
        int[] copy = getGrades();
        Arrays.sort(copy);
        for (int i = 0; i < size; i++) {
            grades[i] = copy[i];
        }
        System.out.println("Grades sorted.");
    }

    // Search grade (linear search)
    public int searchGrade(int grade) {
        if (size == 0) {
            throw new IllegalArgumentException("No grades available to search.");
        }
        for (int i = 0; i < size; i++) {
            if (grades[i] == grade) return i;
        }
        return -1;
    }


    public void displayGrades() {
        System.out.println("Grades: " + Arrays.toString(getGrades()));
    }

    public int[] getGrades() {
        return Arrays.copyOf(grades, size);
    }
}
