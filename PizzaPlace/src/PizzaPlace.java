import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.*;

public class PizzaPlace implements ActionListener {
	private final JFrame frame;

	private final JTextField customerNameField;

	private final JRadioButton smallButton;
	private final JRadioButton mediumButton;
	private final JRadioButton largeButton;

	private final JComboBox<String> crustComboBox;

	private final JList<String> toppingsList;

	private final JCheckBox breadSticksCheckBox;
	private final JCheckBox saladCheckBox;
	private final JCheckBox sodaCheckBox;

	private final JTextArea commentsTextArea;

	private final JButton placeOrderButton;
	private final JButton resetValuesButton;

	public static void main(String[] args) {
		SwingUtilities.invokeLater(PizzaPlace::new);
	}

	public PizzaPlace() {
		frame = new JFrame("Pizza Place");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		JPanel mainPanel = new JPanel();
		frame.setContentPane(mainPanel);
		mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
		mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

		JPanel customerPanel = new JPanel();
		customerPanel.setAlignmentX(JPanel.LEFT_ALIGNMENT);
		customerPanel.add(new JLabel("Customer Name:"));
		customerNameField = new JTextField(20);
		customerPanel.add(customerNameField);
		mainPanel.add(customerPanel);

		JPanel sizePanel = new JPanel();
		sizePanel.setAlignmentX(JPanel.LEFT_ALIGNMENT);
		sizePanel.add(new JLabel("Pizza Size:"));
		smallButton = new JRadioButton("Small", true);
		mediumButton = new JRadioButton("Medium");
		largeButton = new JRadioButton("Large");
		sizePanel.add(smallButton);
		sizePanel.add(mediumButton);
		sizePanel.add(largeButton);
		ButtonGroup sizeGroup = new ButtonGroup();
		sizeGroup.add(smallButton);
		sizeGroup.add(mediumButton);
		sizeGroup.add(largeButton);
		mainPanel.add(sizePanel);

		JPanel crustPanel = new JPanel();
		crustPanel.setAlignmentX(JPanel.LEFT_ALIGNMENT);
		crustPanel.add(new JLabel("Crust Type:"));
		crustComboBox = new JComboBox<>(new String[] {"Thin", "Thick", "Deep Dish"});
		crustPanel.add(crustComboBox);
		mainPanel.add(crustPanel);

		JPanel toppingsPanel = new JPanel();
		toppingsPanel.setAlignmentX(JPanel.LEFT_ALIGNMENT);
		toppingsPanel.add(new JLabel("Toppings:"));
		toppingsList =
				new JList<>(
						new String[] {
							"Pepperoni",
							"Sausage",
							"Green Peppers",
							"Onions",
							"Tomatoes",
							"Anchovies",
							"Bacon",
							"Chicken",
							"Beef",
							"Olives",
							"Mushrooms"
						});
		toppingsList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
		toppingsList.setVisibleRowCount(5);
		JScrollPane toppingsScrollPane =
				new JScrollPane(
						toppingsList,
						ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS,
						ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
		toppingsPanel.add(toppingsScrollPane);
		mainPanel.add(toppingsPanel);

		JPanel extrasPanel = new JPanel();
		extrasPanel.setAlignmentX(JPanel.LEFT_ALIGNMENT);
		extrasPanel.add(new JLabel("Extras:"));
		breadSticksCheckBox = new JCheckBox("BreadSticks");
		saladCheckBox = new JCheckBox("Salad");
		sodaCheckBox = new JCheckBox("Soda");
		extrasPanel.add(breadSticksCheckBox);
		extrasPanel.add(saladCheckBox);
		extrasPanel.add(sodaCheckBox);
		mainPanel.add(extrasPanel);

		JPanel commentsPanel = new JPanel();
		commentsPanel.setAlignmentX(JPanel.LEFT_ALIGNMENT);
		commentsPanel.add(new JLabel("Order Comments:"));
		commentsTextArea = new JTextArea(5, 20);
		JScrollPane commentsScrollPane =
				new JScrollPane(
						commentsTextArea,
						ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS,
						ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
		commentsPanel.add(commentsScrollPane);
		mainPanel.add(commentsPanel);

		JPanel buttonsPanel = new JPanel();
		buttonsPanel.setAlignmentX(JPanel.LEFT_ALIGNMENT);
		placeOrderButton = new JButton("Place Order");
		resetValuesButton = new JButton("Reset Values");
		placeOrderButton.addActionListener(this);
		resetValuesButton.addActionListener(this);
		buttonsPanel.add(placeOrderButton);
		buttonsPanel.add(resetValuesButton);
		mainPanel.add(buttonsPanel);

		frame.pack();
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		Object source = e.getSource();

		if (source == placeOrderButton) {
			StringBuilder summary = new StringBuilder();

			summary.append("Customer Name:\n");
			summary.append(customerNameField.getText().trim()).append("\n\n");

			summary.append("Pizza Size:\n");
			summary.append(getSelectedSize()).append("\n\n");

			summary.append("Crust Type:\n");
			summary.append(String.valueOf(crustComboBox.getSelectedItem())).append("\n\n");

			summary.append("Toppings:\n");
			List<String> selectedToppings = toppingsList.getSelectedValuesList();
			if (selectedToppings.isEmpty()) {
				summary.append("(none)\n\n");
			} else {
				for (String topping : selectedToppings) {
					summary.append("- ").append(topping).append("\n");
				}
				summary.append("\n");
			}

			summary.append("Extras:\n");
			boolean anyExtra = false;
			if (breadSticksCheckBox.isSelected()) {
				summary.append("- BreadSticks\n");
				anyExtra = true;
			}
			if (saladCheckBox.isSelected()) {
				summary.append("- Salad\n");
				anyExtra = true;
			}
			if (sodaCheckBox.isSelected()) {
				summary.append("- Soda\n");
				anyExtra = true;
			}
			if (!anyExtra) {
				summary.append("(none)\n");
			}
			summary.append("\n");

			summary.append("Order Comments:\n");
			String comments = commentsTextArea.getText().trim();
			summary.append(comments.isEmpty() ? "(none)" : comments).append("\n");

			JOptionPane.showMessageDialog(
					frame, summary.toString(), "Order Details", JOptionPane.INFORMATION_MESSAGE);
			return;
		}

		if (source == resetValuesButton) {
			customerNameField.setText("");
			smallButton.setSelected(true);
			crustComboBox.setSelectedIndex(0);
			toppingsList.clearSelection();
			breadSticksCheckBox.setSelected(false);
			saladCheckBox.setSelected(false);
			sodaCheckBox.setSelected(false);
			commentsTextArea.setText("");
			customerNameField.requestFocusInWindow();
		}
	}

	private String getSelectedSize() {
		if (smallButton.isSelected()) {
			return "Small";
		}
		if (mediumButton.isSelected()) {
			return "Medium";
		}
		if (largeButton.isSelected()) {
			return "Large";
		}
		return "(none)";
	}
}
