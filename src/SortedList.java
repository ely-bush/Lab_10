import java.util.ArrayList;
import java.awt.*;
import javax.swing.*;
public class SortedList extends JFrame{
    ArrayList<String> sortedList = new ArrayList<>();
    JTextField listTextField = new JTextField();
    JTextField searchTextField = new JTextField();
    JTextArea listTextArea = new JTextArea();
    JTextArea searchedTextArea = new JTextArea();
    JButton addButton = new JButton("Add");
    JButton searchButton = new JButton("Search");
    public SortedList(){
        super("SortedList");
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.X_AXIS));
        topPanel.add(new JLabel("Enter an item to add to the list:"));
        topPanel.add(listTextField);
        topPanel.add(addButton);
        topPanel.add(new JLabel("Search:"));
        topPanel.add(searchTextField);
        topPanel.add(searchButton);
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.X_AXIS));
        bottomPanel.add(listTextArea);
        bottomPanel.add(searchedTextArea);
        add(topPanel, BorderLayout.NORTH);
        add(bottomPanel, BorderLayout.CENTER);

        addButton.addActionListener(e -> add());
        searchButton.addActionListener(e -> search());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 700);
        setVisible(true);
    }
    public int binarySearch(String item){
        int low = 0;
        int high = sortedList.size() - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            int compareTo = sortedList.get(mid).compareTo(item);
            if (compareTo > 0) high = mid - 1;
            else if (compareTo < 0) low = mid + 1;
            else return mid;
        }
        return low;
    }
    public void add(){
        String listItem = listTextField.getText().toLowerCase();
        if(listItem.equals("")){
            JOptionPane.showMessageDialog(this, "Enter an item to add to the list");
            return;
        }
        int index = binarySearch(listItem);
        sortedList.add(index, listItem);
        listTextArea.append(listItem + " added at index: " + index + "\n" + sortedList + "\n");
        listTextField.setText("");
    }
    public void search(){
        String search = searchTextField.getText().toLowerCase();
        if(search.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a value to search");
            return;
        }
        int index= binarySearch(search);
        if(index < sortedList.size() && sortedList.get(index).equals(search)) searchedTextArea.setText(search + " found at index: " + index + "\n");
        else searchedTextArea.setText(search + " not found at index: " + index + "\n");
        searchTextField.setText("");
    }
    public static void main(String[] args) {
        new SortedList();
    }
}