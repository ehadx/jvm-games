package io.hadx;

import java.awt.*;
import java.awt.geom.Rectangle2D;

public abstract class Entity {

   protected float x, y;
   protected float width, height;
   protected Rectangle2D.Float hitbox;
   protected int[][] levelData;

   public Entity(float x, float y, float width, float height) {
      this.x = x;
      this.y = y;
      this.width = width;
      this.height = height;
   }

   protected void initHitbox() {
      hitbox = new Rectangle2D.Float(x, y, width, height);
   }

   protected void renderHitbox(Graphics g) {
      g.setColor(Color.RED);
      g.drawRect((int) hitbox.x, (int) hitbox.y, (int) hitbox.width, (int) hitbox.height);
   }

   public Rectangle2D.Float getHitbox() {
      return hitbox;
   }

   public void setLevelData(int[][] levelData) {
      this.levelData = levelData;
   }

   public boolean canMoveHere(float x, float y) {
      if (!isSolid(x, y)) {
         if (!isSolid(x + hitbox.width, y + hitbox.height)) {
            if (!isSolid(x + hitbox.width, y)) {
               return !isSolid(x, y + hitbox.height);
            }
         }
      }
      return false;
   }

   protected boolean isSolid(float x, float y) {
      if (x < 0 || x >= PlatformerGame.GAME_WIDTH)
         return true;
      if (y < 0 || y >= PlatformerGame.GAME_HEIGHT)
         return true;

      float xIndex = x / PlatformerGame.TILES_SIZE;
      float yIndex = y / PlatformerGame.TILES_SIZE;

      int value = levelData[(int) yIndex][(int) xIndex];
      return value >= 48 || value < 0 || value != 11;
   }
}
