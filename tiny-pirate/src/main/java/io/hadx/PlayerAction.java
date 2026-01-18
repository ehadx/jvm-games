package io.hadx;

public enum PlayerAction {
    IDLE(0, 5),
    RUNNING(1, 6),
    JUMP(2, 3),
    FALLING(3, 1),
    GROUND(4, 2),
    HIT(5, 4),
    ATTACK(6, 3),
    ATTACK_JUMP_1(7, 3),
    ATTACK_JUMP_2(8, 3);

    private final int row;
    private final int spriteCount;

    PlayerAction(int row, int spriteCount) {
        this.row = row;
        this.spriteCount = spriteCount;
    }

    public int getRow() {
        return row;
    }

    public int getSpriteCount() {
        return spriteCount;
    }
}