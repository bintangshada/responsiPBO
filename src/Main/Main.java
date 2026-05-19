package Main;
//import View.Karyawan.ViewData;

import View.Karyawan.MainView;
import controller.Controller;

public class Main {
    public static void main(String[] args) {
//        ViewData view = new ViewData();
        MainView view = new MainView();
        Controller controller = new Controller(view);
        view.setVisible(true);
    }
}