import javax.swing.*;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JButton;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class BtnYesNo extends JFrame {
	 final int FRAME_WIDTH = 300;
	    final int FRAME_HEIGHT = 100;
		JTextField txtDisplay ;
	    	JButton btnYes ;
		 	JButton btnNO  ;
			JButton btnReset  ;
			JButton btnExit ; 
			String helloWorld = "Hello World!!!" ;

	    public BtnYesNo () { // CTOR
			// xxx Create all the JComponets
	    	
	    	txtDisplay = new JTextField( helloWorld );
	    	btnYes = new JButton("Yes!");
			btnNO  = new JButton("NO!");
			btnReset  = new JButton("Reset");
			btnExit  = new JButton("Exit");
			
	    	JFrame frame = new JFrame();
	    	frame.setSize(FRAME_WIDTH, FRAME_HEIGHT);
	    	frame.setTitle("ID Number"); 
	    	
			// xxx add Listeners
			BtnListener  btnListener  = new BtnListener ();
		  	btnYes.addActionListener(btnListener);                                    
		  	btnNO .addActionListener(btnListener);                                    
		  	btnReset.addActionListener(btnListener);                                             
		  	btnExit.addActionListener(btnListener);                                             

			// Create a JPanel
	      	JPanel pnlMain = new JPanel();
	      	
			// xxx add all the JComponets to the panel
	      	pnlMain.add(btnYes);                                        
	      	pnlMain.add(btnNO);                                    
	      	pnlMain.add(btnReset);                                   
	      	pnlMain.add(btnExit);                                       
	      	pnlMain.add(txtDisplay);                                        

			// xxx add panel to the frame
	      	this.add(pnlMain);                                        

			// initialize the frame
	      	this.setSize(FRAME_WIDTH, FRAME_HEIGHT);
			
	      	// xxx fill in your full name and student id
	      	this.setSize(FRAME_WIDTH, FRAME_HEIGHT);
	      	this.setTitle("Jeffrey Castro (014384669)");
	      	this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

	      	this.setVisible(true);
		}
		 // inner class
	    class BtnListener implements ActionListener {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            if (e.getSource() == btnExit) {
	                // Exit the program
	                System.exit(0);
	            } else if (e.getSource() == btnReset) {
	                // Display the String helloWorld
	                txtDisplay.setText(helloWorld);
	            } else {
	                // Display the YES/NO message
	                String s = (e.getSource() == btnYes) ? "YES" : "NO";
	                txtDisplay.setText(s);
	            }
	        }
	    }

	   public static void main(String[] args)
	   {
	      JFrame frame = new BtnYesNo();
	   }
	}

