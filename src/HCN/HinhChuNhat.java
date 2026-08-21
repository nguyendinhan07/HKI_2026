package HCN;

public class HinhChuNhat {
	private double Cdai;
	private double Crong;
	
	// set and get
	public double getCdai() {
		return Cdai;
	}


	public void setCdai(double cdai)throws Exception {
		if (cdai > 0) {
			this.Cdai = cdai;
		}else {
			throw new Exception("Loi! Chieu dai phai lon hon 0");
		}
}
		

	public double getCrong() {
		return Crong;
	}


	public void setCrong(double crong)throws Exception {
		if (crong > 0) {
			this.Crong = crong;
		}else {
			throw new Exception("Loi! Chieu rong phai lon hon 0");
		}
	}
	
	//Khoi tao
	public HinhChuNhat(double cdai, double crong)throws Exception {
		setCdai(cdai);
		setCrong(crong);
	}
	public HinhChuNhat() {
		
	}

	
	@Override
	public String toString() {
		return "HinhChuNhat [Cdai=" + Cdai + ", Crong=" + Crong + "]";
	}

	//Tinh dien tich
	public double Tinhdientich() {
		return this.Cdai * this.Crong;
	}
	public static void main(String[] args)throws Exception {
		HinhChuNhat h1 = new HinhChuNhat(5, 3);
		System.out.println(h1);
		System.out.println("Dien tich hcn = " + h1.Tinhdientich());
	}
	}