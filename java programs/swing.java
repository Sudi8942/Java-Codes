    import javax.swing.*;
    import java.awt.*;
    
    public class swing extends JFrame {
        
        private JLabel nameLabel, addressLabel;
        private JTextField nameTextField;
        private JTextArea addressTextArea;
        private JCheckBox agreeCheckBox;
        private JRadioButton maleRadioButton, femaleRadioButton;
        private ButtonGroup genderButtonGroup;
        private JButton submitButton;
        private ImageIcon imageIcon;
        private JLabel imageLabel;
    
        public swing() {
            setTitle("Registration Form");
            setSize(400, 400);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLayout(new FlowLayout());

            nameLabel = new JLabel("Name:");
            nameTextField = new JTextField(20);
            addressLabel = new JLabel("Address:");
            addressTextArea = new JTextArea(5, 20);
            agreeCheckBox = new JCheckBox("I agree to the terms and conditions");
            maleRadioButton = new JRadioButton("Male");
            femaleRadioButton = new JRadioButton("Female");
            genderButtonGroup = new ButtonGroup();
            genderButtonGroup.add(maleRadioButton);
            genderButtonGroup.add(femaleRadioButton);
            submitButton = new JButton("Submit");
            imageIcon = new ImageIcon("image.jpg"); // Replace "image.jpg" with your image file path
            imageLabel = new JLabel(imageIcon);
    
            // Add
            add(nameLabel);
            add(nameTextField);
            add(addressLabel);
            add(new JScrollPane(addressTextArea)); 
            add(agreeCheckBox);
            add(maleRadioButton);
            add(femaleRadioButton);
            add(submitButton);
            add(imageLabel);
    
            setVisible(true);
        }
    
        public static void main(String[] args) {
            new swing();
        }
    }

    

