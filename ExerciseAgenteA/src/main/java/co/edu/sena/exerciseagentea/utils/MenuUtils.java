package co.edu.sena.exerciseagentea.utils;

import co.edu.sena.exerciseagentea.controller.SessionController;
import co.edu.sena.exerciseagentea.view.JFrameFatteningLot;
import co.edu.sena.exerciseagentea.view.JFrameFatteningLot;
import co.edu.sena.exerciseagentea.view.JFrameLine;
import co.edu.sena.exerciseagentea.view.JFrameLine;
import co.edu.sena.exerciseagentea.view.JFrameLogin;
import co.edu.sena.exerciseagentea.view.JFrameLogin;
import co.edu.sena.exerciseagentea.view.JFrameLogin;
import co.edu.sena.exerciseagentea.view.JFrameShed;
import co.edu.sena.exerciseagentea.view.JFrameShed;
import co.edu.sena.exerciseagentea.view.JFrameUser;
import co.edu.sena.exerciseagentea.view.JFrameUser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

/**
 * Crea el menú de navegación que comparten todas las vistas (menos el login).
 * @author Nicolas Medina
 */
public class MenuUtils {

    public static JMenuBar createMenuBar(JFrame current) {
        JMenuBar menuBar = new JMenuBar();

        JMenu menuModules = new JMenu("Módulos");
        menuModules.add(createItem("Usuarios", current, JFrameUser.class));
        menuModules.add(createItem("Líneas", current, JFrameLine.class));
        menuModules.add(createItem("Galpones", current, JFrameShed.class));
        menuModules.add(createItem("Lotes de engorde", current, JFrameFatteningLot.class));

        JMenu menuSession = new JMenu("Sesión");
        JMenuItem itemLogout = new JMenuItem("Cerrar sesión");
        itemLogout.addActionListener(e -> {
            SessionController.close();
            new JFrameLogin().setVisible(true);
            current.dispose();
        });
        menuSession.add(itemLogout);

        menuBar.add(menuModules);
        menuBar.add(menuSession);
        return menuBar;
    }

    private static JMenuItem createItem(String text, JFrame current, Class<? extends JFrame> target) {
        JMenuItem item = new JMenuItem(text);
        // Deshabilita la opción de la vista en la que ya está el usuario
        item.setEnabled(!target.isInstance(current));
        item.addActionListener(e -> {
            try {
                JFrame frame = target.getDeclaredConstructor().newInstance();
                frame.setLocationRelativeTo(null);
                frame.setVisible(true);
                current.dispose();
            } catch (ReflectiveOperationException ex) {
                co.edu.sena.exerciseagentea.utils.MessageUtils.getInstance()
                        .showError("No se pudo abrir " + text + ": " + ex.getMessage());
            }
        });
        return item;
    }
}
