package com.to_do_app;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.ArrayList;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import com.to_do_app.taskDAO.TaskDAO;

public class ToDoFrame extends JFrame{
    /** Input */
    private JTextField taskInput;

    /** Chuyển màn hình */
    private final CardLayout cardLayout;
    private final JPanel mainPanel;

    /*Buttons welcome page*/
    private JButton addButton;
    private JButton listButton;
    private JButton checkCalendar;

    /* Buttons add todo  */
    private JButton save;
    private JButton backAddButton;

    /*Button list 
    Note: Trong list sẽ có xóa việc và tick xem đã hoàn thành hay chưa  */
    private DefaultListModel<ToDoItem> taskListModel;
    private JList<ToDoItem> taskJList;
    private JButton backListButton;
    private JButton deleteButton;
    private JButton completedButton;
    private JButton updatedButton;
    
    /* Label */
    private JLabel welcomeLabel; 
    private JLabel enter;
    private JLabel listworks;

    /*Database */
    private TaskDAO taskDAO = new TaskDAO();
    
    public ToDoFrame(){
        
        setTitle("To-Do App");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(createWelcomePanel(), "WELCOME");
        mainPanel.add(addTaskPanel(),"ADD_TASK");
        mainPanel.add(createListPanel(),"LIST");

        mainPanel.setBackground(new Color(245, 247, 250));

        getContentPane().add(mainPanel);

        setupAction();
    }

    /** Activity of Welcome page */
    private void addTaskFromInput(){
        String title = taskInput.getText().trim();
        System.out.println("DEBUG title = [" + title + "]");
        
        if(title.isEmpty()){
            JOptionPane.showMessageDialog(this, "Task cannot be empty");
            return;
        }
        
        ToDoItem newItem = new ToDoItem(title, false);

        
        taskDAO.addTask(newItem);


        System.out.println("Saved task: " + newItem.getTitle());

        JOptionPane.showMessageDialog(this, "Saved task: " + newItem.getTitle());

        taskInput.setText("");

        refreshTaskList();
    }

    private void refreshTaskList(){
        
        taskListModel.clear();
        ArrayList<ToDoItem> items = taskDAO.getAllTasks();
        
        for(int i = 0; i< items.size(); i++){

            taskListModel.addElement(items.get(i));
        }

    }

    private void deleteSelectedTask(){
        ToDoItem chosenItem = taskJList.getSelectedValue();
        if (chosenItem == null) {
            JOptionPane.showMessageDialog(this, "Please select a task to delete");
            return;
        }

        
        taskDAO.deleteTask(chosenItem.getid());

        refreshTaskList();

    }
    
    private void markSelectedTaskCompleted(){
        ToDoItem chosenItem = taskJList.getSelectedValue();
        if(chosenItem == null){
            JOptionPane.showMessageDialog(this, "Please select a task first");
            return;
        }
        taskDAO.markCompleted(chosenItem.getid());
        refreshTaskList();
    }
    
