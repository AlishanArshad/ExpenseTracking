import java.awt.BorderLayout; // abstract window toolkit
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

class ExpenseTrackerArray {
    private ArrayList<String> purposes;
    private ArrayList<Double> prices;

    public ExpenseTrackerArray() {   // Constructor
        purposes = new ArrayList<>();
        prices = new ArrayList<>();
    }

    public void addExpense(String purpose, double price) {  // Method for Insertion
        purposes.add(purpose);
        prices.add(price);
    }

    public void deleteExpense(int index) {    // Method for Deletion
        if (index >= 0 && index < purposes.size()) {
            purposes.remove(index);
            prices.remove(index);
        }
    }

    public void updateExpense(int index, String newPurpose, Double newPrice) { // Method to Update
        if (index >= 0 && index < purposes.size()) {
            if (newPurpose != null) purposes.set(index, newPurpose);
            if (newPrice != null) prices.set(index, newPrice);
        }
    }

    public int searchExpense(String purpose, Double price) {
        for (int i = 0; i < purposes.size(); i++) {
            if ((purpose != null && purposes.get(i).equals(purpose)) || (price != null && prices.get(i).equals(price))) {
                return i;
            }
        }
        return -1;  // return -1 if not found
    }

    public void sortExpenses(String by) {
        ArrayList<Expense> expenses = new ArrayList<>();
        for (int i = 0; i < purposes.size(); i++) {
            expenses.add(new Expense(purposes.get(i), prices.get(i)));
        }

        if (by.equals("purpose")) {
            expenses.sort((o1, o2) -> o1.getPurpose().compareTo(o2.getPurpose())); // comparing
        } else if (by.equals("price")) {
            expenses.sort((o1, o2) -> o1.getPrice().compareTo(o2.getPrice()));
        }

        for (int i = 0; i < expenses.size(); i++) {
            purposes.set(i, expenses.get(i).getPurpose());
            prices.set(i, expenses.get(i).getPrice());
        }
    }

    public double getTotalExpenses() {
        double total = 0.0;
        for (double price : prices) {
            total += price;
        }
        return total;
    }

    public DefaultTableModel getTableModel() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Purpose");
        model.addColumn("Price");

        for (int i = 0; i < purposes.size(); i++) {
            model.addRow(new Object[]{purposes.get(i), prices.get(i)});
        }

        return model;
    }

    private static class Expense {
        private String purpose;
        private Double price;

        public Expense(String purpose, Double price) {
            this.purpose = purpose;
            this.price = price;
        }

        public String getPurpose() {
            return purpose;
        }

        public Double getPrice() {
            return price;
        }
    }
}

public class ExpenseTrackerGUI {
    private JFrame frame;
    private JTable table;
    private ExpenseTrackerArray expenseTracker;

    public ExpenseTrackerGUI() {
        expenseTracker = new ExpenseTrackerArray();
        createGUI();
    }

    private void createGUI() {
        frame = new JFrame("Expense Tracker");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        table = new JTable();
        table.setModel(expenseTracker.getTableModel());

        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());

        JButton addButton = new JButton("Add Expense");
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addExpense();
            }
        });

        JButton deleteButton = new JButton("Delete Expense");
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteExpense();
            }
        });

        JButton updateButton = new JButton("Update Expense");
        updateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateExpense();
            }
        });

        JButton searchButton = new JButton("Search Expense");
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchExpense();
            }
        });

        JButton sortButton = new JButton("Sort Expenses");
        sortButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sortExpenses();
            }
        });

        JButton totalButton = new JButton("Total Expenses");
        totalButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                totalExpenses();
            }
        });

        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(sortButton);
        buttonPanel.add(totalButton);

        panel.add(buttonPanel, BorderLayout.SOUTH);

        frame.add(panel);
        frame.setVisible(true);
    }

    private void addExpense() {
        String purpose = JOptionPane.showInputDialog("Enter the purpose of the expense:");
        double price = Double.parseDouble(JOptionPane.showInputDialog("Enter the price of the expense:"));

        expenseTracker.addExpense(purpose, price);
        table.setModel(expenseTracker.getTableModel());
    }

    private void deleteExpense() {
        int row = table.getSelectedRow();

        if (row != -1) {
            expenseTracker.deleteExpense(row);
            table.setModel(expenseTracker.getTableModel());
        } else {
            JOptionPane.showMessageDialog(frame, "No row selected.");
        }
    }

    private void updateExpense() {
        int row = table.getSelectedRow();

        if (row != -1) {
            String purpose = JOptionPane.showInputDialog("Enter the new purpose of the expense:");
            double price = Double.parseDouble(JOptionPane.showInputDialog("Enter the new price of the expense:"));

            expenseTracker.updateExpense(row, purpose, price);
            table.setModel(expenseTracker.getTableModel());
        } else {
            JOptionPane.showMessageDialog(frame, "No row selected.");
        }
    }

    private void searchExpense() {
        String purpose = JOptionPane.showInputDialog("Enter the purpose of the expense to search:");
        double price = Double.parseDouble(JOptionPane.showInputDialog("Enter the price of the expense to search:"));

        int row = expenseTracker.searchExpense(purpose, price);

        if (row != -1) {
            table.setRowSelectionInterval(row, row);
        } else {
            JOptionPane.showMessageDialog(frame, "Expense not found.");
        }
    }

    private void sortExpenses() {
        String sortBy = JOptionPane.showInputDialog("Sort by (purpose/price):");

        if (sortBy.equalsIgnoreCase("purpose") || sortBy.equalsIgnoreCase("price")) {
            expenseTracker.sortExpenses(sortBy);
            table.setModel(expenseTracker.getTableModel());
        } else {
            JOptionPane.showMessageDialog(frame, "Invalid sort option.");
        }
    }

    private void totalExpenses() {
        JOptionPane.showMessageDialog(frame, "Total Expenses: " + expenseTracker.getTotalExpenses());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ExpenseTrackerGUI::new);
    }
}