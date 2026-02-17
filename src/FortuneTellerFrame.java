import javax.swing.*;
import javax.tools.Tool;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

public class FortuneTellerFrame extends JFrame {

    private JLabel title;
    private JTextArea fortuneText;
    private JScrollPane scrollPane;
    private JButton readFortune;
    private JButton quitButton;

    private ArrayList<String> fortunes;
    private int lastFortune = -1;
    private Random random;


    private Font titleFont;
    private Font buttonFont;
    private Font fortuneFont;


    public FortuneTellerFrame() {
        initializeFortunes();

        random = new Random();

        titleFont = new Font("Serif", Font.BOLD, 48);
        buttonFont = new Font("SansSerif", Font.PLAIN, 16);
        fortuneFont = new Font("Monospaced", Font.PLAIN, 14);

        setTitle("Fortune Teller");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Dimension screenSize = toolkit.getScreenSize();
        int width = (int) (screenSize.width * 0.75);
        int height = (int) (screenSize.height * 0.75);
        setSize(width, height);

        setLocationRelativeTo(null);

        createTopPanel();
        createMiddlePanel();
        createBottomPanel();

        setVisible(true);
    }

    private void initializeFortunes() {
        fortunes = new ArrayList<>();
        fortunes.add("You are not illiterate.");
        fortunes.add("Ignore the previous cookie.");
        fortunes.add("About time I got out of that cookie.");
        fortunes.add("Dogs have owners, cats have staff.");
        fortunes.add("He who throws dirt is losing ground.");
        fortunes.add("You will achieve greatness... right after one more episode on Netflix.");
        fortunes.add("Enjoy the meal? Buy one to-go, too.");
        fortunes.add("If you think nobody cares if you are alive, try missing a couple of car payments.");
        fortunes.add("Don’t worry about the world coming to an end. It’s already tomorrow in Australia.");
        fortunes.add("Your semicolon is in another castle.");
        fortunes.add("An error of great importance will occur at line 42. It always does.");
        fortunes.add("Error 404: fortune not found");
    }

    private void createTopPanel() {
        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(0, 0, 255));
        ImageIcon icon = new ImageIcon("src/crystalball.png");
        title = new JLabel("Fortune Teller", icon, JLabel.CENTER);
        title.setFont(titleFont);
        title.setForeground(Color.WHITE);
        title.setVerticalTextPosition(JLabel.BOTTOM);
        title.setHorizontalTextPosition(JLabel.CENTER);

        topPanel.add(title);
        add(topPanel, BorderLayout.NORTH);
    }

    private void createMiddlePanel() {
        JPanel middlePanel = new JPanel(new BorderLayout());
        middlePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        fortuneText = new JTextArea(10, 40);
        fortuneText.setFont(fortuneFont);
        fortuneText.setEditable(false);
        fortuneText.setLineWrap(true);
        fortuneText.setWrapStyleWord(true);
        fortuneText.setBackground(new Color(0, 0, 230));
        fortuneText.setForeground(Color.WHITE);

        scrollPane = new JScrollPane(fortuneText);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        middlePanel.add(scrollPane, BorderLayout.CENTER);
        add(middlePanel, BorderLayout.CENTER);

    }

    private void createBottomPanel() {
        JPanel bottomPanel = new JPanel();

        bottomPanel.setBackground(new Color(0, 0, 255));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        readFortune = new JButton("Read Fortune! ");
        readFortune.setFont(buttonFont);
        readFortune.setPreferredSize(new Dimension(180, 40));

        quitButton = new JButton("Quit");
        quitButton.setFont(buttonFont);
        quitButton.setPreferredSize(new Dimension(100, 40));

        readFortune.addActionListener(e -> readFortune());
        quitButton.addActionListener(e -> System.exit(0));

        bottomPanel.add(readFortune);
        bottomPanel.add(Box.createHorizontalStrut(20));
        bottomPanel.add(quitButton);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void readFortune() {
        int index;

        do {
            index = random.nextInt(fortunes.size());
        } while (index == lastFortune && fortunes.size() > 1);

        lastFortune = index;

        String fortune = fortunes.get(index);
        fortuneText.append(fortune + "\n\n");

        fortuneText.setCaretPosition(fortuneText.getDocument().getLength());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FortuneTellerFrame();
        });
    }

}
