package cafe;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import java.awt.CardLayout;
import java.awt.Color;

import javax.swing.JMenuBar;
import javax.swing.JMenu;
import java.awt.Font;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JSeparator;
import javax.swing.JScrollBar;
import com.jgoodies.forms.layout.FormLayout;
import com.jgoodies.forms.layout.ColumnSpec;
import com.jgoodies.forms.layout.RowSpec;
import com.mysql.cj.protocol.Resultset;
import com.mysql.cj.xdevapi.PreparableStatement;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import cafe.panel.Container;
import cafe.panel.PanelJuce;

import javax.swing.JScrollPane;
import java.awt.BorderLayout;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.BoxLayout;
import javax.swing.SpringLayout;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import com.jgoodies.forms.layout.FormSpecs;
import net.miginfocom.swing.MigLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Order extends JFrame {

	private static final long serialVersionUID = 1L;
	
	private JPanel contentPane;
	private JTextArea tACart;
	private JTextArea tATotal;
	
	
    private Map<String, Integer> cartItems = new LinkedHashMap<>();
    private Map<String, Integer> itemPrices = new LinkedHashMap<>();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Order frame = new Order();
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
	public Order() {
		DB.init();
		this.setResizable(false);
		setTitle("주문하기");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 478, 755);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel orderQuantity = new JPanel();
		orderQuantity.setBounds(0, 478, 462, 238);
		contentPane.add(orderQuantity);
		orderQuantity.setLayout(null);
		
		tATotal = new JTextArea();
		tATotal.setFont(new Font("돋움체", Font.BOLD, 19));
		tATotal.setBounds(296, 24, 154, 85);
		orderQuantity.add(tATotal);
		
		JButton btnPayment = new JButton("결제하기");
		btnPayment.setBackground(new Color(208, 234, 255));
		btnPayment.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {
				int orderNumber = getOrderNumber();
				String sql = "INSERT INTO orders (orders_number, name, quantity, totalPrice)"
						+ "VALUES(?, ?, ?, ?)";
				for (String item : cartItems.keySet()) {
					int quantity = cartItems.get(item);
		            int price = itemPrices.get(item);
		            int total = quantity * price;
		            
		            DB.executeUpdate(sql, orderNumber, item, quantity, total);
				}
				
				cartItems.clear();
		        itemPrices.clear();
		        updateCartDisplay();
		        tATotal.setText("0원");
		        
		        OrderConfirm confirm = new OrderConfirm(orderNumber);
		        confirm.setVisible(true);
		        dispose();
			}
		});
		btnPayment.setFont(new Font("맑은 고딕", Font.BOLD, 23));
		btnPayment.setBounds(296, 119, 154, 109);
		orderQuantity.add(btnPayment);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(12, 0, 280, 228);
		orderQuantity.add(scrollPane);
		
		tACart = new JTextArea();
		tACart.setEditable(false);
		tACart.setFont(new Font("Monospaced", Font.BOLD, 12));
		scrollPane.setViewportView(tACart);
		
		JLabel lblNewLabel = new JLabel(" 상품명                         단가         수량         가격");
		scrollPane.setColumnHeaderView(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("총합");
		lblNewLabel_1.setFont(new Font("굴림", Font.PLAIN, 13));
		lblNewLabel_1.setBounds(360, -2, 90, 20);
		orderQuantity.add(lblNewLabel_1);
		
		Container container = new Container(this);
		container.setBackground(new Color(221, 240, 255));
		container.setBounds(0, 31, 462, 447);  // 위치 및 크기 설정
		contentPane.add(container);  // contentPane에 추가

		JButton btnCoffee = new JButton("커피");
		btnCoffee.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				container.showPanel(Container.PANEL_COFFEE);
			}
		});
		btnCoffee.setForeground(new Color(255, 255, 255));
		btnCoffee.setBackground(new Color(155, 205, 255));
		btnCoffee.setFont(new Font("굴림", Font.BOLD, 16));
		btnCoffee.setBounds(1, -2, 114, 33);
		contentPane.add(btnCoffee);
		
		JButton btnJuce = new JButton("주스/에이드");
		btnJuce.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				container.showPanel(Container.PANEL_JUCE);
			}
		});
		btnJuce.setForeground(Color.WHITE);
		btnJuce.setFont(new Font("굴림", Font.BOLD, 16));
		btnJuce.setBackground(new Color(155, 205, 255));
		btnJuce.setBounds(116, -2, 134, 33);
		contentPane.add(btnJuce);
		
		JButton btnTea = new JButton("차");
		btnTea.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				container.showPanel(Container.PANEL_TEA);
			}
		});
		btnTea.setForeground(Color.WHITE);
		btnTea.setFont(new Font("굴림", Font.BOLD, 16));
		btnTea.setBackground(new Color(155, 205, 255));
		btnTea.setBounds(251, -2, 94, 33);
		contentPane.add(btnTea);
		
		JButton btnDessert = new JButton("디저트");
		btnDessert.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				container.showPanel(Container.PANEL_DESSERT);
			}
		});
		btnDessert.setForeground(Color.WHITE);
		btnDessert.setFont(new Font("굴림", Font.BOLD, 16));
		btnDessert.setBackground(new Color(155, 205, 255));
		btnDessert.setBounds(346, -2, 114, 33);
		contentPane.add(btnDessert);
	}
	
    public void addToCart(String item, int price) {
        itemPrices.put(item, price);
        cartItems.put(item, cartItems.getOrDefault(item, 0) + 1);
        updateCartDisplay();
	}
    
    public void removeFromCart(String item) {
        if (!cartItems.containsKey(item)) return;
        int qty = cartItems.get(item);
        if (qty > 1) {
            cartItems.put(item, qty - 1);
        } else {
            // 수량이 1이면 완전히 제거
            cartItems.remove(item);
            itemPrices.remove(item);
        }
        updateCartDisplay();
    }
    
    private void updateCartDisplay() {
        tACart.setText("");
        int total = 0;
 
        for (String item : cartItems.keySet()) {
            int qty = cartItems.get(item);
            int price = itemPrices.get(item);
            int amount = qty * price;
            total += amount;
            tACart.append(String.format("%-8s %5d원 %3d개 %6d원\n", item, price, qty, amount));
        }

        tATotal.setText(total + "원");
        
        
    }
    
    private int getOrderNumber() {
    	int newOrderNumber=1;
    	try {
			Statement stmt = DB.getConn().createStatement();
			ResultSet rs = stmt.executeQuery("SELECT MAX(orders_number) FROM orders");
			if(rs.next()) {
				newOrderNumber = rs.getInt(1) + 1;
			}
			rs.close();
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
    	return newOrderNumber;
    }
    
}
