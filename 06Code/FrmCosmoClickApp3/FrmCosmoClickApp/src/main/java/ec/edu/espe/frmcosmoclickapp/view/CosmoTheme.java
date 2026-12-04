package ec.edu.espe.frmcosmoclickapp.view;

import com.formdev.flatlaf.FlatLaf;
import com.formdev.flatlaf.FlatLightLaf;
import java.awt.AWTEvent;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.HierarchyEvent;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.Toolkit;
import java.util.HashMap;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JMenuBar;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.plaf.ColorUIResource;
import javax.swing.plaf.FontUIResource;

/**
 * Tema visual de CosmoClick (FlatLaf): plano, minimalista y sin negro.
 * Se instala una sola vez, antes de crear cualquier ventana.
 *
 * @author Code Crafters, @ESPE
 */
public final class CosmoTheme {

    public static final Color ROSE = new ColorUIResource(0xFBE8E7);
    public static final Color BROWN = new ColorUIResource(0x3E2723);
    public static final Color WHITE = new ColorUIResource(0xFFFFFF);
    public static final Color GOLD = new ColorUIResource(0xC5A059);
    private static final Color BROWN_HOVER = new ColorUIResource(0x5D4037);

    private static final int ARC = 8;
    private static final Color PLAIN_BROWN = new Color(0x3E2723);
    private static final Color PLAIN_WHITE = new Color(0xFFFFFF);

    private CosmoTheme() {
    }

