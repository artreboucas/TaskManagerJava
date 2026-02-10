package app;

import service.TaskService;
import util.Menu;

public class Main {
    public static void main(String[] args) {
        TaskService service = new TaskService();
        Menu menu = new Menu(service);
        menu.start();
    }
}