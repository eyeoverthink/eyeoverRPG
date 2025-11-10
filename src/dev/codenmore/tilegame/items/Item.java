package dev.codenmore.tilegame.items;

import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import dev.codenmore.tilegame.Handler;
import dev.codenmore.tilegame.gfx.Assets;

public class Item {
	
	// Handler
	
	public static Item[] items = new Item[256];
	public static Item woodItem = new Item(Assets.wood, "Wood", 0);
	public static Item rockItem = new Item(Assets.rock, "Rock", 1);
	public static Item bushItem = new Item(Assets.smallRedBush, "Bush", 2);
	public static Item longSword = new Item(Assets.longsword, "Longsword", 3);
	public static Item woodenAx = new Item(Assets.woodenAx, "WoodenAx", 4);
	public static Item crystalShard = new Item(Assets.crystalShard, "Crystal Shard", 5);
	public static Item redPotion = new Item(Assets.redCapPotion, "Red Potion", 6);
	public static Item bluePotion = new Item(Assets.blueCapPotion, "Red Potion", 7);
	public static Item chainMail = new Item(Assets.chainmail, "Chain mail ", 8);
	public static Item longbow = new Item(Assets.standardLongBow, "Long Bow", 9);
	public static Item smallBow = new Item(Assets.smallBow, "Small Bow", 10);

	//

	public static Item blackCloak = new Item(Assets.blackCloak, "Black Cloak ", 11);
	public static Item blackBoots = new Item(Assets.blackBoots, "Black Boots ", 12);
	public static Item fancyLeather = new Item(Assets.fancyLeatherShirt, "Fancy Leather Shirt", 12);
	public static Item leatherShirt = new Item(Assets.leatherShirt, "Plain Leather Shirt", 14);
	public static Item standardRedShield = new Item(Assets.standardRedShield, "Standard Red Shield ", 15);
	public static Item silverArmorHelmet = new Item(Assets.silverArmorHelmet, "Silver Helmet Armor", 16);
	public static Item silverArmorGloves = new Item(Assets.silverArmorGloves, "Silver Hand Armor", 17);
	public static Item silverChestArmor = new Item(Assets.silverChestArmor, "Silver Chest Armor", 18);
	public static Item honeyStash = new Item(Assets.honeyPot, "Honey Stash", 19);
	public static Item goldenDagger = new Item(Assets.goldenDagger, "Golden Dagger", 20);
	public static Item goldenSword = new Item(Assets.goldenSword, "Golden Sword", 21);
	public static Item goldenChestPlate = new Item(Assets.goldenChestPlate, "Golden Chest Plate ", 21);

	// Class
	
	public static final int ITEMWIDTH = 32, ITEMHEIGHT = 32;
	
	protected Handler handler;
	protected BufferedImage texture;
	protected String name;
	protected final int id;
	
	protected Rectangle bounds;
	
	protected int x, y, count;
	protected boolean pickedUp = false;
	
	public Item(BufferedImage texture, String name, int id){
		this.texture = texture;
		this.name = name;
		this.id = id;
		count = 1;
		
		bounds = new Rectangle(x, y, ITEMWIDTH, ITEMHEIGHT);
		
		items[id] = this;
	}
	
	public void tick(){
		if(handler.getWorld().getEntityManager().getPlayer().getCollisionBounds(0f, 0f).intersects(bounds)){
			pickedUp = true;
			handler.getWorld().getEntityManager().getPlayer().getInventory().addItem(this);
		}
	}
	
	public void render(Graphics g){
		if(handler == null)
			return;
		render(g, (int) (x - handler.getGameCamera().getxOffset()), (int) (y - handler.getGameCamera().getyOffset()));
	}
	
	public void render(Graphics g, int x, int y){
		g.drawImage(texture, x, y, ITEMWIDTH, ITEMHEIGHT, null);
	}
	
	public Item createNew(int count){
		Item i = new Item(texture, name, id);
		i.setPickedUp(true);
		i.setCount(count);
		return i;
	}
	
	public Item createNew(int x, int y){
		Item i = new Item(texture, name, id);
		i.setPosition(x, y);
		return i;
	}
	
	public void setPosition(int x, int y){
		this.x = x;
		this.y = y;
		bounds.x = x;
		bounds.y = y;
	}
	
	// Getters and Setters
	
	public Handler getHandler() {
		return handler;
	}

	public void setPickedUp(boolean pickedUp) {
		this.pickedUp = pickedUp;
	}

	public void setHandler(Handler handler) {
		this.handler = handler;
	}

	public BufferedImage getTexture() {
		return texture;
	}

	public void setTexture(BufferedImage texture) {
		this.texture = texture;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	public int getCount() {
		return count;
	}

	public void setCount(int count) {
		this.count = count;
	}

	public int getId() {
		return id;
	}

	public boolean isPickedUp() {
		return pickedUp;
	}

}
