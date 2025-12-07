package cafe.panel;

import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.Font;
import java.awt.CardLayout;
import cafe.Order;

public class Container extends JPanel {

	private static final long serialVersionUID = 1L;

	/**
	 * Create the panel.
	 */
    
    private CardLayout cardLayout;

	private Order orderFrame;



    public static final String PANEL_COFFEE = "coffee";
    public static final String PANEL_JUCE = "juce";
    public static final String PANEL_TEA = "tea";
    public static final String PANEL_DESSERT = "dessert";
    
   
    public Container(Order orderFrame) {
    	this.orderFrame = orderFrame;
        // CardLayout 설정
        cardLayout = new CardLayout();
        setLayout(cardLayout);

        // 메뉴별 패널 추가 (이름으로 나중에 전환 가능)
        add(new PanelCoffee(orderFrame), PANEL_COFFEE);
        add(new PanelJuce(orderFrame), PANEL_JUCE);
        add(new PanelTea(orderFrame), PANEL_TEA);
        add(new PanelDessert(orderFrame), PANEL_DESSERT);

        // 초기 화면: 커피
        cardLayout.show(this, PANEL_COFFEE);
    }
	
    // 외부에서 카드 전환을 요청하는 메서드
    public void showPanel(String name) {
        cardLayout.show(this, name);
    }
}
