import Controller.Controller;
import View.StudentView;
public class main {
    public static void main(String[] args) {
        Controller c = new Controller();
        new StudentView(c).setVisible(true);
    }
}
