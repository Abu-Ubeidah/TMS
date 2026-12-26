package Lesson_eight;

public class Main {
    public static void main(String[] args) {
        Patient patient1 = new Patient();
        patient1.setTreatmentPlan(1);

        Patient patient2 = new Patient();
        patient2.setTreatmentPlan(2);

        Patient patient3 = new Patient();
        patient3.setTreatmentPlan(3);

        Therapist therapist = new Therapist();

        therapist.assignDoctor(patient1);
        therapist.assignDoctor(patient2);
        therapist.assignDoctor(patient3);
    }
}
