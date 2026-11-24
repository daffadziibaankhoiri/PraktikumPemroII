package com.example.module06;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class StudentController {

    @FXML
    private TableView<Student> studentTable;
    @FXML
    private TableColumn<Student, String> studentIdCol;

    @FXML
    private TableColumn<Student, String> nameCol;

    @FXML
    public void initialize() {
        studentIdCol.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        ObservableList<Student> studentList = FXCollections.observableArrayList(
                new Student(1,"AAAA","2501"),
                new Student(2,"BBBB","2502"),
                new Student(3,"CCCC","2503"),
                new Student(4,"DDDD","2504"),
                new Student(5,"EEEE","2505"),
                new Student(5,"FFFF","2506"),
                new Student(5,"GGGG","2507"),
                new Student(5,"HHHH","2508"),
                new Student(5,"IIII","2509"),
                new Student(5,"JJJJ","2510")
        );

        studentTable.setItems(studentList);
    }
}
