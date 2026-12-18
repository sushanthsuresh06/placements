// Question 3: Overriding, static method hiding, final methods, and overload selection
class Examination {
    public double calculateResult() {
        return 0.0;
    }

    public static void examType() {
        System.out.println("General examination (static method)");
    }

    public void printMark(String label) {
        System.out.println(label + ": selected String overload");
    }

    public void printMark(int mark) {
        System.out.println("Selected int overload: " + mark);
    }

    // Uncommenting a same-signature override in a child would cause a compile-time error:
    // public final void examPolicy() {}
    public final void examPolicy() {
        System.out.println("The examination policy is final and cannot be overridden.");
    }
}

class TheoryExamination extends Examination {
    private double written;
    private double internal;

    TheoryExamination(double written, double internal) {
        this.written = written;
        this.internal = internal;
    }

    @Override
    public double calculateResult() {
        return written * 0.80 + internal * 0.20;
    }

    public static void examType() {
        System.out.println("Theory examination (static method hiding)");
    }
}

class PracticalExamination extends Examination {
    private double practical;
    private double viva;

    PracticalExamination(double practical, double viva) {
        this.practical = practical;
        this.viva = viva;
    }

    @Override
    public double calculateResult() {
        return practical * 0.60 + viva * 0.40;
    }
}

class ProjectExamination extends Examination {
    private double project;
    private double presentation;

    ProjectExamination(double project, double presentation) {
        this.project = project;
        this.presentation = presentation;
    }

    @Override
    public double calculateResult() {
        return project * 0.70 + presentation * 0.30;
    }
}

public class Question3_ExaminationPolymorphism {
    public static void main(String[] args) {
        Examination[] exams = {
            new TheoryExamination(85, 90),
            new PracticalExamination(80, 95),
            new ProjectExamination(92, 88)
        };

        for (Examination exam : exams) {
            System.out.printf("%s result: %.2f%n",
                    exam.getClass().getSimpleName(), exam.calculateResult());
            exam.examPolicy();
        }

        Examination e = new TheoryExamination(85, 90);
        System.out.printf("e.calculateResult() = %.2f%n", e.calculateResult());

        // Static methods are hidden, not dynamically overridden.
        Examination.examType();
        TheoryExamination.examType();

        // Overload selection is based on compile-time argument type.
        e.printMark("Final");
        e.printMark(100);
    }
}

/*
Answers:
- For Examination e = new TheoryExamination(), TheoryExamination.calculateResult() runs:
  overridden instance methods are dispatched using the actual object's class at runtime.
- If the base method is static, a same-signature static method in the child hides it;
  the selected method depends on the class/reference used, not runtime dispatch.
- A final instance method cannot be overridden.
- Constructors cannot be overridden because constructors are not inherited; they can be overloaded.
- For overriding, actual object type decides implementation. For overload selection, compile-time
  types of the reference and arguments decide which signature is selected.
*/
