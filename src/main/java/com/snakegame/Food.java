package com.snakegame;

import java.util.Random;

public class Food {
    private Position position;
    private Random random;

    public Food(int width, int height, int tileSize) {
        random = new Random();
        generateNewPosition(width, height, tileSize);
    }

    public void generateNewPosition(int width, int height, int tileSize) {
        int maxX = width / tileSize;
        int maxY = height / tileSize;
        int x = random.nextInt(maxX) * tileSize;
        int y = random.nextInt(maxY) * tileSize;
        int z = 0;
        position = new Position(x, y);
    }

    public Position getPosition() {
        return position;
    }
}