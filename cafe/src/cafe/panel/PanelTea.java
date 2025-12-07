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

public class PanelTea extends JPanel {

	private static final long serialVersionUID = 1L;
	private int peppermintCount, yujaCount, greenCount = 0; // 각 메뉴의 주문수량 0으로 초기화
	
	private Order orderFrame;


	/**
	 * Create the panel.
	 * @param orderFrame 
	 */
	public PanelTea(Order orderFrame) {
		this.orderFrame = orderFrame;
		setLayout(null);
		
		JPanel panelTea = new JPanel();
		panelTea.setBackground(new Color(221, 240, 255));
		panelTea.setLayout(null);
		panelTea.setBounds(0, 0, 462, 447);
		add(panelTea);
		
		JPanel greenTea = new JPanel();
		greenTea.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				greenTea.setBackground(Color.LIGHT_GRAY);
			}

			@Override
			public void mouseReleased(MouseEvent e) { // 마우스를 뗄 때
				greenCount++;  // 녹차 주문수량 1 증가
				greenTea.setBackground(new Color(240,240,240));  // 배경색이 원래대로 돌아옴
			}
			@Override
			public void mouseClicked(MouseEvent e) {
				String name = "녹차";
				int price = 3500;
				
				if (SwingUtilities.isLeftMouseButton(e)) {
					orderFrame.addToCart(name, price);  
		        } else if (SwingUtilities.isRightMouseButton(e)) {
		        	orderFrame.removeFromCart(name); 
		        }
			}
		});
		greenTea.setLayout(null);
		greenTea.setBounds(313, 23, 134, 198);
		panelTea.add(greenTea);
		greenTea.setBorder(new LineBorder(Color.BLACK, 2));
		
		JLabel lblNewLabel_4 = new JLabel("");
		lblNewLabel_4.setIcon(new ImageIcon("C:\\Users\\gram\\Desktop\\Project\\icon\\greentea.png"));
		lblNewLabel_4.setBounds(2, 5, 130, 130);
		greenTea.add(lblNewLabel_4);
		
		JLabel lblNewLabel_1_2 = new JLabel("녹차");
		lblNewLabel_1_2.setFont(new Font("굴림", Font.PLAIN, 13));
		lblNewLabel_1_2.setBounds(54, 140, 26, 16);
		greenTea.add(lblNewLabel_1_2);
		
		JLabel lblNewLabel_2_2 = new JLabel("3,000원");
		lblNewLabel_2_2.setFont(new Font("굴림", Font.PLAIN, 13));
		lblNewLabel_2_2.setBounds(45, 160, 45, 16);
		greenTea.add(lblNewLabel_2_2);
		
		JPanel peppermintTea = new JPanel();
		peppermintTea.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				peppermintTea.setBackground(Color.LIGHT_GRAY);
			}

			@Override
			public void mouseReleased(MouseEvent e) {
				peppermintCount++;
				peppermintTea.setBackground(new Color(240,240,240));
			}

			@Override
			public void mouseClicked(MouseEvent e) {
				String name = "페퍼민트";
				int price = 3800;
				
				if (SwingUtilities.isLeftMouseButton(e)) {
					orderFrame.addToCart(name, price);  
		        } else if (SwingUtilities.isRightMouseButton(e)) {
		        	orderFrame.removeFromCart(name); 
		        }
			}
		});
		peppermintTea.setLayout(null);
		peppermintTea.setBounds(15, 23, 134, 198);
		panelTea.add(peppermintTea);
		peppermintTea.setBorder(new LineBorder(Color.BLACK, 2));
		
		JLabel lblNewLabel_4_2 = new JLabel("");
		lblNewLabel_4_2.setIcon(new ImageIcon("C:\\Users\\gram\\Desktop\\Project\\icon\\pepperminttea.png"));
		lblNewLabel_4_2.setBounds(2, 5, 130, 130);
		peppermintTea.add(lblNewLabel_4_2);
		
		JLabel lblNewLabel_1_2_2 = new JLabel("페퍼민트차");
		lblNewLabel_1_2_2.setFont(new Font("굴림", Font.PLAIN, 13));
		lblNewLabel_1_2_2.setBounds(35, 140, 65, 16);
		peppermintTea.add(lblNewLabel_1_2_2);
		
		JLabel lblNewLabel_2_2_2 = new JLabel("3,800원");
		lblNewLabel_2_2_2.setFont(new Font("굴림", Font.PLAIN, 13));
		lblNewLabel_2_2_2.setBounds(45, 160, 45, 16);
		peppermintTea.add(lblNewLabel_2_2_2);
		
		JPanel yujaTea = new JPanel();
		yujaTea.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				yujaTea.setBackground(Color.LIGHT_GRAY);
			}

			@Override
			public void mouseReleased(MouseEvent e) {
				yujaCount++;
				yujaTea.setBackground(new Color(240,240,240));
			}
			@Override
			public void mouseClicked(MouseEvent e) {
				String name = "유자차";
				int price = 3700;
				
				if (SwingUtilities.isLeftMouseButton(e)) {
					orderFrame.addToCart(name, price);  
		        } else if (SwingUtilities.isRightMouseButton(e)) {
		        	orderFrame.removeFromCart(name); 
		        }
			}
		});
		yujaTea.setLayout(null);
		yujaTea.setBounds(164, 23, 134, 198);
		panelTea.add(yujaTea);
		yujaTea.setBorder(new LineBorder(Color.BLACK, 2));
		
		JLabel lblNewLabel_4_3 = new JLabel("");
		lblNewLabel_4_3.setIcon(new ImageIcon("C:\\Users\\gram\\Desktop\\Project\\icon\\yujatea.png"));
		lblNewLabel_4_3.setBounds(2, 5, 130, 130);
		yujaTea.add(lblNewLabel_4_3);
		
		JLabel lblNewLabel_1_2_3 = new JLabel("유자차");
		lblNewLabel_1_2_3.setFont(new Font("굴림", Font.PLAIN, 13));
		lblNewLabel_1_2_3.setBounds(48, 140, 39, 16);
		yujaTea.add(lblNewLabel_1_2_3);
		
		JLabel lblNewLabel_2_2_3 = new JLabel("3,700원");
		lblNewLabel_2_2_3.setFont(new Font("굴림", Font.PLAIN, 13));
		lblNewLabel_2_2_3.setBounds(45, 160, 45, 16);
		yujaTea.add(lblNewLabel_2_2_3);

	}
}
