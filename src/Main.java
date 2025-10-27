
public class Main {

	public static void main(String[] args) {
		ClubMember c1 = new ClubMember();
		c1.name = "さとう";
		c1.clubName = "ゲーム研究会";
		c1.money = 5000;
		c1.shopping(10000);
		c1.showInfo();
		
		ClubMember c2 = new ClubMember();
		c2.name = "すずき";
		c2.clubName = "ゲーム研究会";
		c2.money = 30000;
		c2.shopping(10000);
		c2.showInfo();
		
		ClubMember c3 = new ClubMember();
		c3.name = "よしだ";
		c3.clubName = "ゲーム研究会";
		c3.money = 10000;
		c3.shopping(10000);
		c3.showInfo();
		
		
	}

}
