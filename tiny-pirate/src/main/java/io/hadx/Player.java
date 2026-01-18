package io.hadx;

import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;

public class Player extends Entity {

   private BufferedImage[][] animations;
   private int animationTick;
   private int animationIndex;
   private PlayerAction currentPlayerAction = PlayerAction.IDLE;
   private boolean isUp = false;
   private boolean isDown = false;
   private boolean isLeft = false;
   private boolean isRight = false;
   private boolean isJumping = false;
   private boolean isAttacking = false;

   private float airSpeed = 0.f;
   private float gravity = 0.04f * PlatformerGame.SCALE;
   private float jumpSpeed = -2.25f * PlatformerGame.SCALE;
   private float fallSpeedAfterCollision = 0.5f * PlatformerGame.SCALE;
   private boolean inAir = false;

   public Player(float x, float y, float width, float height) {
      super(x, y, width, height);
      loadSprites();
      initHitbox();
   }

   private void loadSprites() {
      BufferedImage playerSprite = PlatformerGame.loadSpriteAtlas("/player_sprites.png");
      animations = new BufferedImage[9][6];

      for (int i = 0; i < animations.length; i++) {
         for (int j = 0; j < animations[i].length; j++) {
            var subImage = playerSprite.getSubimage(j * 64, i * 40, 64, 40);
            if (subImage == null) continue;
            animations[i][j] = playerSprite.getSubimage(j * 64, i * 40, 64, 40);
         }
      }
   }

   public void updatePosition() {
      int playerSpeed = 1;
      PlayerAction nextAction = PlayerAction.IDLE;

      float xSpeed = 0, ySpeed = 0;

      if (isLeft && !isRight) {
         xSpeed = -playerSpeed;
         nextAction = PlayerAction.RUNNING;
      }
      if (isRight && !isLeft) {
         xSpeed = playerSpeed;
         nextAction = PlayerAction.RUNNING;
      }
      if (isDown && !isUp) {
         ySpeed = playerSpeed;
         nextAction = PlayerAction.RUNNING;
      }
      if (isUp && !isDown) {
         ySpeed = -playerSpeed;
         nextAction = PlayerAction.JUMP;
      }

      if (isAttacking) {
         nextAction = PlayerAction.ATTACK;
      }

      if (canMoveHere(hitbox.x + xSpeed, hitbox.y + ySpeed)) {
         hitbox.x += xSpeed;
         hitbox.y += ySpeed;

         if (currentPlayerAction != nextAction) {
            animationIndex = 0;
            animationTick = 0;
         }
         currentPlayerAction = nextAction;
      }
      else {
         currentPlayerAction = PlayerAction.IDLE;
      }
   }

   private void updateAnimationTick() {
      int animationSpeed = 15;

      animationTick++;
      if (animationTick >= animationSpeed) {
         animationTick = 0;
         animationIndex += 1;
         if (animationIndex >= currentPlayerAction.getSpriteCount()) {
            animationIndex = 0;
            isAttacking = false;
         }
      }
   }

   public void update() {
      updatePosition();
      updateAnimationTick();
   }

   public void render(Graphics g) {
      float xDrawOffset = 21 * PlatformerGame.SCALE, yDrawOffset = 4 * PlatformerGame.SCALE;

      g.drawImage(
         animations[currentPlayerAction.getRow()][animationIndex],
         (int) (hitbox.x - xDrawOffset), (int) (hitbox.y - yDrawOffset), (int) width, (int) height, null);
      renderHitbox(g);
   }

   @Override
   protected void initHitbox() {
      hitbox = new Rectangle2D.Float(x, y, 20 * PlatformerGame.SCALE, 28 * PlatformerGame.SCALE);
   }

   public void setRight(boolean right) {
      isRight = right;
   }

   public void setLeft(boolean left) {
      isLeft = left;
   }

   public void setUp(boolean up) {
      isUp = up;
   }

   public void setDown(boolean down) {
      isDown = down;
   }

   public void setAttacking(boolean attacking) {
      isAttacking = attacking;
   }
}
