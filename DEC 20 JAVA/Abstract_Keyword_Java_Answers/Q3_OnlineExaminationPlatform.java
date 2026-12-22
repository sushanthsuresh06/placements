abstract class Question {
    private final String questionText;
    private final int maximumMarks;
    Question(String questionText, int maximumMarks) {
        this.questionText = questionText; this.maximumMarks = maximumMarks;
    }
    final int getMaximumMarks() { return maximumMarks; }
    abstract int evaluate(String answer);
    final void display() {
        System.out.println("Question: " + questionText + " | Maximum marks: " + maximumMarks);
    }
}
class MCQQuestion extends Question {
    private final String correctOption;
    MCQQuestion(String text, int marks, String correctOption) {
        super(text, marks); this.correctOption = correctOption;
    }
    @Override int evaluate(String answer) {
        return correctOption.equalsIgnoreCase(answer.trim()) ? getMaximumMarks() : 0;
    }
}
class DescriptiveQuestion extends Question {
    private final String expectedKeyword;
    DescriptiveQuestion(String text, int marks, String expectedKeyword) {
        super(text, marks); this.expectedKeyword = expectedKeyword;
    }
    @Override int evaluate(String answer) {
        return answer.toLowerCase().contains(expectedKeyword.toLowerCase()) ?
               getMaximumMarks() : 0; // Simple illustrative evaluation.
    }
}
public class Q3_OnlineExaminationPlatform {
    public static void main(String[] args) {
        Question q1 = new MCQQuestion("Which keyword creates inheritance in Java?", 2, "extends");
        Question q2 = new DescriptiveQuestion("Explain encapsulation.", 5, "data");
        q1.display(); System.out.println("Awarded marks: " + q1.evaluate("extends"));
        q2.display(); System.out.println("Awarded marks: " + q2.evaluate("Encapsulation protects data."));
    }
}