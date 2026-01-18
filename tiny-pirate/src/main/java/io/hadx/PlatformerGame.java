package io.hadx;

import javax.imageio.ImageIO;
import javax.swing.*;

import java.awt.*;
import java.awt.event.WindowEvent;
import java.awt.event.WindowFocusListener;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

public class PlatformerGame implements Runnable {
   private final GamePanel gamePanel;
   private final LevelManager  levelManager;

   public final static int TILES_DEFAULT_SIZE = 32;
   public final static float SCALE = 1.6f;
   public final static int TILES_IN_WIDTH = 26;
   public final static int TILES_IN_HEIGHT = 14;
   public final static int TILES_SIZE = (int) (TILES_DEFAULT_SIZE * SCALE);
   public final static int GAME_WIDTH = TILES_SIZE * TILES_IN_WIDTH;
   public final static int GAME_HEIGHT = TILES_SIZE * TILES_IN_HEIGHT;

   public PlatformerGame() {
      Player player = new Player(200, 200, (int) (64 * SCALE), (int) (40 * SCALE));
      levelManager = new LevelManager();

      gamePanel = new GamePanel(player, levelManager);

      Dimension panelSize = new Dimension(GAME_WIDTH, GAME_HEIGHT);
      gamePanel.setMinimumSize(panelSize);
      gamePanel.setPreferredSize(panelSize);
      gamePanel.setMaximumSize(panelSize);

      var frame = new JFrame("Platformer");
      frame.add(gamePanel);
      frame.setDefaultCloseOperation(EXIT_ON_CLOSE);
      frame.setLocationRelativeTo(null);
      frame.pack();
      frame.setResizable(false);
      frame.setVisible(true);

      frame.addWindowFocusListener(new WindowFocusListener() {
         @Override
         public void windowGainedFocus(WindowEvent e) {
         }

         @Override
         public void windowLostFocus(WindowEvent e) {
            gamePanel.windowLostFocus();
         }
      });

      gamePanel.requestFocus();
      new Thread(this).start();
   }

   @Override
   public void run() {
      final int FPS_COUNT = 120;
      final int UPS_COUNT = 200;

      double timePerFrame = 1000_000_000.0 / FPS_COUNT;
      double timePerUpdate = 1000_000_000.0 / UPS_COUNT;

      int updates = 0;
      int frames = 0;

      double deltaUpdate = 0;
      double deltaFrame = 0;

      long previousTime = System.nanoTime();
      long lastCheck = 0;

      while (true) {
         long currentTime = System.nanoTime();
         deltaUpdate += (currentTime - previousTime) / timePerUpdate;
         deltaFrame += (currentTime - previousTime) / timePerFrame;
         previousTime = currentTime;

         if (deltaUpdate >= 1) {
            update();
            updates++;
            deltaUpdate--;
         }
         if (deltaFrame >= 1) {
            gamePanel.repaint();
            frames++;
            deltaFrame--;
         }

         if (System.currentTimeMillis() - lastCheck >= 1000) {
            lastCheck = System.currentTimeMillis();
            System.out.println("FPS: " + frames + " | UPS " + updates);
            frames = 0;
            updates = 0;
         }
      }
   }

   public void update() {
      gamePanel.updateGame();
      levelManager.update();
   }

   public static BufferedImage loadSpriteAtlas(String path) {
      try (InputStream is = PlatformerGame.class.getResourceAsStream(path)) {
         assert is != null;
         return ImageIO.read(is);
      }
      catch (IOException e) {
         throw new RuntimeException(e);
      }
   }

   public static int[][] getLevelData() {
      int[][] levelData = new int[TILES_IN_HEIGHT][TILES_IN_WIDTH];
      BufferedImage levelOneData = loadSpriteAtlas("/level_one_data.png");
      for  (int y = 0; y < TILES_IN_HEIGHT; y++) {
         for(int x = 0; x < TILES_IN_WIDTH; x++) {
            var color = new Color(levelOneData.getRGB(x, y));
            int value =  color.getRed();
            if (value >= 48) {
               value = 0;
            }
            levelData[y][x] = value;
         }
      }
      return levelData;
   }

   static void main() {
      SwingUtilities.invokeLater(PlatformerGame::new);
   }
}
