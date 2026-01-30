import java.awt.event.*;

public class Controller implements ActionListener {
    Model model;

    public Controller(Model model) { this.model = model; }

    @Override
    public void actionPerformed(ActionEvent e) {
        int guess_num;
        String guess = e.getActionCommand();
        guess_num = Integer.parseInt(guess);
        if (Model.MIN_GUESS <= guess_num && guess_num <= Model.MAX_GUESS) {
            model.play(guess_num);
        }
    }

}
