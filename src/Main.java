import javax.swing.*;
import java.awt.*;

import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

void main() {
    JFrame window = new JFrame("MyForm"); // создание пустого окна с заголовком MyForm
    window.setSize(600, 600); // установка размера окна

    Canvas canvas = new Canvas();// создаём экземпляр холста
    window.add(canvas);

    window.setBackground(Color.WHITE); // установка заднего фона окна
    window.setResizable(false); //
    window.setDefaultCloseOperation(EXIT_ON_CLOSE); // завершение работы программы при нажатии на крестик
    window.setVisible(true); // установка видимости окна

    Picture picture = new Picture(canvas);
    picture.start();
}
