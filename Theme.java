import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.border.Border;

/**
 * Theme.java
 * A central class to hold all styling constants (colors, fonts, borders)
 * for the entire application. This makes it easy to change the look
 * and feel in one place.
 */
public class Theme {

    // 🎨 --- COLORS --- 🎨
    // We use common hex codes.
    
    // Backgrounds
    public static final Color COLOR_BACKGROUND = new Color(0xF5F5F5); // Very light gray
    public static final Color COLOR_CARD_BACKGROUND = Color.WHITE;

    // Text
    public static final Color COLOR_TEXT_PRIMARY = new Color(0x212121);   // Near black
    public static final Color COLOR_TEXT_SECONDARY = new Color(0x757575); // Gray for hints

    // Primary Action (Buttons)
    public static final Color COLOR_PRIMARY = new Color(0x3F51B5);      // Indigo
    public static final Color COLOR_PRIMARY_TEXT = Color.WHITE;

    // Accents & Status
    public static final Color COLOR_ACCENT = new Color(0xFFC107);      // Amber
    // **TYPO FIX:** Removed extra dot after 'static'
    public static final Color COLOR_SUCCESS = new Color(0x4CAF50);    // Green
    public static final Color COLOR_ERROR = new Color(0xF44336);      // Red
    public static final Color COLOR_BORDER = new Color(0xE0E0E0);      // Light gray for borders

    
    // 📖 --- FONTS --- 📖
    // We use standard "logical" fonts that work on all systems (Mac, Windows, Linux)
    // "SansSerif" maps to Arial, Helvetica, etc.
    
    public static final Font FONT_HEADER = new Font("SansSerif", Font.BOLD, 24);
    public static final Font FONT_SUBHEADER = new Font("SansSerif", Font.BOLD, 18);
    public static final Font FONT_BODY = new Font("SansSerif", Font.PLAIN, 14);
    public static final Font FONT_BUTTON = new Font("SansSerif", Font.BOLD, 14);
    public static final Font FONT_LABEL = new Font("SansSerif", Font.BOLD, 12); // For text fields

    
    // 🖼️ --- BORDERS & PADDING --- 🖼️
    
    // Creates empty space (padding) around a panel
    public static final Border PADDING_PANEL = BorderFactory.createEmptyBorder(20, 20, 20, 20);
    
    // A standard line border for text fields or cards
    public static final Border BORDER_FIELD = BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(COLOR_BORDER, 1),
        BorderFactory.createEmptyBorder(8, 8, 8, 8) // Inner padding
    );
}