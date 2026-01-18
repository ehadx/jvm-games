package io.hadx;

import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.event.*;

public class GamePanel extends JPanel implements KeyListener, MouseListener, MouseMotionListener {
   private final Player player;
   private final LevelManager levelManager;

   public GamePanel(Player player,  LevelManager levelManager) {
      this.player = player;
      this.levelManager = levelManager;
      this.player.setLevelData(levelManager.getLevelData());

      addKeyListener(this);
      addMouseListener(this);
      addMouseMotionListener(this);
   }

   public void updateGame() {
      player.update();
   }

   public void windowLostFocus() {
      player.setRight(false);
      player.setLeft(false);
      player.setDown(false);
      player.setUp(false);
   }

   @Override
   protected void paintComponent(Graphics g) {
      super.paintComponent(g);
      levelManager.render(g);
      player.render(g);
   }

   @Override
   public void keyTyped(KeyEvent e) {
   }

   @Override
   public void keyPressed(KeyEvent e) {
      switch (e.getKeyCode()) {
         case KeyEvent.VK_W:
         case KeyEvent.VK_UP:
            player.setUp(true);
            break;
         case KeyEvent.VK_A:
         case KeyEvent.VK_LEFT:
            player.setLeft(true);
            break;
         case KeyEvent.VK_S:
         case KeyEvent.VK_DOWN:
            player.setDown(true);
            break;
         case KeyEvent.VK_D:
         case KeyEvent.VK_RIGHT:
            player.setRight(true);
            break;
      }
   }

   @Override
   public void keyReleased(KeyEvent e) {
      switch (e.getKeyCode()) {
         case KeyEvent.VK_W:
         case KeyEvent.VK_UP:
            player.setUp(false);
            break;
         case KeyEvent.VK_A:
         case KeyEvent.VK_LEFT:
            player.setLeft(false);
            break;
         case KeyEvent.VK_S:
         case KeyEvent.VK_DOWN:
            player.setDown(false);
            break;
         case KeyEvent.VK_D:
         case KeyEvent.VK_RIGHT:
            player.setRight(false);
            break;
      }
   }

   @Override
   public void mouseClicked(MouseEvent e) {
      if (e.getButton() == MouseEvent.BUTTON1) {
         player.setAttacking(true);
      }
   }

   @Override
   public void mousePressed(MouseEvent e) {
   }

   @Override
   public void mouseReleased(MouseEvent e) {
      if (e.getButton() == MouseEvent.BUTTON1) {
         player.setAttacking(false);
      }
   }

   @Override
   public void mouseEntered(MouseEvent e) {
   }

   @Override
   public void mouseExited(MouseEvent e) {
   }

   @Override
   public void mouseDragged(MouseEvent e) {
   }

   @Override
   public void mouseMoved(MouseEvent e) {
   }
}