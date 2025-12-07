package cafe.panel;

import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.border.LineBorder;

import cafe.Order;

import javax.swing.JLabel;
import javax.swing.ImageIcon;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class PanelDessert extends JPanel {

	private static final long serialVersionUID = 1L;
	private int cookieCount, cakeCount, donutCount, macaronsCount = 0; // 각 메뉴의 주문수량 0으로 초기화
	
	private Order orderFrame;
 

	/**
	 * Create the panel.
	 * @param orderFrame 
	 */
	public PanelDessert(Order orderFrame) {
		this.orderFrame = orderFrame;
		setLayout(null);
		
		JPanel panelDessert = new JPanel();
		panelDessert.setBackground(new Color(221, 240, 255));
		panelDessert.setLayout(null);
		panelDessert.setBounds(0, 0, 462, 447);
		add(panelDessert);
		
		JPanel donut = new JPanel();
		donut.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				donut.setBackground(Color.LIGHT_GRAY);  // 마우스를 누를 때 배경색 회색 변경
			}

			@Override
			public void mouseReleased(MouseEvent e) {  // 마우스를 뗄 때
				donutCount++;  // 도넛 주문수량 1 증가
				donut.setBackground(new Color(240,240,240));  // 배경색이 원래대로 돌아옴
			}
			@Override
			public void mouseClicked(MouseEvent e) {
				String name = "도넛";
				int price = 2600;
				
				if (SwingUtilities.isLeftMouseButton(e)) {
		            orderFrame.addToCart(name, price);  
		        } else if (SwingUtilities.isRightMouseButton(e)) {
		        	orderFrame.removeFromCart(name); 
		        }
			}
		});
		donut.setLayout(null);
		donut.setBounds(313, 23, 134, 198);
		panelDessert.add(donut);
		donut.setBorder(new LineBorder(Color.BLACK, 2));
		
		JLabel lblNewLabel_4 = new JLabel("");
		lblNewLabel_4.setIcon(new ImageIcon("C:\\Users\\gram\\Desktop\\Project\\icon\\donut.png"));
		lblNewLabel_4.setBounds(2, 5, 130, 130);
		donut.add(lblNewLabel_4);
		
		JLabel lblNewLabel_1_2 = new JLabel("도넛");
		lblNewLabel_1_2.setFont(new Font("굴림", Font.PLAIN, 13));
		lblNewLabel_1_2.setBounds(54, 140, 26, 16);
		donut.add(lblNewLabel_1_2);
		
		JLabel lblNewLabel_2_2 = new JLabel("2,600원");
		lblNewLabel_2_2.setFont(new Font("굴림", Font.PLAIN, 13));
		lblNewLabel_2_2.setBounds(45, 160, 45, 16);
		donut.add(lblNewLabel_2_2);
		
		JPanel macarons = new JPanel();
		macarons.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				macarons.setBackground(Color.LIGHT_GRAY);
			}

			@Override
			public void mouseReleased(MouseEvent e) {
				macaronsCount++;
				macarons.setBackground(new Color(240,240,240));
			}
			@Override
			public void mouseClicked(MouseEvent e) {
				String name = "마카롱";
				int price = 1800;
				
				if (SwingUtilities.isLeftMouseButton(e)) {
					orderFrame.addToCart(name, price);  
		        } else if (SwingUtilities.isRightMouseButton(e)) {
		        	orderFrame.removeFromCart(name); 
		        }
			}
		});
		macarons.setLayout(null);
		macarons.setBounds(15, 238, 134, 198);
		panelDessert.add(macarons);
		macarons.setBorder(new LineBorder(Color.BLACK, 2));
		
		JLabel lblNewLabel_4_1 = new JLabel("");
		lblNewLabel_4_1.setIcon(new ImageIcon("C:\\Users\\gram\\Desktop\\Project\\icon\\macarons.png"));
		lblNewLabel_4_1.setBounds(2, 5, 130, 130);
		macarons.add(lblNewLabel_4_1);
		
		JLabel lblNewLabel_1_2_1 = new JLabel("마카롱");
		lblNewLabel_1_2_1.setFont(new Font("굴림", Font.PLAIN, 13));
		lblNewLabel_1_2_1.setBounds(48, 140, 39, 16);
		macarons.add(lblNewLabel_1_2_1);
		
		JLabel lblNewLabel_2_2_1 = new JLabel("1,800원");
		lblNewLabel_2_2_1.setFont(new Font("굴림", Font.PLAIN, 13));
		lblNewLabel_2_2_1.setBounds(45, 160, 45, 16);
		macarons.add(lblNewLabel_2_2_1);
		
		JPanel cookie = new JPanel();
		cookie.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				cookie.setBackground(Color.LIGHT_GRAY);
			}

			@Override
			public void mouseReleased(MouseEvent e) {
				cookieCount++;
				cookie.setBackground(new Color(240,240,240));
			}
			@Override
			public void mouseClicked(MouseEvent e) {
				String name = "쿠키";
				int price = 2000;
				
				if (SwingUtilities.isLeftMouseButton(e)) {
					orderFrame.addToCart(name, price);  
		        } else if (SwingUtilities.isRightMouseButton(e)) {
		        	orderFrame.removeFromCart(name); 
		        }
			}
		});
		cookie.setLayout(null);
		cookie.setBounds(15, 23, 134, 198);
		panelDessert.add(cookie);
		cookie.setBorder(new LineBorder(Color.BLACK, 2));
		
		JLabel lblNewLabel_4_2 = new JLabel("");
		lblNewLabel_4_2.setIcon(new ImageIcon("C:\\Users\\gram\\Desktop\\Project\\icon\\cookie.png"));
		lblNewLabel_4_2.setBounds(2, 5, 130, 130);
		cookie.add(lblNewLabel_4_2);
		
		JLabel lblNewLabel_1_2_2 = new JLabel("쿠키");
		lblNewLabel_1_2_2.setFont(new Font("굴림", Font.PLAIN, 13));
		lblNewLabel_1_2_2.setBounds(54, 140, 26, 16);
		cookie.add(lblNewLabel_1_2_2);
		
		JLabel lblNewLabel_2_2_2 = new JLabel("2,000원");
		lblNewLabel_2_2_2.setFont(new Font("굴림", Font.PLAIN, 13));
		lblNewLabel_2_2_2.setBounds(45, 160, 45, 16);
		cookie.add(lblNewLabel_2_2_2);
		
		JPanel cake = new JPanel();
		cake.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				cake.setBackground(Color.LIGHT_GRAY);
			}

			@Override
			public void mouseReleased(MouseEvent e) {
				cakeCount++;
				cake.setBackground(new Color(240,240,240));
			}
			@Override
			public void mouseClicked(MouseEvent e) {
				String name = "조각케이크";
				int price = 3500;
				
				if (SwingUtilities.isLeftMouseButton(e)) {
					orderFrame.addToCart(name, price);  
		        } else if (SwingUtilities.isRightMouseButton(e)) {
		        	orderFrame.removeFromCart(name); 
		        }
			}
		});
		cake.setLayout(null);
		cake.setBounds(164, 23, 134, 198);
		panelDessert.add(cake);
		cake.setBorder(new LineBorder(Color.BLACK, 2));
		
		JLabel lblNewLabel_4_3 = new JLabel("");
		lblNewLabel_4_3.setIcon(new ImageIcon("C:\\Users\\gram\\Desktop\\Project\\icon\\picecake.png"));
		lblNewLabel_4_3.setBounds(2, 5, 130, 130);
		cake.add(lblNewLabel_4_3);
		
		JLabel lblNewLabel_1_2_3 = new JLabel("조각케이크");
		lblNewLabel_1_2_3.setFont(new Font("굴림", Font.PLAIN, 13));
		lblNewLabel_1_2_3.setBounds(35, 140, 65, 16);
		cake.add(lblNewLabel_1_2_3);
		
		JLabel lblNewLabel_2_2_3 = new JLabel("3,500원");
		lblNewLabel_2_2_3.setFont(new Font("굴림", Font.PLAIN, 13));
		lblNewLabel_2_2_3.setBounds(45, 160, 45, 16);
		cake.add(lblNewLabel_2_2_3);

	}

}
