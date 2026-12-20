import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

class EncoderDecoder{
	public static void main(String[] args){
		Functions func = new Functions("Text Encoder and Decoder");
	}
}


class Functions extends JFrame implements ActionListener {
	String[] symbArr = {"=","•","-","_","/","|","\\"};
	String[] vowels = {"","a","e","i","o","u","y"};
	String[] cons = {"","b","c","d","f","g","h","j","k","l","m","n","p","q","r","s","t","v","w","x","z","0","1","2","3","4","5","6","7","8","9"};
	
	private JScrollPane inputPane;
	private JScrollPane outputPane;
	private JTextArea inputArea;
	private JTextArea outputArea;
	private JButton encodeBtn;
	private JButton decodeBtn;


	Functions(String title){
		super(title);
		setBounds(30,30,680,680);
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(null);
		getContentPane().setBackground(new Color(114,181,253));

		inputArea = new JTextArea();
		inputArea.setFont(new Font("Arial",Font.PLAIN,30));
		inputArea.setBackground(new Color(255,248,199));

		inputPane = new JScrollPane(inputArea);
		inputPane.setBounds(50,30,720,300);
		add(inputPane);

		outputArea = new JTextArea();
		outputArea.setFont(new Font("Arial",Font.PLAIN,30));
		outputArea.setBackground(new Color(255,248,199));

		outputPane = new JScrollPane(outputArea);
		outputPane.setBounds(50,370,720,300);
		add(outputPane);

		encodeBtn = new JButton("Encode");
		encodeBtn.setBackground(new Color(97,234,113));
		encodeBtn.setFont(new Font("Magneto",Font.PLAIN,35));
		encodeBtn.setBounds(815,150,170,80);
		encodeBtn.setFocusable(false);
		encodeBtn.addActionListener(this);
		add(encodeBtn);

		decodeBtn = new JButton("Decode");
		decodeBtn.setBackground(new Color(255,92,92));
		decodeBtn.setFont(new Font("Magneto",Font.PLAIN,35));
		decodeBtn.setBounds(815,485,170,80);
		decodeBtn.setFocusable(false);
		decodeBtn.addActionListener(this);
		add(decodeBtn);

		setVisible(true);
	}




	public String encodeCons(int c){
		int q = (int) (c/6);
		int r = c % 6;
		String str = "";
		str += (symbArr[q] + symbArr[r] + symbArr[r+1]);
		return str;
	}

	public void encode(){   
		String text = inputArea.getText().toLowerCase();
		String output = "";

		for (int i=0; i<=text.toCharArray().length-1; i++) {
			for (int sp=0; sp<=symbArr.length-1; sp++){
				if (text.charAt(i) == symbArr[sp].charAt(0)) {
					text = text.replaceAll(symbArr[sp]," ");
				}
			}
		}

		for (int i=0; i<=text.toCharArray().length-1; i++){
			boolean arrayLetter = false;
			if (text.charAt(i) == ' ') {
				output += "! ";
				arrayLetter = true;
			}

			for (int v=0; v<=vowels.length-1; v++){
				try {
					if (text.charAt(i) == vowels[v].charAt(0)) {
						output += symbArr[v]+" ";
						arrayLetter = true;
						break;
					}  
				}
				catch (Exception e) {}
			}

			for (int c=0; c<=cons.length-1; c++){
				try {
					if (text.charAt(i) == cons[c].charAt(0)) {
						output += encodeCons(c)+" ";
						arrayLetter = true;
						break;
					}
				}
				catch (Exception e) {}
			}

			if (!arrayLetter) {
				output += text.charAt(i)+" ";
			}
		}

		outputArea.setText(output);
	}






	public void decode(){
		String text = outputArea.getText();
		String output = "";
		text = " " + text;
		String[] letters = new String[999999];
		String letter = "";
		int letterNo = -1;
		int q = 0;


		for (int i=0; i<=text.toCharArray().length-1; i++){
			if (text.charAt(i) == ' ' && i != text.toCharArray().length-1) {
				for (int s=i+1; s<=text.toCharArray().length-1; s++){
					if (text.charAt(s) != ' ') {
						letter += text.charAt(s);
					}
					else {
						letterNo++;
						letters[letterNo] = letter;
						letter = "";
						break;
					}
				}
			}
		}

	
		// for each set of codes
		codeSet:
		for (int i=0; i<=letters.length-1; i++){
			boolean arrayLetter = false;
			
			try{
				if (letters[i] == null) {
					continue;
				}

				else if (letters[i].toCharArray().length == 1){
					for (int j=0; j<=symbArr.length-1; j++){
						if (letters[i].charAt(0) == symbArr[j].charAt(0)) {
							arrayLetter = true;
							break;
						}
					}

					if (arrayLetter) {
						for (int j=0; j<=symbArr.length-1; j++){
							if (letters[i].charAt(0) == symbArr[j].charAt(0)) {
								output += vowels[j];
							}
						}
					}
					else {
						output += letters[i];
					}
				}

				else {
					for (int j=0; j<=letters[i].length()-1; j++){

						for (int k=0; k<=symbArr.length-1; k++){
							if (letters[i].charAt(j) == symbArr[k].charAt(0)) {
								if (j == 0) {
									q = k;
								}
								if (j == 1) {
									output += cons[6*q+k];
									continue codeSet;
								}
							}
						}
					}
				}
			}
			
			catch(Exception e){}
		}

		output = output.replaceAll("!"," ");
		inputArea.setText(output);
	}




	public void actionPerformed(ActionEvent event){
		if (event.getSource() == encodeBtn) {
			encode();
		}
		if (event.getSource() == decodeBtn) {
			decode();
		}
	}
}