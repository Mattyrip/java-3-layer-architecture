// ComboBoxCellFactory.java
package Presentation.Utils;

import Domain.Models.LessonDomainModel;
import Domain.Models.StudentDomainModel;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.util.Callback;

public class ComboBoxCellFactory {


    public static Callback<ListView<LessonDomainModel>, ListCell<LessonDomainModel>> createLessonCellFactory() {

        return lv -> new ListCell<LessonDomainModel>() {
            @Override
            protected void updateItem(LessonDomainModel lesson, boolean empty) {
                super.updateItem(lesson, empty);
                if (empty || lesson == null) {
                    setText(null);
                } else {
                    // Assuming SubjectDomainModel has a getName() method.
                    String subjectName = lesson.getSubject() != null ? lesson.getSubject().getName() : "Unknown Subject";
                    setText(String.format("%s (%s @ %d)",
                            subjectName,
                            lesson.getDayOfWeek().toString(),
                            lesson.getTimeSlot()));
                }
            }
        };
    }


    public static Callback<ListView<StudentDomainModel>, ListCell<StudentDomainModel>> createStudentCellFactory() {

        return lv -> new ListCell<StudentDomainModel>() {
            @Override
            protected void updateItem(StudentDomainModel student, boolean empty) {
                super.updateItem(student, empty);
                if (empty || student == null) {
                    setText(null);
                } else {
                    setText(String.format("%s, %s (ID: %d)",
                            student.getLastName(),
                            student.getFirstName(),
                            student.getId()));
                }
            }
        };
    }
}