public class DiceLab {
	public static void main(String[] args) {
		Die a = new Die(), b = new Die(), c = new Die(), 
		d = new Die(), e = new Die(), d20 = new Die(20);
		int count = 0;
		/*==============b1a==============*/
		for(int i = 0; i <= 1000; i++) {
			if(a.roll() + b.roll() == 7) {
				count++;
			}
		}
		System.out.printf("rolled 7 %d times, %.1f%%",count,(double)count/10);
		System.out.println();
		/*==============b1b==============*/
		count = 0;
		int counti = 0;
		for(int i = 0; i < 5; i++) {
			while(a.roll()!=b.roll() || b.roll()!=c.roll() || c.roll()!=d.roll() || d.roll()!=e.roll()) {
				counti++;
			}
			count+=counti;
		}
		System.out.println(count/5);
		/*==============b1c==============*/
		counti = 0; 
		count = 0;
		for(int i = 0; i <= 10000; i++) {
			if(d20.roll()>=15) {
				counti++;
			}
			if(a.roll()+b.roll()>=9) {
				count++;
			}
		}
		if(counti > count) System.out.println("it is more likely to roll >= 15 with a d20 than to roll >= 9 on two d6");
		else System.out.println("it is more likely to roll >= 9 with two d6 than to roll >= 15 on a d20");
	}
}
