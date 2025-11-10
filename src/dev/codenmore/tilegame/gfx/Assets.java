package dev.codenmore.tilegame.gfx;

import com.sun.javafx.geom.Vec2f;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Assets {
	
	private static final int width = 32, height = 32, positionSize = 16, spriteSize = 32;
	
	public static Font font28;
	
	public static BufferedImage dirt, grass, stone, tree, rock, cementSquare, swimmingPool,
			smallRedtree, largeRedTree, mediumRedtree, mediumRedBush, smallRedBush, smallBushTwo;

	public static BufferedImage wood;
	public static BufferedImage[] player_down, player_up, player_left, player_right;
	public static BufferedImage[] zombie_down, zombie_up, zombie_left, zombie_right;
	public static BufferedImage[] btn_start, rowOne, rowTwo, rowThree, rowFour, rowFive, rowSix, rowSeven, rowEight, rowNine, rowTen,
	rowEleven, rowTwelve;
	public static BufferedImage inventoryScreen;
	public static int pos1 = 0, pos2 = 16, pos3 = 32, pos4 = 48, pos5 = 64, pos6 = 80, pos7 = 96, pos8 = 112, pos9 = 128, pos10 = 144,
	pos11 = 160, pos12 = 176, pos13 = 192, pos14 = 208, pos15 = 224, pos16 = 240, pos17 = 256, pos18 = 272, pos19 = 288,
	pos20 = 304, pos21 = 320, pos22 = 336, pos23 = 352, pos24 = 368, pos25 = 384, pos26 = 400, pos27 = 416, aSpriteSize = 16;

	public static int apos1 = 0, apos2 = 32, apos3 = 64, apos4 = 96, apos5 = 128, apos6 = 160, apos7 = 192, apos8 = 224, apos9 = 256, apos10 = 288,
			apos11 = 320, apos12 = 352, apos13 = 384,apos14 = 416, apos15 = 448, apos16 = 480, apos17 = 512, apos18 = 544, apos19 = 576,
			apos20 = 608, apos21 = 640, apos22 = 672, apos23 = 704,apos24 = 736, apos25 = 768, apos26 = 800, apos27 = 832, apos28 = 864, newSpriteSize = 16, newSpriteWidth = 32, aSpriteHeight = 32;


	// items row one
	public static  BufferedImage longsword, woodenAx, woodenshield, pickaxe, fancyLeatherShirt, leatherShirt, crossbow,
	goldenSword, goldenDagger, honeyPot, broadSword, ballChainOne, blackCloak, redCapPotion, blueCapPotion, greenCapPotion,
	horseShoe, blackBoots, woodenBarrel;


	// items row two
	public static BufferedImage silverChestArmor, silverArmorHelmet, silverArmorGloves, standardRedShield, standardLongBow, smallBow,
	chainmail, oldMapOne, woodenLance, witchHat, goldenChestPlate, upgradeBallChain, blueDress, redChest, crystalShard;
/*
public static BufferedImage[] myItemizer(int x, int y, int size){
	BufferedImage[][] myInventory = new BufferedImage[x][y];
	myInventory = til
	return
}*/

	public static void init(){
		font28 = FontLoader.loadFont("res/fonts/slkscr.ttf", 28);
		
		SpriteSheet sheet = new SpriteSheet(ImageLoader.loadImage("/textures/sheet.png"));
		SpriteSheet itemsheet = new SpriteSheet(ImageLoader.loadImage("/textures/items1.png"));
		SpriteSheet tilesheet = new SpriteSheet(ImageLoader.loadImage("/textures/tilemap_packed.png"));
		
		inventoryScreen = ImageLoader.loadImage("/textures/inventoryScreen.png");

		//
		rowOne = new BufferedImage[16];
		rowTwo = new BufferedImage[16];
	//	BufferedImage[][] myInventory = new BufferedImage[16][10];


		// row one
		rowOne[0] = longsword;
		rowOne[1] = woodenAx;
		rowOne[2] = woodenshield;
		rowOne[3] = pickaxe;
		rowOne[4] = fancyLeatherShirt;
		rowOne[5] = leatherShirt;
		rowOne[6] = crossbow;
		rowOne[7] = goldenSword;
		rowOne[8] = goldenDagger =
		rowOne[9] = honeyPot;
		rowOne[10] = broadSword;
		rowOne[11] = ballChainOne;
		rowOne[12] = blackCloak;
		rowOne[13] = redCapPotion;
		rowOne[14] = horseShoe;
		rowOne[15] = blackBoots;

		// row two
		rowTwo[0] = silverChestArmor;
		rowTwo[1] = silverArmorHelmet;
		rowTwo[2] = silverArmorGloves;
		rowTwo[3] = standardRedShield;
		rowTwo[4] = standardLongBow;
		rowTwo[5] = smallBow;
		rowTwo[6] = chainmail;
		rowTwo[7] = oldMapOne;
		rowTwo[8] = woodenLance;
		rowTwo[9] = witchHat;
		rowTwo[10] = goldenChestPlate;
		rowTwo[11] = upgradeBallChain;
		rowTwo[12] = blueDress;
		rowTwo[13] = blueCapPotion;
		rowTwo[14] = redChest;
		rowTwo[15] = crystalShard;





		//
		// items row one
		longsword = itemsheet.crop(apos1, apos1, spriteSize, spriteSize);
		woodenAx =itemsheet.crop(apos2, apos1, spriteSize, spriteSize);
		woodenshield = itemsheet.crop(apos3, apos1, spriteSize, spriteSize);
		pickaxe = itemsheet.crop(apos4, apos1, spriteSize, spriteSize);
		fancyLeatherShirt = itemsheet.crop(apos5, apos1, spriteSize, spriteSize);
		leatherShirt = itemsheet.crop(pos6, apos1, spriteSize, spriteSize);
		crossbow = itemsheet.crop(pos7, apos1, spriteSize, spriteSize);
		goldenSword =itemsheet.crop(apos8, apos1, spriteSize, spriteSize);
		goldenDagger = itemsheet.crop(apos9, apos1, spriteSize, spriteSize);
		honeyPot = itemsheet.crop(apos10, apos1, spriteSize, spriteSize);
		broadSword = itemsheet.crop(apos11, apos1, spriteSize, spriteSize);
		ballChainOne = itemsheet.crop(apos12, apos1, spriteSize, spriteSize);
		blackCloak = itemsheet.crop(apos13, apos1, spriteSize, spriteSize);
		redCapPotion = itemsheet.crop(apos14, apos1, spriteSize, spriteSize);
		horseShoe = itemsheet.crop(apos15,apos1, spriteSize, spriteSize);
		blackBoots = itemsheet.crop(apos16, apos1, spriteSize, spriteSize);

		// row two
		silverChestArmor = itemsheet.crop(apos1, apos2, spriteSize, spriteSize);
		silverArmorHelmet = itemsheet.crop(apos2, apos2, spriteSize, spriteSize);
		silverArmorGloves = itemsheet.crop(apos3, apos2, spriteSize, spriteSize);
		standardRedShield = itemsheet.crop(apos4, apos2, spriteSize, spriteSize);
		standardLongBow = itemsheet.crop(apos5, apos2, spriteSize, spriteSize);
		smallBow = itemsheet.crop(apos6, apos2, spriteSize, spriteSize);
		chainmail = itemsheet.crop(apos7, apos2, spriteSize, spriteSize);
		oldMapOne = itemsheet.crop(apos8, apos2, spriteSize, spriteSize);
		woodenLance = itemsheet.crop(apos9, apos2, spriteSize, spriteSize);
		witchHat = itemsheet.crop(apos10, apos2, spriteSize, spriteSize);
		goldenChestPlate = itemsheet.crop(apos11, apos2, spriteSize, spriteSize);
		upgradeBallChain = itemsheet.crop(apos12, apos2, spriteSize, spriteSize);
		blueDress = itemsheet.crop(apos13, apos2, spriteSize, spriteSize);
		blueCapPotion = itemsheet.crop(apos14, apos2, spriteSize, spriteSize);
		redChest = itemsheet.crop(apos15, apos2, spriteSize, spriteSize);
		crystalShard = itemsheet.crop(apos16, apos2, spriteSize, spriteSize);

		//

		woodenBarrel = itemsheet.crop(apos12, apos6, spriteSize, spriteSize);


		
		wood = sheet.crop(width, height, width, height);

		BufferedImage[][] myInventory = new BufferedImage[16][10];
		myInventory[0][0] = rowOne[0];
		myInventory[1][0] = rowOne[1];
		myInventory[2][0] = rowOne[2];
		myInventory[3][0] = rowOne[3];
		myInventory[4][0] = rowOne[4];
		myInventory[5][0] = rowOne[5];
		myInventory[6][0] = rowOne[6];
		myInventory[7][0] = rowOne[7];
		myInventory[8][0] = rowOne[8];
		myInventory[9][0] = rowOne[9];
		myInventory[10][0] = rowOne[10];
		myInventory[11][0] = rowOne[11];
		myInventory[12][0] = rowOne[12];
		myInventory[13][0] = rowOne[13];
		myInventory[14][0] = rowOne[14];
		myInventory[15][0] = rowOne[15];
		//
		myInventory[0][1] = rowTwo[0];
		myInventory[1][1] = rowTwo[1];
		myInventory[2][1] = rowTwo[2];
		myInventory[3][1] = rowTwo[3];
		myInventory[4][1] = rowTwo[4];
		myInventory[5][1] = rowTwo[5];
		myInventory[6][1] = rowTwo[6];
		myInventory[7][1] = rowTwo[7];
		myInventory[8][1] = rowTwo[8];
		myInventory[9][1] = rowTwo[9];
		myInventory[10][1] = rowTwo[10];
		myInventory[11][1] = rowTwo[11];
		myInventory[12][1] = rowTwo[12];
		myInventory[13][1] = rowTwo[13];
		myInventory[14][1] = rowTwo[14];
		myInventory[15][1] = rowTwo[15];


/*

		// inventory array
		rowOne = new BufferedImage[16];
		BufferedImage[][] myInventory = new BufferedImage[16][10];


		// row one
		rowOne[0] = longsword;
		rowOne[1] = woodenAx;
		rowOne[2] = woodenshield;
		rowOne[3] = pickaxe;
		rowOne[4] = fancyLeatherShirt;
		rowOne[5] = leatherShirt;
		rowOne[6] = crossbow;
		rowOne[7] = goldenSword;
		rowOne[8] = goldenDagger =
		rowOne[9] = honeyPot;
		rowOne[10] = broadSword;
		rowOne[11] = ballChainOne;
		rowOne[12] = blackCloak;
		rowOne[13] = redCapPotion;
		rowOne[14] = horseShoe;
		rowOne[15] = blackBoots;

		// row two
		rowTwo[0] = silverChestArmor;
		rowTwo[1] = silverArmorHelmet;
		rowTwo[2] = silverArmorGloves;
		rowTwo[3] = standardRedShield;
		rowTwo[4] = standardLongBow;
		rowTwo[5] = smallBow;
		rowTwo[6] = chainmail;
		rowTwo[7] = oldMapOne;
		rowTwo[8] = woodenLance;
		rowTwo[9] = witchHat;
		rowTwo[10] = goldenChestPlate;
		rowTwo[11] = upgradeBallChain;
		rowTwo[12] = blueDress;
		rowTwo[13] = blueCapPotion;
		rowTwo[14] = redChest;
		rowTwo[15] = crystalShard;

*/





		//
		
		btn_start = new BufferedImage[2];
		btn_start[0] = sheet.crop(width * 6, height * 4, width * 2, height);
		btn_start[1] = sheet.crop(width * 6, height * 5, width * 2, height);
		
		player_down = new BufferedImage[3];
		player_up = new BufferedImage[3];
		player_left = new BufferedImage[3];
		player_right = new BufferedImage[3];

		player_down[0] = tilesheet.crop(pos25, pos10, aSpriteSize, aSpriteSize);
		player_down[1] = tilesheet.crop(pos25, pos11, aSpriteSize, aSpriteSize);
		player_down[2] = tilesheet.crop(pos25, pos12, aSpriteSize, aSpriteSize);
		player_up[0] = tilesheet.crop(pos26 , pos10,aSpriteSize, aSpriteSize);
		player_up[1] = tilesheet.crop(pos26, pos11, aSpriteSize, aSpriteSize);
		player_up[2] = tilesheet.crop(pos26, pos12, aSpriteSize,aSpriteSize);
		player_right[0] = tilesheet.crop(pos27, pos10, aSpriteSize, aSpriteSize );
		player_right[1] = tilesheet.crop(pos27, pos11,aSpriteSize, aSpriteSize );
		player_right[2] = tilesheet.crop(pos27, pos12,aSpriteSize, aSpriteSize );
		player_left[0] = tilesheet.crop(pos24 , pos10,aSpriteSize, aSpriteSize );
		player_left[1] = tilesheet.crop(pos24, pos11, aSpriteSize, aSpriteSize);
		player_left[2] = tilesheet.crop(pos24, pos12, aSpriteSize, aSpriteSize);

		
		zombie_down = new BufferedImage[3];
		zombie_up = new BufferedImage[3];
		zombie_left = new BufferedImage[3];
		zombie_right = new BufferedImage[3];

		zombie_down[0] = tilesheet.crop(pos25, pos7, aSpriteSize, aSpriteSize);
		zombie_down[1] = tilesheet.crop(pos25, pos8,aSpriteSize, aSpriteSize);
		zombie_down[2] = tilesheet.crop(pos25, pos9, aSpriteSize, aSpriteSize);
		zombie_up[0] = tilesheet.crop(pos26 , pos7, aSpriteSize, aSpriteSize);
		zombie_up[1] = tilesheet.crop(pos26, pos8, aSpriteSize, spriteSize);
		zombie_up[2] = tilesheet.crop(pos26, pos9, aSpriteSize, aSpriteSize);
		zombie_right[0] = tilesheet.crop(pos27, pos7, aSpriteSize, aSpriteSize);
		zombie_right[1] = tilesheet.crop(pos27, pos8,aSpriteSize, aSpriteSize);
		zombie_right[2] = tilesheet.crop(pos27, pos9,aSpriteSize, aSpriteSize);
		zombie_left[0] = tilesheet.crop(pos24 , pos7,aSpriteSize, aSpriteSize);
		zombie_left[1] = tilesheet.crop(pos24, pos8, aSpriteSize, aSpriteSize);
		zombie_left[2] = tilesheet.crop(pos24, pos9, aSpriteSize, aSpriteSize);

		// map items - drawn
		
		dirt = sheet.crop(width, 0, width, height);
		grass = sheet.crop(width * 2, 0, width, height);
		stone = sheet.crop(width * 3, 0, width, height);
		tree = sheet.crop(0, 0, width, height * 2);
		rock = sheet.crop(0, height * 2, width, height);

		//  bushes -- added -- need ID numbers and classes

		cementSquare = tilesheet.crop(pos1, pos1, aSpriteSize * 3, aSpriteSize * 3);
		swimmingPool = tilesheet.crop(pos9, pos7, aSpriteSize * 3, aSpriteSize * 3);
		smallRedtree = tilesheet.crop(pos23, pos9, aSpriteSize, aSpriteSize);
		largeRedTree = tilesheet.crop(pos23, pos10, aSpriteSize, aSpriteSize);
		mediumRedtree = tilesheet.crop(pos23, pos11, aSpriteSize,aSpriteSize);
		mediumRedBush = tilesheet.crop(pos23, pos12, aSpriteSize,aSpriteSize);
		smallRedBush = tilesheet.crop(pos23, pos13, aSpriteSize, aSpriteSize);
		smallBushTwo = tilesheet.crop(pos23, pos14, aSpriteSize, aSpriteSize);






	}
	
}
