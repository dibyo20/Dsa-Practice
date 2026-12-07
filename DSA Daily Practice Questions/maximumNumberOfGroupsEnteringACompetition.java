public class maximumNumberOfGroupsEnteringACompetition {
    public static int maximumGroups(int[] grades) {
        int groups = 0;
        int studentsUsed = 0;

        while (studentsUsed + groups + 1 <= grades.length) {
            groups++;
            studentsUsed += groups;
        }
        return groups;
    }

    public static void main(String[] args) {
        int[] grades = { 10, 6, 12, 7, 3, 5 };
        System.out.println(maximumGroups(grades));
    }
}
