import javax.swing.*;

public class second_java_file {
	public static void main(String[] args) {
		JFrame window = new JFrame("TempNotes");
		window.setSize(400, 300);
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		JTextArea notepad = new JTextArea();
		notepad.setLineWrap(true);
		notepad.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 32));
		window.add(notepad);
		window.setVisible(true);
	}
}