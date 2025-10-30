package visual;

import java.awt.EventQueue;
import javax.swing.JFrame;
import java.awt.Font;
import java.awt.Image;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JTextArea;
import javax.swing.JLabel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;
import java.awt.Color;
import java.util.ArrayList;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;
import javax.swing.border.LineBorder;
import modelo.Tradutor;

public class TelaTradutor {

	private JFrame frame;
	private JComboBox<String> comboBox;
	private JTextField textField;
	private JButton btnTraduzir;
	private JButton btnLimpar;
	private JButton btnListarPT;
	private JButton btnListarEN;
	private JLabel lblBandeiraBrasil;
	private JLabel lblBandeiraUSA;
	private JLabel lblSeta;
	private JTextArea textArea;
	private JScrollPane scrollPane;
	private JLabel lblTitulo;
	
	private ImageIcon iconBrasil;
	private ImageIcon iconUSA;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TelaTradutor window = new TelaTradutor();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public TelaTradutor() {
		initialize();
	}

	private void initialize() {
		final Tradutor tradutor = new Tradutor();
		
		// JANELA PRINCIPAL
		frame = new JFrame();
		frame.getContentPane().setBackground(Color.WHITE);
		frame.setTitle("Tradutor");
		frame.setBounds(100, 100, 650, 550);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		// ========== TÍTULO ==========
		
		lblTitulo = new JLabel("TRADUTOR DE PALAVRAS");
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
		lblTitulo.setForeground(new Color(50, 50, 50));
		lblTitulo.setBounds(200, 20, 300, 30);
		frame.getContentPane().add(lblTitulo);
		
		// ========== LINHA ==========
		
		JLabel lblLinha = new JLabel("");
		lblLinha.setOpaque(true);
		lblLinha.setBackground(new Color(200, 200, 200));
		lblLinha.setBounds(50, 60, 540, 1);
		frame.getContentPane().add(lblLinha);
		
		// ========== CARREGAR BANDEIRAS ==========
		
		try {
			ImageIcon iconBrasilOriginal = new ImageIcon(getClass().getResource("/imagem/br.jpg"));
			Image imgBR = iconBrasilOriginal.getImage().getScaledInstance(80, 60, Image.SCALE_SMOOTH);
			iconBrasil = new ImageIcon(imgBR);
		} catch (Exception e) {
			System.out.println("Erro ao carregar br.jpg");
			iconBrasil = null;
		}
		
		try {
			ImageIcon iconUSAOriginal = new ImageIcon(getClass().getResource("/imagem/us.jpg"));
			Image imgUS = iconUSAOriginal.getImage().getScaledInstance(80, 60, Image.SCALE_SMOOTH);
			iconUSA = new ImageIcon(imgUS);
		} catch (Exception e) {
			System.out.println("Erro ao carregar us.jpg");
			iconUSA = null;
		}
		
		// ========== BANDEIRAS COM SETA ==========
		
		// Bandeira origem (esquerda)
		lblBandeiraUSA = new JLabel("");
		lblBandeiraUSA.setBounds(200, 85, 80, 60);
		lblBandeiraUSA.setIcon(iconUSA);
		lblBandeiraUSA.setHorizontalAlignment(JLabel.CENTER);
		lblBandeiraUSA.setBorder(new LineBorder(new Color(220, 220, 220), 1));
		frame.getContentPane().add(lblBandeiraUSA);
		
		// Seta no meio
		lblSeta = new JLabel("→");
		lblSeta.setFont(new Font("Arial", Font.PLAIN, 36));
		lblSeta.setForeground(new Color(100, 100, 100));
		lblSeta.setBounds(300, 85, 50, 60);
		lblSeta.setHorizontalAlignment(JLabel.CENTER);
		frame.getContentPane().add(lblSeta);
		
		// Bandeira destino (direita)
		lblBandeiraBrasil = new JLabel("");
		lblBandeiraBrasil.setBounds(360, 85, 80, 60);
		lblBandeiraBrasil.setIcon(iconBrasil);
		lblBandeiraBrasil.setHorizontalAlignment(JLabel.CENTER);
		lblBandeiraBrasil.setBorder(new LineBorder(new Color(220, 220, 220), 1));
		frame.getContentPane().add(lblBandeiraBrasil);
		
		// ========== COMBOBOX ==========
		
		comboBox = new JComboBox<>();
		comboBox.setModel(new DefaultComboBoxModel<>(new String[] {
			"Inglês → Português", 
			"Português → Inglês"
		}));
		comboBox.setFont(new Font("Arial", Font.PLAIN, 13));
		comboBox.setBounds(220, 165, 200, 28);
		comboBox.setBackground(Color.WHITE);
		comboBox.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String selecionado = (String) comboBox.getSelectedItem();
				
				if (selecionado != null && selecionado.equals("Inglês → Português")) {
					// Inglês → Português
					lblBandeiraUSA.setIcon(iconUSA);
					lblBandeiraBrasil.setIcon(iconBrasil);
				} else {
					// Português → Inglês
					lblBandeiraUSA.setIcon(iconBrasil);
					lblBandeiraBrasil.setIcon(iconUSA);
				}
			}
		});
		frame.getContentPane().add(comboBox);
		
		// ========== CAMPO DE TEXTO ==========
		
		JLabel lblDigite = new JLabel("Digite a palavra ou frase:");
		lblDigite.setFont(new Font("Arial", Font.PLAIN, 12));
		lblDigite.setForeground(new Color(80, 80, 80));
		lblDigite.setBounds(50, 215, 180, 20);
		frame.getContentPane().add(lblDigite);
		
		textField = new JTextField();
		textField.setFont(new Font("Arial", Font.PLAIN, 13));
		textField.setBounds(50, 240, 540, 32);
		textField.setBorder(new LineBorder(new Color(200, 200, 200), 1));
		frame.getContentPane().add(textField);
		
		// ========== BOTÕES ==========
		
		btnTraduzir = new JButton("Traduzir");
		btnTraduzir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String texto = textField.getText().trim();
				String selecionado = (String) comboBox.getSelectedItem();
				
				textArea.setText("");
				
				if (texto.isEmpty()) {
					textArea.setText("Digite algo para traduzir!");
					return;
				}
				
				ArrayList<String> traducoes;
				
				if (selecionado != null && selecionado.equals("Inglês → Português")) {
					traducoes = tradutor.toPortugues(texto);
				} else {
					traducoes = tradutor.toIngles(texto);
				}
				
				if (traducoes.size() > 0) {
					for (String t : traducoes) {
						textArea.append(t + "\n");
					}
					textArea.append("\nTotal: " + traducoes.size() + " resultado(s)");
				} else {
					textArea.setText("Nenhuma tradução encontrada!");
				}
			}
		});
		btnTraduzir.setFont(new Font("Arial", Font.PLAIN, 12));
		btnTraduzir.setBackground(new Color(240, 240, 240));
		btnTraduzir.setFocusPainted(false);
		btnTraduzir.setBounds(50, 285, 130, 32);
		frame.getContentPane().add(btnTraduzir);
		
		btnLimpar = new JButton("Limpar");
		btnLimpar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				textArea.setText("");
				textField.setText("");
			}
		});
		btnLimpar.setFont(new Font("Arial", Font.PLAIN, 12));
		btnLimpar.setBackground(new Color(240, 240, 240));
		btnLimpar.setFocusPainted(false);
		btnLimpar.setBounds(190, 285, 130, 32);
		frame.getContentPane().add(btnLimpar);
		
		btnListarPT = new JButton("Listar PT → EN");
		btnListarPT.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				textArea.setText("");
				ArrayList<String> lista = tradutor.getPortugues();
				for (String item : lista) {
					textArea.append(item + "\n");
				}
				textArea.append("\nTotal: " + lista.size() + " palavra(s)");
			}
		});
		btnListarPT.setFont(new Font("Arial", Font.PLAIN, 12));
		btnListarPT.setBackground(new Color(240, 240, 240));
		btnListarPT.setFocusPainted(false);
		btnListarPT.setBounds(330, 285, 130, 32);
		frame.getContentPane().add(btnListarPT);
		
		btnListarEN = new JButton("Listar EN → PT");
		btnListarEN.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				textArea.setText("");
				ArrayList<String> lista = tradutor.getIngles();
				for (String item : lista) {
					textArea.append(item + "\n");
				}
				textArea.append("\nTotal: " + lista.size() + " palavra(s)");
			}
		});
		btnListarEN.setFont(new Font("Arial", Font.PLAIN, 12));
		btnListarEN.setBackground(new Color(240, 240, 240));
		btnListarEN.setFocusPainted(false);
		btnListarEN.setBounds(470, 285, 130, 32);
		frame.getContentPane().add(btnListarEN);
		
		// ========== ÁREA DE RESULTADO ==========
		
		JLabel lblResultado = new JLabel("Resultados:");
		lblResultado.setFont(new Font("Arial", Font.PLAIN, 12));
		lblResultado.setForeground(new Color(80, 80, 80));
		lblResultado.setBounds(50, 335, 100, 20);
		frame.getContentPane().add(lblResultado);
		
		scrollPane = new JScrollPane();
		scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		scrollPane.setBounds(50, 360, 540, 130);
		scrollPane.setBorder(new LineBorder(new Color(200, 200, 200), 1));
		frame.getContentPane().add(scrollPane);
		
		textArea = new JTextArea();
		textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
		textArea.setBackground(Color.WHITE);
		textArea.setEditable(false);
		textArea.setMargin(new java.awt.Insets(8, 8, 8, 8));
		scrollPane.setViewportView(textArea);
	}
}