import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

public class FortuneTellerFrame extends JFrame {

    private JPanel mainPanel, topPanel, middlePanel, bottomPanel;
    private JLabel titleLabel;
    private JTextArea fortuneArea;
    private JScrollPane scroller;
    private JButton readFortuneButton, quitButton;
    private ImageIcon icon;

    private ArrayList<String> fortunes;
    private Random rnd = new Random();
    private int lastFortuneIndex = -1;

    public FortuneTellerFrame() {
        setTitle("The Fortune Teller");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        createFortunes();

        mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());

        createTopPanel();
        createMiddlePanel();
        createBottomPanel();

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(middlePanel, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

    }


    private void createFortunes() {
        fortunes = new ArrayList<>();
        fortunes.add("You will spend the next week burping every 5 minutes.");
        fortunes.add("3 lady bugs will land on your hand and you will get $100.");
        fortunes.add("You will get two inches shorter everytime it rains.");
        fortunes.add("Tomorrow will be the day you meet a dinosaur!");
        fortunes.add("A person wearing a sombrero will step on your shoes.");
        fortunes.add("The next place you lay your head down will be your pillow.");
        fortunes.add("Someone will compliment you on your new hair style.");
        fortunes.add("Your lucky number is 3...plus 8...minus 1...plus 3...");
        fortunes.add("Your professor will give you all the exam answers.");
        fortunes.add("Wednesday is the day you become an ant owner!");
        fortunes.add("A friendly gesture will make you vomit.");
        fortunes.add("Everytime you sneeze your hair will grow 6 inches.");

    }

    private void createTopPanel() {
        topPanel = new JPanel();
        icon =  new ImageIcon("fortune_teller.png");
        titleLabel = new JLabel("Your Fortune Awaits...",  icon, JLabel.CENTER);

        //titleLabel = new JLabel("Your Fortune Awaits...", JLabel.CENTER);

        titleLabel.setVerticalTextPosition(JLabel.BOTTOM);
        titleLabel.setHorizontalTextPosition(JLabel.CENTER);

        titleLabel.setFont(new Font("Times New Roman", Font.BOLD, 36));
        topPanel.add(titleLabel);

    }

    private void createMiddlePanel() {
        middlePanel = new JPanel();
        fortuneArea = new JTextArea(10, 50);
        fortuneArea.setEditable(false);
        fortuneArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

        scroller = new JScrollPane(fortuneArea);
        middlePanel.add(scroller);
    }

    private void createBottomPanel() {
        bottomPanel = new JPanel();
        readFortuneButton = new JButton("Read My Fortune!");
        quitButton = new JButton("Quit");

        Font buttonFont = new Font("SansSerif", Font.PLAIN, 18);
        readFortuneButton.setFont(buttonFont);
        quitButton.setFont(buttonFont);

        readFortuneButton.addActionListener(e -> {
            int newIndex;
            do {
                newIndex = rnd.nextInt(fortunes.size());
            } while (newIndex == lastFortuneIndex);

            String fortune = fortunes.get(newIndex);
            fortuneArea.append(fortune + "\n\n");
            lastFortuneIndex = newIndex;
        });

        quitButton.addActionListener(e -> System.exit(0));
        bottomPanel.add(readFortuneButton);
        bottomPanel.add(quitButton);
    }

}
