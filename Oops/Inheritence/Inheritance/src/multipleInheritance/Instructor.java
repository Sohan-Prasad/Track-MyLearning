package multipleInheritance;


class Instructor implements CourseManager,
        LiveClassManager,
        AssignmentEvaluator {

    public void uploadCourse() {
        System.out.println("Course uploaded");
    }

    public void conductLiveClass() {
        System.out.println("Live class started");
    }

    public void evaluateAssignment() {
        System.out.println("Assignment evaluated");
    }
}