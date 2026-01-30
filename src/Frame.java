import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class Frame extends JFrame implements View{
    JPanel panel;
    JTextArea guessHistroyArea;
    JTextArea guessTextArea;
    JTextField textField;
    JMenuBar menuBar;
    JLabel attemptsLabel;
    Model model;
    String guessHistory;

    public Frame() {
        super("Guess The Number");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(400, 300);
        this.setLayout(new FlowLayout());
        this.setResizable(false);
        guessHistory =  "Guess History:\n";

        model = new Model();
        model.addView(this);

        //Setting MenuBar
        menuBar = new JMenuBar();
        JMenu menu = new JMenu("Menu");
        JMenuItem menuItem = new JMenuItem("New Game");
        menu.add(menuItem);
        menuItem.addActionListener(e -> {
            this.setVisible(false);
            Frame f = new Frame();
        });
        menuBar.add(menu);
        this.setJMenuBar(menuBar);

        panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setSize(400, 300);

        //Setting attemps label
        attemptsLabel = new JLabel("Attempts: " + model.getAttempts());
        panel.add(attemptsLabel, BorderLayout.NORTH);

        //Setting Guess history
        guessHistroyArea = new JTextArea(guessHistory);
        guessHistroyArea.setRows(10);
        guessHistroyArea.setColumns(10);
        guessHistroyArea.setBorder(BorderFactory.createLineBorder(Color.black));
        guessHistroyArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(guessHistroyArea);
        scrollPane.setSize(100, 250);
        panel.add(scrollPane, BorderLayout.WEST);

        //Setting Guess display
        guessTextArea = new JTextArea("MAKE A GUESS");
        guessTextArea.setPreferredSize(new Dimension(250, 190));
        guessTextArea.setBorder(BorderFactory.createLineBorder(Color.black));
        guessTextArea.setEditable(false);
        guessTextArea.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(guessTextArea, BorderLayout.CENTER);

        //Setting text field
        Controller controller = new Controller(model);
        textField = new JTextField();
        textField.setSize(300, 100);
        textField.setEditable(true);
        textField.setBorder(BorderFactory.createLineBorder(Color.black));
        textField.addActionListener(controller);
        panel.add(textField, BorderLayout.SOUTH);

        this.add(panel);
        this.setVisible(true);
    }

    @Override
    public void handleStatusUpdate(Model.GuessStatus guessStatus, Model.GameStatus gameStatus, int guess) {
        if (gameStatus == Model.GameStatus.FINISHED) {
            guessTextArea.setText("The answer is " + guess + "\nYou Won in " + Model.getAttempts() + " Attempts!");
            textField.setEditable(false);
        }
        if (guessStatus == Model.GuessStatus.HIGHER) {
            attemptsLabel.setText("Attempts: " + model.getAttempts());
            guessTextArea.setText("Higher than: " + guess);
            guessHistory += "Higher than: " + guess + "\n";
            guessHistroyArea.setText(guessHistory);
        }
        else if (guessStatus == Model.GuessStatus.LOWER) {
            attemptsLabel.setText("Attempts: " + model.getAttempts());
            guessTextArea.setText("Lower than: " + guess);
            guessHistory += "Lower than: " + guess + "\n";
            guessHistroyArea.setText(guessHistory);
        }

        textField.setText("");
    }

    public static void main(String[] args) { Frame f = new Frame();}
}
