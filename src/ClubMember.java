
public class ClubMember {
	String name;
	String clubName;
	int money;
	
	void showInfo() {
		System.out.println(name + "さん/" + clubName +"/所持金:" + money + "円");
	}
	
	void shopping(int cost) {
		money = money - cost;
		System.out.println(name + "さんがサークル活動のための物品として" + cost + "円分の買い物をしました");
	}
}
