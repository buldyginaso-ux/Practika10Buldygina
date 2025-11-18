import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CountrySelector extends JFrame {
    private JComboBox<String> countryComboBox;
    private JTextArea infoTextArea;

    public CountrySelector() {
        super("Выбор страны");
        setLayout(new BorderLayout(10, 10));

        // Создаем комбобокс со странами
        String[] countries = {"Выберите страну", "Россия", "США", "Германия", "Япония", "Бразилия"};
        countryComboBox = new JComboBox<>(countries);

        // Создаем текстовую область для информации
        infoTextArea = new JTextArea(10, 30);
        infoTextArea.setEditable(false);
        infoTextArea.setLineWrap(true);
        infoTextArea.setWrapStyleWord(true);

        // Добавляем прокрутку к текстовой области
        JScrollPane scrollPane = new JScrollPane(infoTextArea);

        // Добавляем слушатель к комбобоксу
        countryComboBox.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                showCountryInfo();
            }
        });

        // Добавляем компоненты на форму
        add(new JLabel("Выберите страну:"), BorderLayout.NORTH);
        add(countryComboBox, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.SOUTH);

        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void showCountryInfo() {
        String selectedCountry = (String) countryComboBox.getSelectedItem();
        String info = "";

        switch (selectedCountry) {
            case "Россия":
                info = "Россия - крупнейшее государство в мире.\nСтолица: Москва\nНаселение: ~146 млн человек\nЯзык: русский";
                break;
            case "США":
                info = "США - федеративная республика в Северной Америке.\nСтолица: Вашингтон\nНаселение: ~331 млн человек\nЯзык: английский";
                break;
            case "Германия":
                info = "Германия - государство в Центральной Европе.\nСтолица: Берлин\nНаселение: ~83 млн человек\nЯзык: немецкий";
                break;
            case "Япония":
                info = "Япония - островное государство в Восточной Азии.\nСтолица: Токио\nНаселение: ~126 млн человек\nЯзык: японский";
                break;
            case "Бразилия":
                info = "Бразилия - крупнейшее государство Южной Америки.\nСтолица: Бразилиа\nНаселение: ~213 млн человек\nЯзык: португальский";
                break;
            default:
                info = "Пожалуйста, выберите страну из списка";
        }

        infoTextArea.setText(info);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new CountrySelector().setVisible(true);
            }
        });
    }
}