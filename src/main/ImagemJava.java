package main;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class ImagemJava extends JFrame {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPane;
	private final JLabel JLImagem = new JLabel("New label");

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
                        @Override
			public void run() {
				try {
					ImagemJava frame = new ImagemJava();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public ImagemJava() {
		setResizable(false);
		setTitle("Imagem Java");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 569, 546);
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		ImageIcon icone = new ImageIcon(getClass().getResource("/resources/java.png"));
		Image img = icone.getImage().getScaledInstance(518,518,Image.SCALE_SMOOTH);
		
		JLImagem.setBounds(12, 0, 518, 518);
		JLImagem.setIcon(icone);
		contentPane.add(JLImagem);
	}
}