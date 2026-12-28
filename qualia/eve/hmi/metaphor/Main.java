package eve.hmi.metaphor;

/*
 * @author Devin Rogers
 *
 * This desktop dashboard is designed for previewing Qualia content.
 * At its core, it's a JFrame.
 *
 */

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.SwingUtilities;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import java.nio.ByteBuffer;


public class Main {
  static double mphValue;
  static double minAngle;
  static double maxAngle;
  static double minValue;
  static double maxValue;
  static double value;
  static double fillValue;
  static GaugePanel gaugePanel;

  private DatagramSocket socket;
  private byte[] buf = new byte[256];

  public static void main(String[] args) throws IOException {
    SwingUtilities.invokeLater(new Runnable() {
      @Override
      public void run() {
          createAndShowGUI();
       new Thread(() -> {
           try {
           setupEnvironment();
        } catch (Exception e) {
            e.printStackTrace();
        }
        }).start();
    }
  });
}

  private static void setupEnvironment() throws IOException {
      boolean running = true;
      DatagramSocket socket = new DatagramSocket(5090);
      byte[] rx_msg = new byte[65535];
      DatagramPacket receive = null;

      while (running) {
          System.out.println("hey python");
          receive = new DatagramPacket(rx_msg, rx_msg.length);
          socket.receive(receive);
          System.out.println("Python: " + data(rx_msg));
          String str_msg = new String(
              receive.getData(),
              receive.getOffset(),
              receive.getLength(),
              java.nio.charset.StandardCharsets.UTF_8).trim();
          if (str_msg.contains("mph")) {
            str_msg = str_msg.replace(" mph", "");
            mphValue = Double.parseDouble(str_msg);
            System.out.println("parsed double is " + mphValue);
            System.out.println("mph value is " + mphValue);
            gaugePanel.setSpeed(mphValue);
          }
          else if (str_msg.contains("rpm")) {
            str_msg = str_msg.toLowerCase().replace(" rpm", "");
            value = Integer.parseInt(str_msg);
            value = new Double(value);
            System.out.println("parsed int is " + value);
            System.out.println("parsed double is " + value);
            gaugePanel.setValue(value / 8000);
          }
          else {
            // unrecognized command should be logged for review.
          }

          if (data(rx_msg).toString().equals("bye")) {
              System.out.println("bye!");
              break;
      }
      rx_msg = new byte[65535];
    }


    }



    public static StringBuilder data(byte[] a) {
        if (a == null) {
            return null;
        }
        StringBuilder ret = new StringBuilder();
        int i = 0;
        while (a[i] != 0) {
            ret.append((char) a[i]);
            i++;
        }
        return ret;
    }




  private static void createAndShowGUI() {
    JFrame f = new JFrame();
    f.addKeyListener(new MyListener());
    f.setFocusable(true);

    f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    f.getContentPane().setLayout(new BorderLayout());
    gaugePanel = new GaugePanel();
    gaugePanel.setFocusable(true);
    gaugePanel.addKeyListener(new MyListener());
    f.getRootPane().addKeyListener(new MyListener());
    f.getContentPane().add(gaugePanel, BorderLayout.CENTER);

    JPanel topBar = new JPanel();


    topBar.setLayout(new GridLayout(1, 5, 10, 10));
    Sacramento sacramento = new Sacramento(100, 100, 1);
    HMIFillBar fillBar = new HMIFillBar();
    HMILiveGraph graph = new HMILiveGraph();
    BladeStack blades = new BladeStack();
    topBar.add(blades);
    topBar.add(sacramento);
    topBar.add(fillBar);
    topBar.add(graph);
    sacramento.start();
    f.add(topBar, BorderLayout.NORTH);

    JPanel controlPanel = createControlPanel(gaugePanel, fillBar);
    f.getContentPane().add(controlPanel, BorderLayout.EAST);
    //f.setUndecorated(true);
    //f.setExtendedState(JFrame.MAXIMIZED_BOTH);
    ////////////////////////////////////////////

    JLabel gauge = new JLabel();
    JLabel settings = new JLabel();
    JLabel power = new JLabel();
    JLabel maintenance = new JLabel();
    JLabel map = new JLabel();
    JLabel vehicle = new JLabel();
    JLabel phone = new JLabel();
    JLabel music = new JLabel();



    gauge.setIcon(new ImageIcon("eve/hmi/metaphor/resources/img/phosphor/40/gauge.png"));
    settings.setIcon(new ImageIcon("eve/hmi/metaphor/resources/img/phosphor/40/settings.png"));
    power.setIcon(new ImageIcon("eve/hmi/metaphor/resources/img/phosphor/40/power.png"));
    maintenance.setIcon(new ImageIcon("eve/hmi/metaphor/resources/img/phosphor/40/maintenance.png"));
    map.setIcon(new ImageIcon("eve/hmi/metaphor/resources/img/phosphor/40/map.png"));
    vehicle.setIcon(new ImageIcon("eve/hmi/metaphor/resources/img/phosphor/40/vehicle.png"));
    phone.setIcon(new ImageIcon("eve/hmi/metaphor/resources/img/phosphor/40/phone.png"));
    music.setIcon(new ImageIcon("eve/hmi/metaphor/resources/img/phosphor/40/music.png"));

    JPanel menuBar = new JPanel(new GridLayout(1, 8, 8, 0));
    menuBar.setBackground(new Color(8, 15, 18));

    JLabel[] menuItems = {
        gauge, settings, power, maintenance,
        map, vehicle, phone, music
    };

    for (JLabel item : menuItems) {
        item.setHorizontalAlignment(JLabel.CENTER);
        menuBar.add(item);
    }

    menuBar.setPreferredSize(new java.awt.Dimension(0, 64));
    f.getContentPane().add(menuBar, BorderLayout.SOUTH);




    f.setSize(600, 800);
    // f.pack();
    f.setLocationRelativeTo(null);
    f.setVisible(true);

  }



