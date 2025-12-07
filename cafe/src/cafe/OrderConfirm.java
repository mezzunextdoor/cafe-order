package cafe;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JSeparator;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class OrderConfirm extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextArea taReceipt;
	private JLabel lbOrderNum;
	private static int orderNumber;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					OrderConfirm frame = new OrderConfirm(orderNumber);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public OrderConfirm(int orderNumber) {
		this.orderNumber = orderNumber;
		DB.init();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 478, 755);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(232, 245, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(230, 244, 255));
		panel.setBounds(12, 10, 440, 192);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lbOrderCom = new JLabel("주문이 완료되었습니다.");
		lbOrderCom.setFont(new Font("굴림", Font.BOLD, 25));
		lbOrderCom.setBounds(78, 10, 279, 30);
		panel.add(lbOrderCom);
		
		JLabel lbOrderTitle = new JLabel("주문번호");
		lbOrderTitle.setFont(new Font("굴림", Font.BOLD, 25));
		lbOrderTitle.setBounds(165, 83, 104, 30);
		panel.add(lbOrderTitle);
		
		lbOrderNum = new JLabel("");
		lbOrderNum.setFont(new Font("굴림", Font.BOLD, 25));
		lbOrderNum.setBounds(192, 127, 50, 30);
		panel.add(lbOrderNum);
		
		JSeparator separator = new JSeparator();
		separator.setBounds(12, 212, 440, 2);
		contentPane.add(separator);
		
		JLabel lblNewLabel = new JLabel("주문 내역");
		lblNewLabel.setFont(new Font("굴림", Font.BOLD, 25));
		lblNewLabel.setBounds(170, 224, 118, 38);
		contentPane.add(lblNewLabel);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(12, 261, 440, 320);
		contentPane.add(scrollPane);
		
		taReceipt = new JTextArea();
		taReceipt.setFont(new Font("굴림", Font.BOLD, 15));
		taReceipt.setEditable(false);
		scrollPane.setViewportView(taReceipt);
		
		JPanel panelBtn = new JPanel();
		panelBtn.setBackground(new Color(230, 244, 255));
		panelBtn.setBounds(12, 591, 440, 117);
		contentPane.add(panelBtn);
		panelBtn.setLayout(null);
		
		JButton btnHome = new JButton("처음으로");
		btnHome.setBackground(new Color(206, 234, 255));
		btnHome.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				Order order = new Order();
				order.setVisible(true);
			}
		});
		btnHome.setFont(new Font("굴림", Font.BOLD, 25));
		btnHome.setBounds(0, 0, 193, 125);
		panelBtn.add(btnHome);
		
		JButton btnEnd = new JButton("끝내기");
		btnEnd.setBackground(new Color(206, 234, 255));
		btnEnd.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		btnEnd.setFont(new Font("굴림", Font.BOLD, 25));
		btnEnd.setBounds(247, 0, 193, 125);
		panelBtn.add(btnEnd);
		
		loadOrderData(orderNumber);
	}
	private void loadOrderData(int orderNumber) {
		String sql = "SELECT name, quantity, totalPrice FROM orders WHERE orders_number = ?";
		ResultSet rs = DB.executeQuery(sql, orderNumber);
		StringBuilder sb = new StringBuilder();
		int sum = 0;
		NumberFormat nf = NumberFormat.getInstance();
		
		sb.append(String.format("%-30s %-20s %-10s\n", "제품", "수량", "금액"));
		sb.append("------------------------------------------\n");
		
		try {
			while(rs.next()) {
				String name = rs.getString("name");
				int quantity = rs.getInt("quantity");
				int total = rs.getInt("totalPrice");
				
				sum += total;
				String formattedTotal = nf.format(total);
				
				sb.append(String.format("%-20s %-20s %-10s\n", name, quantity, formattedTotal));
				
			}
			String formattedSum = nf.format(sum);
			sb.append("\n------------------------------------------\n");
			sb.append(String.format("%-30s %20s\n" , "총 금액", formattedSum));
			taReceipt.setText(sb.toString());
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		lbOrderNum.setText(String.format("%03d", orderNumber));
		this.setResizable(false);
	}
}
