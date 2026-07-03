import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class StudentGUI extends JFrame {

    JTextField idField, nameField, courseField, searchField;

    JButton addButton, updateButton, deleteButton, clearButton, searchButton;

    JTable table;
    DefaultTableModel model;

    ArrayList<Student> students = new ArrayList<>();

    int selectedRow = -1;

    public StudentGUI() {

        setTitle("Student Management System");
        setSize(850,600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10,10));

        JPanel inputPanel = new JPanel(new GridLayout(5,2,10,10));

        inputPanel.add(new JLabel("Student ID"));
        idField = new JTextField();
        inputPanel.add(idField);

        inputPanel.add(new JLabel("Student Name"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Course"));
        courseField = new JTextField();
        inputPanel.add(courseField);

        inputPanel.add(new JLabel("Search (ID)"));
        searchField = new JTextField();
        inputPanel.add(searchField);

        add(inputPanel, BorderLayout.NORTH);

        model = new DefaultTableModel(
                new String[]{"ID","Name","Course"},0);

        table = new JTable(model);

        add(new JScrollPane(table),BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();

        addButton = new JButton("Add");
        updateButton = new JButton("Update");
        deleteButton = new JButton("Delete");
        searchButton = new JButton("Search");
        clearButton = new JButton("Clear");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(clearButton);

        add(buttonPanel,BorderLayout.SOUTH);

        addButton.addActionListener(e->addStudent());

        updateButton.addActionListener(e->updateStudent());

        deleteButton.addActionListener(e->deleteStudent());

        searchButton.addActionListener(e->searchStudent());

        clearButton.addActionListener(e->clearFields());

        table.getSelectionModel().addListSelectionListener(e->{

            if(!e.getValueIsAdjusting()){

                selectedRow=table.getSelectedRow();

                if(selectedRow!=-1){

                    idField.setText(model.getValueAt(selectedRow,0).toString());

                    nameField.setText(model.getValueAt(selectedRow,1).toString());

                    courseField.setText(model.getValueAt(selectedRow,2).toString());

                }

            }

        });

        setVisible(true);
    }

    private void addStudent(){

        try{

            int id=Integer.parseInt(idField.getText());

            String name=nameField.getText();

            String course=courseField.getText();

            Student student=new Student(id,name,course);

            students.add(student);

            model.addRow(new Object[]{
                    student.getId(),
                    student.getName(),
                    student.getCourse()
            });

            clearFields();

        }

        catch(Exception e){

            JOptionPane.showMessageDialog(this,"Invalid Input");

        }

    }

    private void updateStudent(){

        if(selectedRow==-1){

            JOptionPane.showMessageDialog(this,"Select a student first");

            return;
        }

        int id=Integer.parseInt(idField.getText());

        String name=nameField.getText();

        String course=courseField.getText();

        students.set(selectedRow,new Student(id,name,course));

        model.setValueAt(id,selectedRow,0);
        model.setValueAt(name,selectedRow,1);
        model.setValueAt(course,selectedRow,2);

        clearFields();
    }

    private void deleteStudent(){

        if(selectedRow==-1){

            JOptionPane.showMessageDialog(this,"Select a student");

            return;
        }

        students.remove(selectedRow);

        model.removeRow(selectedRow);

        clearFields();

    }

    private void searchStudent(){

        String key=searchField.getText();

        for(int i=0;i<model.getRowCount();i++){

            if(model.getValueAt(i,0).toString().equals(key)){

                table.setRowSelectionInterval(i,i);

                return;

            }

        }

        JOptionPane.showMessageDialog(this,"Student Not Found");

    }

    private void clearFields(){

        idField.setText("");
        nameField.setText("");
        courseField.setText("");
        searchField.setText("");

        table.clearSelection();

        selectedRow=-1;

    }

}