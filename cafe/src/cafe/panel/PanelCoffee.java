package cafe.panel;

import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.border.LineBorder;

import cafe.Order;

import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.awt.Font;
import java.awt.PageAttributes.OriginType;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class PanelCoffee extends JPanel {
	

	private static final long serialVersionUID = 1L;
	private int iceAmeCount, hotAmeCount, latteCount, espressoCount = 0; // 각 메뉴의 주문수량 0으로 초기화
	
	private Order orderFrame;

	/**
	 * Create the panel.
	 */
	public PanelCoffee(Order orderFrame) {
		
		this.orderFrame = orderFrame;
		setLayout(null);
		
		JPanel panelCoffee = new JPanel();
		panelCoffee.setBackground(new Color(221, 240, 255));
		panelCoffee.setLayout(null);
		panelCoffee.setBounds(0, 0, 462, 447);
		add(panelCoffee);
		
		JPanel iceAmericano = new JPanel();
		iceAmericano.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				iceAmericano.setBackground(Color.LIGHT_GRAY); // 마우스를 누를 때 배경색 회색 변경
			}

			@Override
			public void mouseReleased(MouseEvent e) {
				iceAmeCount++;  // 아이스 아메리카노 주문수량 1 증가
				iceAmericano.setBackground(new Color(240,240,240)); // 배경색이 원래대로 돌아옴
			}

			@Override
			public void mouseClicked(MouseEvent e) {
				String name = "아메리카노(ICE)";
				int price = 2000;
				
				if (SwingUtilities.isLeftMouseButton(e)) {
		            orderFrame.addToCart(name, price);  
		        } else if (SwingUtilities.isRightMouseButton(e)) {
		        	orderFrame.removeFromCart(name); 
		        }
			}
		});
		iceAmericano.setLayout(null);
		iceAmericano.setBorder(new LineBorder(Color.BLACK, 2));
		iceAmericano.setBounds(15, 23, 134, 198);
		panelCoffee.add(iceAmericano);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("C:\\Users\\gram\\Desktop\\Project\\icon\\iceamericano.png"));
		lblNewLabel.setBounds(2, 5, 130, 130);
		iceAmericano.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("아메리카노(ICE)");
		lblNewLabel_1.setFont(new Font("굴림", Font.PLAIN, 13));
		lblNewLabel_1.setBounds(19, 140, 95, 16);
		iceAmericano.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("2,000원");
		lblNewLabel_2.setFont(new Font("굴림", Font.PLAIN, 13));
		lblNewLabel_2.setBounds(44, 161, 45, 16);
		iceAmericano.add(lblNewLabel_2);
		
		JPanel hotAmericano = new JPanel();
		hotAmericano.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				hotAmericano.setBackground(Color.LIGHT_GRAY);
			}

			@Override
			public void mouseReleased(MouseEvent e) {
				hotAmeCount++;
				hotAmericano.setBackground(new Color(240,240,240));
			}
			@Override
			public void mouseClicked(MouseEvent e) {
				String name = "아메리카노(HOT)";
				int price = 1500;
				
				if (SwingUtilities.isLeftMouseButton(e)) {
					orderFrame.addToCart(name, price);  
		        } else if (SwingUtilities.isRightMouseButton(e)) {
		        	orderFrame.removeFromCart(name); 
		        }			}
		});
		hotAmericano.setLayout(null);
		hotAmericano.setBorder(new LineBorder(Color.BLACK, 2));
		hotAmericano.setBounds(164, 23, 134, 198);
		panelCoffee.add(hotAmericano);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon("C:\\Users\\gram\\Desktop\\Project\\icon\\hotamericano.png"));
		lblNewLabel_3.setBounds(2, 5, 130, 130);
		hotAmericano.add(lblNewLabel_3);
		
		JLabel lblNewLabel_1_1 = new JLabel("아메리카노(HOT)");
		lblNewLabel_1_1.setFont(new Font("굴림", Font.PLAIN, 13));
		lblNewLabel_1_1.setBounds(16, 140, 102, 16);
		hotAmericano.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_2_1 = new JLabel("1,500원");
		lblNewLabel_2_1.setFont(new Font("굴림", Font.PLAIN, 13));
		lblNewLabel_2_1.setBounds(44, 161, 45, 16);
		hotAmericano.add(lblNewLabel_2_1);
		
		JPanel latte = new JPanel();
		latte.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				latte.setBackground(Color.LIGHT_GRAY);
			}

			@Override
			public void mouseReleased(MouseEvent e) {
				latteCount++;
				latte.setBackground(new Color(240,240,240));
			}
			@Override
			public void mouseClicked(MouseEvent e) {
				String name = "카페라떼";
				int price = 3000;

				if (SwingUtilities.isLeftMouseButton(e)) {
					orderFrame.addToCart(name, price);  
		        } else if (SwingUtilities.isRightMouseButton(e)) {
		        	orderFrame.removeFromCart(name); 
		        }			}
		});
		latte.setLayout(null);
		latte.setBorder(new LineBorder(Color.BLACK, 2));
		latte.setBounds(313, 23, 134, 198);
		panelCoffee.add(latte);
		
		JLabel lblNewLabel_4 = new JLabel("");
		lblNewLabel_4.setIcon(new ImageIcon("C:\\Users\\gram\\Desktop\\Project\\icon\\latte.png"));
		lblNewLabel_4.setBounds(2, 5, 130, 130);
		latte.add(lblNewLabel_4);
		
		JLabel lblNewLabel_1_2 = new JLabel("카페라떼");
		lblNewLabel_1_2.setFont(new Font("굴림", Font.PLAIN, 13));
		lblNewLabel_1_2.setBounds(41, 140, 52, 16);
		latte.add(lblNewLabel_1_2);
		
		JLabel lblNewLabel_2_2 = new JLabel("3,000원");
		lblNewLabel_2_2.setFont(new Font("굴림", Font.PLAIN, 13));
		lblNewLabel_2_2.setBounds(45, 160, 45, 16);
		latte.add(lblNewLabel_2_2);
		
		JPanel espresso = new JPanel();
		espresso.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				espresso.setBackground(Color.LIGHT_GRAY);
			}

			@Override
			public void mouseReleased(MouseEvent e) {
				espressoCount++;
				espresso.setBackground(new Color(240,240,240));
			}
			@Override
			public void mouseClicked(MouseEvent e) {
				String name = "에스프레소";
				int price = 1500;

				if (SwingUtilities.isLeftMouseButton(e)) {
		            orderFrame.addToCart(name, price);  
		        } else if (SwingUtilities.isRightMouseButton(e)) {
		            orderFrame.removeFromCart(name); 
		        }			}
		});
		espresso.setLayout(null);
		espresso.setBorder(new LineBorder(Color.BLACK, 2));
		espresso.setBounds(15, 238, 134, 198);
		panelCoffee.add(espresso);
		
		JLabel lblNewLabel_4_1 = new JLabel("");
		lblNewLabel_4_1.setIcon(new ImageIcon("C:\\Users\\gram\\Desktop\\Project\\icon\\espresso.png"));
		lblNewLabel_4_1.setBounds(2, 5, 130, 130);
		espresso.add(lblNewLabel_4_1);
		
		JLabel lblNewLabel_1_2_1 = new JLabel("에스프레소");
		lblNewLabel_1_2_1.setFont(new Font("굴림", Font.PLAIN, 13));
		lblNewLabel_1_2_1.setBounds(35, 140, 65, 16);
		espresso.add(lblNewLabel_1_2_1);
		
		JLabel lblNewLabel_2_2_1 = new JLabel("1,500원");
		lblNewLabel_2_2_1.setFont(new Font("굴림", Font.PLAIN, 13));
		lblNewLabel_2_2_1.setBounds(45, 160, 45, 16);
		espresso.add(lblNewLabel_2_2_1);

	}

}
