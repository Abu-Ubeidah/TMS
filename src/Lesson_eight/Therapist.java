package Lesson_eight;

public class Therapist extends Doctor {
    @Override
    public void treat() {
        System.out.println("Терапевт выписывает лекарства и проводит осмотр.");
    }

    public void assignDoctor(Patient patient) {
        int plan = patient.getTreatmentPlan();
        Doctor assignedDoctor;

        if (plan == 1) {
            assignedDoctor = new Surgeon();
        } else if (plan == 2) {
            assignedDoctor = new Dentist();
        } else {
            assignedDoctor = this;
        }

        patient.setDoctor(assignedDoctor);
        assignedDoctor.treat();
    }
}