    public static void install() {
        Map<String, String> extra = new HashMap<>();
        extra.put("@background", "#FBE8E7");
        extra.put("@foreground", "#3E2723");
        extra.put("@componentBackground", "#FFFFFF");
        extra.put("@accentColor", "#C5A059");
        extra.put("@selectionBackground", "#C5A059");
        extra.put("@selectionForeground", "#3E2723");
        FlatLaf.setGlobalExtraDefaults(extra);

        FlatLightLaf.setup();

        JFrame.setDefaultLookAndFeelDecorated(true);
        JDialog.setDefaultLookAndFeelDecorated(true);

        Font base = new Font("Arial", Font.PLAIN, 13);
        Font bold = base.deriveFont(Font.BOLD);
        UIManager.put("defaultFont", new FontUIResource(base));
        for (String key : new String[]{"Label.font", "Button.font", "ToggleButton.font",
            "TableHeader.font", "TitledBorder.font", "TabbedPane.font"}) {
            UIManager.put(key, new FontUIResource(bold));
        }
        Font menuFont = base.deriveFont(Font.BOLD, 14f);
        for (String key : new String[]{"MenuBar.font", "Menu.font", "MenuItem.font"}) {
            UIManager.put(key, new FontUIResource(menuFont));
        }

        UIManager.put("Component.arc", ARC);
        UIManager.put("Button.arc", ARC);
        UIManager.put("TextComponent.arc", ARC);
        UIManager.put("CheckBox.arc", 4);
        UIManager.put("ProgressBar.arc", ARC);
        UIManager.put("Component.focusWidth", 0);
        UIManager.put("Component.borderWidth", 1);
        UIManager.put("Component.borderColor", GOLD);
        UIManager.put("Component.disabledBorderColor", GOLD);
        UIManager.put("Component.focusedBorderColor", BROWN);
        UIManager.put("Component.focusColor", GOLD);
        UIManager.put("Component.hoverBorderColor", BROWN);
        UIManager.put("Separator.foreground", GOLD);

        for (String key : new String[]{"Panel.background", "OptionPane.background",
            "TabbedPane.background", "TabbedPane.contentAreaColor", "ScrollPane.background",
            "Viewport.background", "RootPane.background", "CheckBox.background",
            "RadioButton.background", "ToggleButton.toolbar.selectedBackground"}) {
            UIManager.put(key, ROSE);
        }
        for (String key : new String[]{"Label.foreground", "OptionPane.messageForeground",
            "TitledBorder.titleColor", "CheckBox.foreground", "RadioButton.foreground",
            "TabbedPane.foreground", "TabbedPane.selectedForeground"}) {
            UIManager.put(key, BROWN);
        }
        UIManager.put("Label.disabledForeground", GOLD);

        for (String p : new String[]{"Button", "Button.default"}) {
            UIManager.put(p + ".background", BROWN);
            UIManager.put(p + ".foreground", WHITE);
            UIManager.put(p + ".borderColor", GOLD);
            UIManager.put(p + ".focusedBorderColor", GOLD);
            UIManager.put(p + ".hoverBackground", BROWN_HOVER);
            UIManager.put(p + ".pressedBackground", BROWN_HOVER);
            UIManager.put(p + ".hoverBorderColor", GOLD);
        }
        UIManager.put("Button.default.focusColor", GOLD);
        UIManager.put("Button.focusedBackground", BROWN);
        UIManager.put("Button.default.focusedBackground", BROWN);
        UIManager.put("Button.default.hoverForeground", WHITE);
        UIManager.put("Button.hoverForeground", WHITE);
        UIManager.put("Button.default.foreground", WHITE);
        UIManager.put("Button.disabledBackground", ROSE);
        UIManager.put("Button.disabledText", GOLD);
        UIManager.put("Button.disabledBorderColor", GOLD);
        UIManager.put("Button.shadowWidth", 0);
        UIManager.put("Button.innerFocusWidth", 0);
        UIManager.put("ToggleButton.background", BROWN);
        UIManager.put("ToggleButton.foreground", WHITE);
        UIManager.put("ToggleButton.selectedBackground", GOLD);
        UIManager.put("ToggleButton.selectedForeground", BROWN);

        for (String c : new String[]{"TextField", "PasswordField", "FormattedTextField",
            "TextArea", "TextPane", "EditorPane", "Spinner", "ComboBox"}) {
            UIManager.put(c + ".background", WHITE);
            UIManager.put(c + ".foreground", BROWN);
            UIManager.put(c + ".caretForeground", BROWN);
            UIManager.put(c + ".selectionBackground", GOLD);
            UIManager.put(c + ".selectionForeground", BROWN);
            UIManager.put(c + ".inactiveBackground", WHITE);
            UIManager.put(c + ".inactiveForeground", BROWN);
            UIManager.put(c + ".disabledBackground", ROSE);
            UIManager.put(c + ".disabledForeground", GOLD);
            UIManager.put(c + ".placeholderForeground", GOLD);
        }
        UIManager.put("ComboBox.buttonBackground", WHITE);
        UIManager.put("ComboBox.buttonEditableBackground", WHITE);
        UIManager.put("ComboBox.buttonArrowColor", BROWN);
        UIManager.put("ComboBox.buttonSeparatorColor", GOLD);
        UIManager.put("ComboBox.popupBackground", WHITE);
        UIManager.put("Spinner.buttonBackground", WHITE);
        UIManager.put("Spinner.buttonArrowColor", BROWN);
        UIManager.put("Spinner.buttonSeparatorColor", GOLD);

        UIManager.put("List.background", WHITE);
        UIManager.put("List.foreground", BROWN);
        UIManager.put("List.selectionBackground", GOLD);
        UIManager.put("List.selectionForeground", BROWN);

        UIManager.put("Table.background", WHITE);
        UIManager.put("Table.foreground", BROWN);
        UIManager.put("Table.gridColor", GOLD);
        UIManager.put("Table.showHorizontalLines", true);
        UIManager.put("Table.showVerticalLines", false);
        UIManager.put("Table.selectionBackground", GOLD);
        UIManager.put("Table.selectionForeground", BROWN);
        UIManager.put("Table.selectionInactiveBackground", GOLD);
        UIManager.put("Table.selectionInactiveForeground", BROWN);
        UIManager.put("Table.alternateRowColor", WHITE);
        UIManager.put("TableHeader.background", BROWN);
        UIManager.put("TableHeader.foreground", WHITE);
        UIManager.put("TableHeader.separatorColor", GOLD);
        UIManager.put("TableHeader.bottomSeparatorColor", GOLD);
        UIManager.put("TableHeader.hoverBackground", BROWN_HOVER);
        UIManager.put("TableHeader.pressedBackground", BROWN_HOVER);

        UIManager.put("ScrollBar.track", ROSE);
        UIManager.put("ScrollBar.thumb", GOLD);
        UIManager.put("ScrollBar.hoverThumbColor", BROWN);
        UIManager.put("ScrollBar.pressedThumbColor", BROWN);
        UIManager.put("ScrollBar.thumbArc", 999);
        UIManager.put("ScrollBar.width", 10);

        for (String p : new String[]{"CheckBox.icon", "RadioButton.icon"}) {
            UIManager.put(p + ".background", WHITE);
            UIManager.put(p + ".borderColor", GOLD);
            UIManager.put(p + ".selectedBackground", BROWN);
            UIManager.put(p + ".selectedBorderColor", GOLD);
            UIManager.put(p + ".checkmarkColor", WHITE);
            UIManager.put(p + ".focusedBorderColor", BROWN);
            UIManager.put(p + ".hoverBorderColor", BROWN);
        }

        UIManager.put("TabbedPane.underlineColor", GOLD);
        UIManager.put("TabbedPane.inactiveUnderlineColor", GOLD);
        UIManager.put("TabbedPane.hoverColor", WHITE);
        UIManager.put("TabbedPane.selectedBackground", WHITE);

        UIManager.put("ProgressBar.background", WHITE);
        UIManager.put("ProgressBar.foreground", BROWN);
        UIManager.put("ProgressBar.selectionBackground", BROWN);
        UIManager.put("ProgressBar.selectionForeground", WHITE);

        UIManager.put("MenuBar.background", BROWN);
        UIManager.put("MenuBar.foreground", WHITE);
        UIManager.put("MenuBar.borderColor", GOLD);
        UIManager.put("MenuBar.hoverBackground", BROWN);
        UIManager.put("MenuBar.hoverForeground", ROSE);
        UIManager.put("MenuBar.selectionBackground", BROWN);
        UIManager.put("MenuBar.selectionForeground", ROSE);
        UIManager.put("MenuBar.underlineSelectionBackground", GOLD);
        UIManager.put("MenuBar.underlineSelectionColor", GOLD);

        UIManager.put("PopupMenu.background", WHITE);
        UIManager.put("PopupMenu.foreground", BROWN);
        UIManager.put("PopupMenu.borderColor", GOLD);
        UIManager.put("PopupMenu.borderCornerRadius", ARC);
        UIManager.put("PopupMenu.roundedBorder", true);
        UIManager.put("PopupMenu.separatorColor", GOLD);
        for (String c : new String[]{"Menu", "MenuItem", "CheckBoxMenuItem", "RadioButtonMenuItem"}) {
            UIManager.put(c + ".background", WHITE);
            UIManager.put(c + ".foreground", BROWN);
            UIManager.put(c + ".selectionBackground", ROSE);
            UIManager.put(c + ".selectionForeground", BROWN);
            UIManager.put(c + ".acceleratorForeground", BROWN);
            UIManager.put(c + ".acceleratorSelectionForeground", BROWN);
            UIManager.put(c + ".disabledForeground", GOLD);
        }

        UIManager.put("ToolTip.background", WHITE);
        UIManager.put("ToolTip.foreground", BROWN);
        UIManager.put("ToolTip.border", BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GOLD),
                BorderFactory.createEmptyBorder(3, 6, 3, 6)));

        UIManager.put("TitlePane.menuBarEmbedded", false);
        UIManager.put("TitlePane.unifiedBackground", false);
        UIManager.put("TitlePane.background", BROWN);
        UIManager.put("TitlePane.foreground", WHITE);
        UIManager.put("TitlePane.inactiveBackground", BROWN);
        UIManager.put("TitlePane.inactiveForeground", GOLD);
        UIManager.put("TitlePane.buttonHoverBackground", BROWN_HOVER);
        UIManager.put("TitlePane.buttonPressedBackground", BROWN_HOVER);
        UIManager.put("TitlePane.closeHoverBackground", GOLD);
        UIManager.put("TitlePane.closePressedBackground", GOLD);
        UIManager.put("RootPane.borderColor", GOLD);
        UIManager.put("InternalFrame.activeBorderColor", GOLD);
        UIManager.put("InternalFrame.inactiveBorderColor", GOLD);

        installColorGuard();
    }

    private static void installColorGuard() {
        Toolkit.getDefaultToolkit().addAWTEventListener(event -> {
            if (!(event instanceof HierarchyEvent he)
                    || (he.getChangeFlags() & HierarchyEvent.SHOWING_CHANGED) == 0) {
                return;
            }
            Component c = he.getComponent();
            if (c instanceof JMenuBar bar) {
                bar.setOpaque(true);
                bar.setBackground(PLAIN_BROWN);
                bar.setForeground(PLAIN_WHITE);
                for (int i = 0; i < bar.getMenuCount(); i++) {
                    if (bar.getMenu(i) != null) {
                        bar.getMenu(i).setForeground(PLAIN_WHITE);
                    }
                }
            } else if (c instanceof JButton b && b.getClass() == JButton.class && b.isEnabled()) {
                b.setBackground(PLAIN_BROWN);
                b.setForeground(PLAIN_WHITE);
            }
        }, AWTEvent.HIERARCHY_EVENT_MASK);
    }

    public static void addDividers(JFrame frame, Component... pairs) {
        JPanel glass = new JPanel(null) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(GOLD);
                for (int i = 0; i + 1 < pairs.length; i += 2) {
                    Component above = pairs[i];
                    Component below = pairs[i + 1];
                    Point bottom = SwingUtilities.convertPoint(above, above.getWidth() / 2, above.getHeight(), this);
                    Point top = SwingUtilities.convertPoint(below, 0, 0, this);
                    int y = (bottom.y + top.y) / 2;
                    int cx = bottom.x;
                    int dot = 7;
                    int gap = 8;
                    int len = 52;
                    g2.fillOval(cx - dot / 2, y - dot / 2, dot, dot);
                    g2.drawLine(cx - dot / 2 - gap - len, y, cx - dot / 2 - gap, y);
                    g2.drawLine(cx + dot / 2 + gap, y, cx + dot / 2 + gap + len, y);
                }
                g2.dispose();
            }

            @Override
            public boolean contains(int x, int y) {
                return false;
            }
        };
        glass.setOpaque(false);
        frame.setGlassPane(glass);
        glass.setVisible(true);
    }
}
