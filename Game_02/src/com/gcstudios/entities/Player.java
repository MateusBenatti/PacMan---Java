package com.gcstudios.entities;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

import com.gcstudios.main.Game;
import com.gcstudios.world.Camera;
import com.gcstudios.world.World;

public class Player extends Entity{
	
	public boolean right,up,left,down;
	private int frames = 0, maxFrames = 20, index = 0, maxIndex = 1;
	public int life = 10;
	
	public BufferedImage[] sprite_left;
	public BufferedImage[] sprite_right;
	public BufferedImage[] sprite_left_dano;
	public BufferedImage[] sprite_right_dano;
	
	public int lastDir = 1;
	
	public static boolean damage = false, damageSprite = false; 
	

	public Player(int x, int y, int width, int height,double speed, BufferedImage sprite) {
		super(x, y, width, height,speed, sprite);
		
		sprite_left = new BufferedImage[2];
		sprite_right = new BufferedImage[2];
		sprite_left_dano = new BufferedImage[2];
		sprite_right_dano = new BufferedImage[2];

		sprite_left[0] = Game.spritesheet.getSprite(48, 0, 16, 16);
		sprite_left[1] = Game.spritesheet.getSprite(48, 16, 16, 16);
		sprite_right[0] = Game.spritesheet.getSprite(32, 0, 16, 16);
		sprite_right[1] = Game.spritesheet.getSprite(32, 16, 16, 16);
		
		sprite_left_dano[0] = Game.spritesheet.getSprite(48, 32, 16, 16);
		sprite_left_dano[1] = Game.spritesheet.getSprite(48, 48, 16, 16);
		sprite_right_dano[0] = Game.spritesheet.getSprite(32, 32, 16, 16);
		sprite_right_dano[1] = Game.spritesheet.getSprite(32, 48, 16, 16);
	}
	
	public void tick(){
		depth = 1;
		if(right && World.isFree((int)(x+speed),this.getY())) {
			x+=speed;
			lastDir = 1;
		}
		else if(left && World.isFree((int)(x-speed),this.getY())) {
			x-=speed;
			lastDir = -1;
		}
		if(up && World.isFree(this.getX(),(int)(y-speed))){
			y-=speed;
		}
		else if(down && World.isFree(this.getX(),(int)(y+speed))){
			y+=speed;
		}
		
		verificarPegaFruta();
		
		frames++;
		if(frames == maxFrames) {
			frames = 0;
			index++;
			damageSprite = true;
			if(index > maxIndex) {
				index = 0;
				damageSprite = false;
			}
		}
		
		if(life == 0) {
			Game.gameState = "GameOver";
		}
	}
	
	public void verificarPegaFruta() {
		for(int i = 0; i < Game.entities.size(); i++) {
			Entity current = Game.entities.get(i);
			if(current instanceof Fruta) {
				if(Entity.isColidding(this, current)) {
					Game.frutas_atual++;
					Game.entities.remove(i);
					return;
				}
			}
		}
	}
	
	public void render(Graphics g) {
		if(lastDir == 1) {
			if(damage) {
				if(damageSprite) {
					g.drawImage(sprite_right_dano[index],this.getX() - Camera.x,this.getY() - Camera.y,null);
				}else {
					g.drawImage(sprite_right[index],this.getX() - Camera.x,this.getY() - Camera.y,null);
				}
			}else {
				g.drawImage(sprite_right[index],this.getX() - Camera.x,this.getY() - Camera.y,null);
			}
		}else {
			if(damage) {
				if(damageSprite) {
					g.drawImage(sprite_left_dano[index],this.getX() - Camera.x,this.getY() - Camera.y,null);
				}else {
					g.drawImage(sprite_left[index],this.getX() - Camera.x,this.getY() - Camera.y,null);
				}
			}else {
				g.drawImage(sprite_left[index],this.getX() - Camera.x,this.getY() - Camera.y,null);
			}
		}
	}
	

}