    private void updateSelectedTaskName(){
        ToDoItem chosenItem = taskJList.getSelectedValue();
        if (chosenItem == null) {
            JOptionPane.showMessageDialog(this, "Please select a task to update");
            return;
        }

        String newName = JOptionPane.showInputDialog(
            this,
            "Enter new task name:",
            chosenItem.getTitle()
        );

        if (newName == null) {
            return;
        }

        newName = newName.trim();

        if (newName.isEmpty()) {
            JOptionPane.showMessageDialog(this, "New task name cannot be empty");
            return;
        }

        taskDAO.updateTaskName(chosenItem.getid(), newName);

        taskInput.setText("");

        refreshTaskList();

    }
    private JPanel createListPanel(){
        JPanel listPanel = new JPanel();
        listworks = new JLabel("List of works");
        listworks.setFont(new Font("SansSerif", Font.BOLD, 26));
        listworks.setAlignmentX(Component.CENTER_ALIGNMENT);
        listPanel.add(Box.createVerticalStrut(30));
        listPanel.add(listworks);

        taskListModel = new DefaultListModel<>();
        taskJList = new JList<>(taskListModel);
        taskJList.setFont(new Font("SansSerif", Font.PLAIN, 16));
        taskJList.setFixedCellHeight(30);
        
        JScrollPane scrollPane = new JScrollPane(taskJList);
        scrollPane.setPreferredSize(new Dimension(300, 180));
        scrollPane.setMaximumSize(new Dimension(300, 180));
        listPanel.add(Box.createVerticalStrut(20));
        listPanel.add(scrollPane);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 4, 5, 0));
        deleteButton = new JButton("Delete");
        deleteButton.setPreferredSize(new Dimension(100, 35));

        backListButton = new JButton("Back");
        backListButton.setPreferredSize(new Dimension(100, 35));

        completedButton = new JButton("Mark Complete");
        completedButton.setPreferredSize(new Dimension(100, 35));

        updatedButton = new JButton("Update");
        updatedButton.setPreferredSize(new Dimension(100, 35));

        listPanel.add(Box.createVerticalStrut(20));
        buttonPanel.add(completedButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(updatedButton);
        buttonPanel.add(backListButton);
        listPanel.add(buttonPanel);
        
        return listPanel;

    } 

    

    private JPanel createWelcomePanel(){
        JPanel welcomePanel = new JPanel();
        welcomePanel.setBackground(new Color(245, 247, 250));

        welcomePanel.setLayout(new BoxLayout(welcomePanel, BoxLayout.Y_AXIS));

        welcomeLabel = new JLabel("Welcome to ToDo App");
        welcomeLabel.setFont(new Font("SansSerif", Font.BOLD, 30));
        
        addButton = new JButton();
        listButton = new JButton();
        
        
        addButton.setText("➕ Add tasks");
        listButton.setText("📋 List of works");
        

        /** Set all buttons line vertical correctly */
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        addButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        listButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        checkCalendar.setAlignmentX(Component.CENTER_ALIGNMENT);

        /** Set all button same sizes */
        Dimension buttonSize = new Dimension(250, 40);

        /** Set for each button */
        welcomePanel.add(Box.createVerticalStrut(40));
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 28));
        welcomeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        welcomeLabel.setVerticalAlignment(SwingConstants.CENTER);
        welcomePanel.add(welcomeLabel);

        welcomePanel.add(Box.createVerticalStrut(40));
        addButton.setPreferredSize(buttonSize);
        addButton.setMaximumSize(buttonSize);
        welcomePanel.add(addButton);

        welcomePanel.add(Box.createVerticalStrut(40));
        listButton.setPreferredSize(buttonSize);
        listButton.setMaximumSize(buttonSize);
        welcomePanel.add(listButton);

        welcomePanel.add(Box.createVerticalStrut(40));
        checkCalendar.setPreferredSize(buttonSize);
        checkCalendar.setMaximumSize(buttonSize);
        welcomePanel.add(checkCalendar);

        return welcomePanel;
    }  

    
    private void setupAction(){
        addButton.addActionListener(e -> {
            cardLayout.show(mainPanel, "ADD_TASK");
        });
        save.addActionListener(e-> addTaskFromInput());
        listButton.addActionListener(e-> 
            {   refreshTaskList();
                cardLayout.show(mainPanel, "LIST");
            });
        taskInput.addActionListener(e -> addTaskFromInput());
        backAddButton.addActionListener(e -> {
            cardLayout.show(mainPanel, "WELCOME");
        });
        backListButton.addActionListener(e -> {
            cardLayout.show(mainPanel, "WELCOME");
        });
        deleteButton.addActionListener(e -> deleteSelectedTask());
        completedButton.addActionListener(e -> { markSelectedTaskCompleted();});
        updatedButton.addActionListener(e -> updateSelectedTaskName());
    }

    /** Add task panel */
    private JPanel addTaskPanel(){
        JPanel addtaskPanel = new JPanel();
        addtaskPanel.setLayout(new BoxLayout(addtaskPanel, BoxLayout.Y_AXIS));
        enter = new JLabel("Enter your task: ");
        save = new JButton("Save");
        backAddButton = new JButton("Back");
        taskInput = new JTextField(50);
        
        addtaskPanel.add(enter);
        addtaskPanel.add(taskInput);

        addtaskPanel.add(Box.createVerticalStrut(20));
        addtaskPanel.add(save);
        
        addtaskPanel.add(Box.createVerticalStrut(20));
        addtaskPanel.add(backAddButton);
        
        return addtaskPanel;
    }


}
