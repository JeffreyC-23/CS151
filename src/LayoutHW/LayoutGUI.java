package LayoutHW;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class LayoutGUI {
	private static JButton button7 = new JButton("7");
	private static JButton button8 = new JButton("8");
	private static JButton button4 = new JButton("4");
	private static JButton button5 = new JButton("5");
	private static JButton button1 = new JButton("1");
	private static JButton button2 = new JButton("2");

	private static JButton button9 = new JButton("9");
	private static JButton button6 = new JButton("6");
	private static JButton button3 = new JButton("3");
	private static JButton buttonPeriod = new JButton(".");

	private static JButton button0 = new JButton("0");

	private static final int FRAME_WIDTH = 225;
	private static final int FRAME_HEIGHT = 150;

	public static void main(String[] args) {
		JFrame frame = new JFrame();
		frame.setSize(FRAME_WIDTH, FRAME_HEIGHT);
		frame.setTitle("Jeffrey Castro (014384669)");

		// Panel for WEST section
		JPanel westPanel = new JPanel();
		westPanel.setLayout(new BorderLayout());

		// Panel for 3x2
		JPanel gridPanel = new JPanel();
		gridPanel.setLayout(new GridLayout(3, 2));
		gridPanel.add(button7);
		gridPanel.add(button8);
		gridPanel.add(button4);
		gridPanel.add(button5);
		gridPanel.add(button1);
		gridPanel.add(button2);

		// Panel for double-wide 0 button
		JPanel southPanel = new JPanel();
		southPanel.setLayout(new GridLayout(1, 1));
		southPanel.add(button0);

		// Add gridPanel to the center of westPanel and southPanel to the south of
		// westPanel
		westPanel.add(gridPanel, BorderLayout.WEST);// changes
		westPanel.add(southPanel, BorderLayout.SOUTH);

		// Panel for EAST section
		JPanel eastPanel = new JPanel();
		eastPanel.setLayout(new GridLayout(4, 1));
		eastPanel.add(button9);
		eastPanel.add(button6);
		eastPanel.add(button3);
		eastPanel.add(buttonPeriod);

		JPanel mainPanel = new JPanel();
		mainPanel.setLayout(new BorderLayout());
		mainPanel.add(westPanel, BorderLayout.CENTER);// changes
		mainPanel.add(eastPanel, BorderLayout.EAST);

		// Add mainPanel to the frame
		frame.add(mainPanel);

		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
	}
}
