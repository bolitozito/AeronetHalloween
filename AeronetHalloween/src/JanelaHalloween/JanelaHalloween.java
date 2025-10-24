
package JanelaHalloween;

import javax.sound.sampled.*;
import javax.swing.ImageIcon;
import java.io.File;
import java.io.IOException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class JanelaHalloween extends javax.swing.JFrame {
    public class SomHalloween {
        public static void tocarSom(String caminho) {
            try {
                File arquivoAudio = new File(caminho);
                AudioInputStream audioStream = AudioSystem.getAudioInputStream(arquivoAudio);
                Clip clip = AudioSystem.getClip();
                clip.open(audioStream);
                clip.start();
            } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
               
            }
        }
    }
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(JanelaHalloween.class.getName());

    public JanelaHalloween() {
        initComponents();
        ImageIcon icon = new ImageIcon("C:\\Users\\Amendoim\\Downloads\\vecteezy_simplicity-halloween-ghost-freehand-drawing-flat-design_11793528.png");
    setIconImage(icon.getImage());
    getContentPane().setComponentZOrder(Gif, 0);
    Gif.setVisible(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        TTL = new javax.swing.JLabel();
        BTN = new javax.swing.JButton();
        Teias = new javax.swing.JLabel();
        Gif = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        TTL.setFont(new java.awt.Font("Serif", 0, 34)); // NOI18N
        TTL.setForeground(new java.awt.Color(102, 0, 153));
        TTL.setText("Clique No Botão abaixo!");
        getContentPane().add(TTL);
        TTL.setBounds(90, 130, 355, 47);

        BTN.setFont(new java.awt.Font("Segoe UI Black", 0, 24)); // NOI18N
        BTN.setText("Botão Especial...");
        BTN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNActionPerformed(evt);
            }
        });
        getContentPane().add(BTN);
        BTN.setBounds(140, 250, 230, 40);

        Teias.setIcon(new javax.swing.ImageIcon("C:\\Users\\Amendoim\\Downloads\\Teias.png")); // NOI18N
        Teias.setText("jLabel1");
        getContentPane().add(Teias);
        Teias.setBounds(0, 0, 500, 440);

        Gif.setIcon(new javax.swing.ImageIcon("C:\\Users\\Amendoim\\Downloads\\VDFantasma.gif")); // NOI18N
        Gif.setText("jLabel1");
        getContentPane().add(Gif);
        Gif.setBounds(80, 50, 350, 340);

        setSize(new java.awt.Dimension(516, 451));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void BTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNActionPerformed

        SomHalloween.tocarSom("C:\\Users\\Amendoim\\Downloads\\MSCFantasma.wav");
if (Gif.isVisible()) {
        Gif.setVisible(false);
    }
   
    Gif.setVisible(true);
    javax.swing.Timer timer = new javax.swing.Timer(8000, new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            Gif.setVisible(false);
        }
    });
    timer.setRepeats(false);
    timer.start();
    }//GEN-LAST:event_BTNActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new JanelaHalloween().setVisible(true));
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BTN;
    private javax.swing.JLabel Gif;
    private javax.swing.JLabel TTL;
    private javax.swing.JLabel Teias;
    // End of variables declaration//GEN-END:variables
}
