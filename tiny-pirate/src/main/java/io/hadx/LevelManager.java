package io.hadx;

import java.awt.*;
import java.awt.image.BufferedImage;

public class LevelManager {
   private final BufferedImage[] levelSprite;
   private final Level levelOne = new Level(PlatformerGame.getLevelData());

   public LevelManager() {
      var sprite = PlatformerGame.loadSpriteAtlas("/outside_sprites.png");
      levelSprite = new BufferedImage[48];
      for (int i = 0; i < 4; i++) {
         for (int j = 0; j < 12; j++) {
            int index = i * 12 + j;
            levelSprite[index] = sprite.getSubimage(j * 32, i * 32, 32, 32);
         }
      }
   }

   public void render(Graphics g) {
      for (int y = 0; y < PlatformerGame.TILES_IN_HEIGHT; y++) {
         for (int x = 0; x < PlatformerGame.TILES_IN_WIDTH; x++) {
            int index = levelOne.getSpriteIndex(x, y);
            g.drawImage(
               levelSprite[index],
               x * PlatformerGame.TILES_SIZE,
               y * PlatformerGame.TILES_SIZE,
               PlatformerGame.TILES_SIZE,
               PlatformerGame.TILES_SIZE,
               null
            );
         }
      }
   }

   public void update() {
   }

   public Level getLevelOne() {
      return levelOne;
   }

   public int[][] getLevelData() {
      return levelOne.getLevelData();
   }
}