  static JPanel createControlPanel(final GaugePanel gaugePanel, final HMIFillBar fillBar) {
    final JSlider mphSlider = new JSlider(0, 160, 0);
    final JSlider valueSlider = new JSlider(0, 100, 0);
    final JSlider fillSlider = new JSlider(0, 100, 0);
    fillValue = fillSlider.getValue();
    mphValue = mphValue;
    minAngle = 0 / 100.0 * Math.PI * 2;
    maxAngle = 0 / 100.0 * Math.PI * 2;
    minValue = 0 / 100.0;
    maxValue = 100 / 100.0;
    //value = valueSlider.getValue() / 100.0;
    value = value;

    JPanel controlPanel = new JPanel(new GridLayout(0, 2));
    controlPanel.add(new JLabel("MPH"));
    controlPanel.add(mphSlider);
    controlPanel.add(new JLabel("value"));
    controlPanel.add(valueSlider);
    controlPanel.add(new JLabel("Fill Value"));
    controlPanel.add(fillSlider);

    ChangeListener changeListener = new ChangeListener() {
      @Override
      public void stateChanged(ChangeEvent e) {
        mphValue = mphValue;
        minAngle = 0 / 100.0 * Math.PI * 2;
        maxAngle = 0 / 100.0 * Math.PI * 2;
        minValue = 0 / 100.0;
        maxValue = 100 / 100.0;
        //value = valueSlider.getValue() / 100.0;
        value = value;
        fillValue = fillSlider.getValue();


        gaugePanel.setSpeed(mphValue);

        gaugePanel.setAngles(minAngle, maxAngle);
        gaugePanel.setRange(minValue, maxValue);
        gaugePanel.setValue(value);
        fillBar.setValue(fillValue);
      }
    };
    mphSlider.addChangeListener(changeListener);
    valueSlider.addChangeListener(changeListener);
    fillSlider.addChangeListener(changeListener);
    mphSlider.setValue(0);
    valueSlider.setValue(0);
    gaugePanel.setSpeed(mphValue);
    gaugePanel.setAngles(minAngle, maxAngle);
    gaugePanel.setRange(minValue, maxValue);
    gaugePanel.setValue(value);
    return controlPanel;
  }

}

class MyListener implements KeyListener {

  @Override
  public void keyTyped(KeyEvent e) {

      if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
          System.out.println("Right key typed");
      }
      if (e.getKeyCode() == KeyEvent.VK_LEFT) {
          System.out.println("Left key typed");
      }

  }

  @Override
  public void keyPressed(KeyEvent e) {

      if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
          System.exit(0);
      }
      if (e.getKeyCode() == KeyEvent.VK_LEFT) {
          System.out.println("Left key pressed");
      }

  }

  @Override
  public void keyReleased(KeyEvent e) {
      if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
          System.out.println("Right key Released");
      }
      if (e.getKeyCode() == KeyEvent.VK_LEFT) {
          System.out.println("Left key Released");
      }
  }
}