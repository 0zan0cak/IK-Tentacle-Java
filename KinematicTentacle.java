
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class KinematicTentacle extends JPanel implements MouseMotionListener, ActionListener {

    private Segment[] tentacle;
    private int numSegments = 20;
    private double segmentLength = 15;

    private double mouseX = 400;
    private double mouseY = 300;
    private Timer timer;

    private double targetX = 100;
    private double targetY = 100;
    private double targetVX = 4.5;
    private double targetVY = 3.2;

    public KinematicTentacle() {
        setBackground(new Color(30, 30, 30));
        addMouseMotionListener(this);

        tentacle = new Segment[numSegments];

        tentacle[0] = new Segment(400, 300, segmentLength, 0);

        for (int i = 1; i < numSegments; i++) {
            tentacle[i] = new Segment(tentacle[i - 1].a.x, tentacle[i - 1].a.y, segmentLength, 0);
        }

        timer = new Timer(16, this);
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        targetX += targetVX;
        targetY += targetVY;

        if (targetX <= 0 || targetX >= getWidth()) {
            targetVX *= -1;
        }
        if (targetY <= 0 || targetY >= getHeight()) {
            targetVY *= -1;
        }

        tentacle[0].follow(targetX, targetY);

        for (int i = 1; i < numSegments; i++) {
            tentacle[i].follow(tentacle[i - 1].a.x, tentacle[i - 1].a.y);
        }

        tentacle[numSegments - 1].a.x = 400;
        tentacle[numSegments - 1].a.y = 600;
        tentacle[numSegments - 1].calculateB();

        for (int i = numSegments - 2; i >= 0; i--) {
            tentacle[i].a.x = tentacle[i + 1].b.x;
            tentacle[i].a.y = tentacle[i + 1].b.y;
            tentacle[i].calculateB();
        }
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setStroke(new BasicStroke(5, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

        //Target (RED)
        g2d.setColor(Color.RED);
        g2d.fillOval((int) targetX - 10, (int) targetY - 10, 20, 20);

        //Tentacle (gradient)
        for (int i = 0; i < numSegments; i++) {

            g2d.setColor(new Color(255 - (i * 10), 100 + (i * 5), 150));
            Segment seg = tentacle[i];
            g2d.drawLine((int) seg.a.x, (int) seg.a.y, (int) seg.b.x, (int) seg.b.y);
        }
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        mouseX = e.getX();
        mouseY = e.getY();
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        mouseX = e.getX();
        mouseY = e.getY();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Inverse Kinematics - Robotic Tentacle");
        KinematicTentacle sim = new KinematicTentacle();
        frame.add(sim);
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
