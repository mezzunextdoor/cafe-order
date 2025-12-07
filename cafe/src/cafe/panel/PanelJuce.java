package cafe.panel;

import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.border.LineBorder;

import cafe.Order;

import java.awt.Color;
import java.awt.FlowLayout;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class PanelJuce extends JPanel {

	private static final long serialVersionUID = 1L;
	private int strawberryCount, watermelonCount, orangeCount, limeCount, lemonCount = 0; // 각 메뉴의 주문수량 0으로 초기화

	private Order orderFrame;

	/**
	 * Create the panel.
	 * @param orderFrame 
	 */
	public PanelJuce(Order orderFrame) {
		this.orderFrame = orderFrame;
		setLayout(null);
		
		JPanel panelJuce = new JPanel();
		panelJuce.setBackground(new Color(221, 240, 255));
		panelJuce.setLayout(null);
		panelJuce.setBounds(0, 0, 462, 447);
		add(panelJuce);
		
		JPanel orangeAde = new JPanel();
		orangeAde.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				orangeAde.setBackground(Color.LIGHT_GRAY);  // 마우스를 누를 때 배경색 회색 변경
			}

			@Override
			public void mouseReleased(MouseEvent e) {
				orangeCount++;  // 오렌지에이드 주문수량 1 증가
				orangeAde.setBackground(new Color(240,240,240));  // 배경색이 원래대로 돌아옴
			}
			@Override
			public void mouseClicked(MouseEvent e) {
				String name = "오렌지에이드";
				int price = 3000;
				
				if (SwingUtilities.isLeftMouseButton(e)) {
					orderFrame.addToCart(name, price);  
		        } else if (SwingUtilities.isRightMouseButton(e)) {
		        	orderFrame.removeFromCart(name); 
		        }
			}
		});
		orangeAde.setLayout(null);
		orangeAde.setBounds(313, 23, 134, 198);
		panelJuce.add(orangeAde);
		orangeAde.setBorder(new LineBorder(Color.BLACK, 2));
		
		JLabel lblNewLabel_4 = new JLabel("");
		lblNewLabel_4.setIcon(new ImageIcon("C:\\Users\\gram\\Desktop\\Project\\icon\\orangeade.png"));
		lblNewLabel_4.setBounds(2, 5, 130, 130);
		orangeAde.add(lblNewLabel_4);
		
		JLabel lblNewLabel_1_2 = new JLabel("오렌지에이드");
		lblNewLabel_1_2.setFont(new Font("굴림", Font.PLAIN, 13));
		lblNewLabel_1_2.setBounds(27, 140, 81, 16);
		orangeAde.add(lblNewLabel_1_2);
		
		JLabel lblNewLabel_2_2 = new JLabel("3,000원");
		lblNewLabel_2_2.setFont(new Font("굴림", Font.PLAIN, 13));
		lblNewLabel_2_2.setBounds(45, 160, 45, 16);
		orangeAde.add(lblNewLabel_2_2);
		
		JPanel limeAde = new JPanel();
		limeAde.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				limeAde.setBackground(Color.LIGHT_GRAY);
			}

			@Override
			public void mouseReleased(MouseEvent e) {
				limeCount++;
				limeAde.setBackground(new Color(240,240,240));
			}

			@Override
			public void mouseClicked(MouseEvent e) {
				String name = "라임에이드";
				int price = 2800;
				
				if (SwingUtilities.isLeftMouseButton(e)) {
					orderFrame.addToCart(name, price);  
		        } else if (SwingUtilities.isRightMouseButton(e)) {
		        	orderFrame.removeFromCart(name); 
		        }
			}
		});
		limeAde.setLayout(null);
		limeAde.setBounds(15, 238, 134, 198);
		panelJuce.add(limeAde);
		limeAde.setBorder(new LineBorder(Color.BLACK, 2));
		
		JLabel lblNewLabel_4_1 = new JLabel("");
		lblNewLabel_4_1.setIcon(new ImageIcon("C:\\Users\\gram\\Desktop\\Project\\icon\\limeade.png"));
		lblNewLabel_4_1.setBounds(2, 5, 130, 130);
		limeAde.add(lblNewLabel_4_1);
		
		JLabel lblNewLabel_1_2_1 = new JLabel("라임에이드");
		lblNewLabel_1_2_1.setFont(new Font("굴림", Font.PLAIN, 13));
		lblNewLabel_1_2_1.setBounds(35, 140, 65, 16);
		limeAde.add(lblNewLabel_1_2_1);
		
		JLabel lblNewLabel_2_2_1 = new JLabel("2,800원");
		lblNewLabel_2_2_1.setFont(new Font("굴림", Font.PLAIN, 13));
		lblNewLabel_2_2_1.setBounds(45, 160, 45, 16);
		limeAde.add(lblNewLabel_2_2_1);
		
		JPanel lemonAde = new JPanel();
		lemonAde.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				lemonAde.setBackground(Color.LIGHT_GRAY);
			}

			@Override
			public void mouseReleased(MouseEvent e) {
				lemonCount++;
				lemonAde.setBackground(new Color(240,240,240));
			}
			@Override
			public void mouseClicked(MouseEvent e) {
				String name = "레몬에이드";
				int price = 2500;

				if (SwingUtilities.isLeftMouseButton(e)) {
					orderFrame.addToCart(name, price);  
		        } else if (SwingUtilities.isRightMouseButton(e)) {
		        	orderFrame.removeFromCart(name); 
		        }			
			}
		});
		lemonAde.setLayout(null);
		lemonAde.setBounds(164, 238, 134, 198);
		panelJuce.add(lemonAde);
		lemonAde.setBorder(new LineBorder(Color.BLACK, 2));
		
		JLabel lblNewLabel_4_1_1 = new JLabel("");
		lblNewLabel_4_1_1.setIcon(new ImageIcon("C:\\Users\\gram\\Desktop\\Project\\icon\\lemonade.png"));
		lblNewLabel_4_1_1.setBounds(2, 5, 130, 130);
		lemonAde.add(lblNewLabel_4_1_1);
		
		JLabel lblNewLabel_1_2_1_1 = new JLabel("레몬에이드");
		lblNewLabel_1_2_1_1.setFont(new Font("굴림", Font.PLAIN, 13));
		lblNewLabel_1_2_1_1.setBounds(35, 140, 65, 16);
		lemonAde.add(lblNewLabel_1_2_1_1);
		
		JLabel lblNewLabel_2_2_1_1 = new JLabel("2,500원");
		lblNewLabel_2_2_1_1.setFont(new Font("굴림", Font.PLAIN, 13));
		lblNewLabel_2_2_1_1.setBounds(45, 160, 45, 16);
		lemonAde.add(lblNewLabel_2_2_1_1);
		
		JPanel strawberryJuce = new JPanel();
		strawberryJuce.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				strawberryJuce.setBackground(Color.LIGHT_GRAY);
			}

			@Override
			public void mouseReleased(MouseEvent e) {
				strawberryCount++; 
				strawberryJuce.setBackground(new Color(240,240,240));
			}
			@Override
			public void mouseClicked(MouseEvent e) {
				String name = "딸기주스";
				int price = 3500;
				
				if (SwingUtilities.isLeftMouseButton(e)) {
					orderFrame.addToCart(name, price);  
		        } else if (SwingUtilities.isRightMouseButton(e)) {
		        	orderFrame.removeFromCart(name); 
		        }
			}
		});
		strawberryJuce.setBounds(15, 23, 134, 198);
		panelJuce.add(strawberryJuce);
		strawberryJuce.setLayout(null);
		strawberryJuce.setBorder(new LineBorder(Color.BLACK, 2));
		
		JLabel lblNewLabel_4_2 = new JLabel("");
		lblNewLabel_4_2.setIcon(new ImageIcon("C:\\Users\\gram\\Desktop\\Project\\icon\\strawberryjuce.png"));
		lblNewLabel_4_2.setBounds(2, 5, 130, 130);
		strawberryJuce.add(lblNewLabel_4_2);
		
		JLabel lblNewLabel_1_2_2 = new JLabel("딸기주스");
		lblNewLabel_1_2_2.setFont(new Font("굴림", Font.PLAIN, 13));
		lblNewLabel_1_2_2.setBounds(41, 140, 52, 16);
		strawberryJuce.add(lblNewLabel_1_2_2);
		
		JLabel lblNewLabel_2_2_2 = new JLabel("3,500원");
		lblNewLabel_2_2_2.setFont(new Font("굴림", Font.PLAIN, 13));
		lblNewLabel_2_2_2.setBounds(45, 160, 45, 16);
		strawberryJuce.add(lblNewLabel_2_2_2);
		
		JPanel watermelonJuce = new JPanel();
		watermelonJuce.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				watermelonJuce.setBackground(Color.LIGHT_GRAY);
			}

			@Override
			public void mouseReleased(MouseEvent e) {
				watermelonCount++;
				watermelonJuce.setBackground(new Color(240,240,240));
			}
			@Override
			public void mouseClicked(MouseEvent e) {
				String name = "수박주스";
				int price = 4000;
				
				if (SwingUtilities.isLeftMouseButton(e)) {
		            orderFrame.addToCart(name, price);  
		        } else if (SwingUtilities.isRightMouseButton(e)) {
		            orderFrame.removeFromCart(name); 
		        }
			}
		});
		watermelonJuce.setLayout(null);
		watermelonJuce.setBounds(164, 23, 134, 198);
		panelJuce.add(watermelonJuce);
		watermelonJuce.setBorder(new LineBorder(Color.BLACK, 2));
		
		JLabel lblNewLabel_4_3 = new JLabel("");
		lblNewLabel_4_3.setIcon(new ImageIcon("C:\\Users\\gram\\Desktop\\Project\\icon\\watermelonjuce.png"));
		lblNewLabel_4_3.setBounds(2, 5, 130, 130);
		watermelonJuce.add(lblNewLabel_4_3);
		
		JLabel lblNewLabel_1_2_3 = new JLabel("수박주스");
		lblNewLabel_1_2_3.setFont(new Font("굴림", Font.PLAIN, 13));
		lblNewLabel_1_2_3.setBounds(41, 140, 52, 16);
		watermelonJuce.add(lblNewLabel_1_2_3);
		
		JLabel lblNewLabel_2_2_3 = new JLabel("4,000원");
		lblNewLabel_2_2_3.setFont(new Font("굴림", Font.PLAIN, 13));
		lblNewLabel_2_2_3.setBounds(45, 160, 45, 16);
		watermelonJuce.add(lblNewLabel_2_2_3);

	}

}
