public class grade{

    public String getGrade(int mark) {

        if(mark >= 90) {
            return "Grade A";
        }
        else if(mark >= 75) {
            return "Grade B";
        }
        else if(mark >= 50) {
            return "Grade C";
        }
        else {
            return "Fail";
        }
    }

    public static void main(String[] args) {

        grade g = new grade();

        System.out.println(g.getGrade(95));
        System.out.println(g.getGrade(80));
        System.out.println(g.getGrade(60));
        System.out.println(g.getGrade(30));
    }
}