package com.gcstudios.entities;


import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.Random;

import com.gcstudios.main.Game;
import com.gcstudios.world.AStar;
import com.gcstudios.world.Camera;
import com.gcstudios.world.Vector2i;
import com.gcstudios.world.World;



public class Enemy extends Entity{

	
	public static BufferedImage[] ENEMY1;
	public static BufferedImage[] ENEMY2;
	public boolean ghostMode = false;
	public int ghostFrames = 0;
	public int nextTime = Entity.rand.nextInt(60*5 - 60*3) + 60*3;
	private int frames = 0, maxFrames = 10, index = 0, maxIndex = 1;
	
	private int Timer = 0;
	private boolean colidiu = false;
	
	public Enemy(int x, int y, int width, int height, int speed, BufferedImage sprite) {
		super(x, y, width, height,speed, sprite);
		
		ENEMY1 = new BufferedImage[2];
		ENEMY2 = new BufferedImage[2];
		
		ENEMY1[0] = Game.spritesheet.getSprite(64, 0, 16, 16);
		ENEMY1[1] = Game.spritesheet.getSprite(96, 0, 16, 16);
		ENEMY2[0] = Game.spritesheet.getSprite(80, 0, 16, 16);
		ENEMY2[1] = Game.spritesheet.getSprite(112, 0, 16, 16);
	}

	public void tick(){
		depth = 0;
		if(!ghostMode) {
			if(path == null || path.size() == 0) {
				Vector2i start = new Vector2i(((int)(x/16)),((int)(y/16)));
				Vector2i end = new Vector2i(((int)(Game.player.x/16)),((int)(Game.player.y/16)));
				path = AStar.findPath(Game.world, start, end);
			}
				if(new Random().nextInt(100) < 80)
					followPath(path);
				
				if(x % 16 == 0 && y % 16 == 0) {
					if(new Random().nextInt(100) < 10) {
						Vector2i start = new Vector2i(((int)(x/16)),((int)(y/16)));
						Vector2i end = new Vector2i(((int)(Game.player.x/16)),((int)(Game.player.y/16)));
						path = AStar.findPath(Game.world, start, end);
					}
				}
		}
		
			
		ghostFrames++;
		if(ghostFrames == nextTime) {
			nextTime = Entity.rand.nextInt(60*5 - 60*3) + 60*3;
			ghostFrames = 0;
			if(ghostMode == false) {
				ghostMode = true;
			}else {
				ghostMode = false;
			}
		}
		
		frames++;
		if(frames == maxFrames) {
			frames = 0;
			index++;
			if(index > maxIndex) {
				index = 0;
			}
		}
		
		if(isColidding(this, Game.player) && Timer == 0 && colidiu == false) {
			Game.player.life--;
			colidiu = true;
			Player.damage = true;
		}
		
		if(colidiu) {
			Timer ++;
			if(Timer >= 60*2) {
				Timer = 0;
				colidiu = false;
				Player.damage = false;
			}
		}
	}

	
	public void render(Graphics g) {
		super.render(g);
		if(ghostMode) {
			g.drawImage(ENEMY1_GHOST,this.getX() - Camera.x,this.getY() - Camera.y,null);
			g.drawImage(ENEMY2_GHOST,this.getX() - Camera.x,this.getY() - Camera.y,null);
		}
		
	}
	
	
}
