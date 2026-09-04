package SV;
import java.util.Scanner;

public class sinhvien {
	private int MaSV;
	private String Hoten;
	private float DiemLT, DiemTH;
	
	
	/**
	 * @return the maSV
	 */
	public int getMaSV() {
		return MaSV;
	}

	/**
	 * @param maSV the maSV to set
	 * @throws Exception 
	 */
	public void setMaSV(int maSV) throws Exception{
		if (maSV > 0)
			this.MaSV = maSV;
		else
			throw new Exception("MaSV > 0");
	}
	
	/**
	 * @return the hoten
	 */
	public String getHoten() {
		return Hoten;
	}

	/**
	 * @param hoten the hoten to set
	 */
	public void setHoten(String hoten) throws Exception{
		if (hoten != "")
			this.Hoten = hoten;
		else
			throw new Exception("Ho ten bo trong");
	}

	/**
	 * @return the diemLT
	 */
	public float getDiemLT() {
		return DiemLT;
	}

	/**
	 * @param diemLT the diemLT to set
	 */
	public void setDiemLT(float diemLT) throws Exception{
		if (diemLT >= 0)
			this.DiemLT = diemLT;
		else
			throw new Exception("Diem LT loi");
	}

	/**
	 * @return the diemTH
	 */
	public float getDiemTH() {
		return DiemTH;
	}

	/**
	 * @param diemTH the diemTH to set
	 */
	public void setDiemTH(float diemTH) throws Exception{
		if (diemTH >= 0)
			this.DiemTH = diemTH;
		else
			throw new Exception("Diem TH loi");
	}

	/**
	 * @param maSV
	 * @param hoten
	 * @param diemLT
	 * @param diemTH
	 */
	public sinhvien(int maSV, String hoten, float diemLT, float diemTH)throws Exception {
		setMaSV(maSV);
		setHoten(hoten);
		setDiemLT(diemLT);
		setDiemTH(diemTH);
	}
	
	public sinhvien() {
		MaSV = 1;
		Hoten = "hoten";
		DiemLT = 0;
		DiemTH = 0;
	}
	
	public float diemtb(float diemLT, float diemTH) {
		return (diemLT + diemTH)/2; 
	}
	
	public void nhap()throws Exception{
	    Scanner sc = new Scanner(System.in);

	    System.out.print("Nhập mã SV: ");
	    setMaSV(sc.nextInt());
	    sc.nextLine();
	    System.out.print("Nhập họ tên: ");
	    setHoten(sc.nextLine());
	    sc.nextLine();
	    System.out.print("Nhập điểm LT: ");
	    setDiemLT(sc.nextFloat());
	    sc.nextLine();
	    System.out.print("Nhập điểm TH: ");
	    setDiemTH(sc.nextFloat());
	}
	@Override
	public String toString() {
		System.out.println("\n------------------------------------------------------");
	    return String.format("%-5s |%-15s |%-10.2f |%-10.2f |%-10.2f",
	            MaSV, Hoten, DiemLT, DiemTH, diemtb(DiemLT, DiemTH));
	}


	public static void main(String[] args) {
		try {
			sinhvien sv1 = new sinhvien(5, "an", 10f, 10f);
			sinhvien sv2 = new sinhvien(9, "dinh", 9f, 8f);
			sinhvien sv3 = new sinhvien();
			sv3.nhap();
			System.out.printf("%-5s |%-15s |%-10s |%-10s |%-10s",
		            "MaSV", "Hoten", "DiemLT", "DiemTH", "Diemtb");
			System.out.println(sv1);
			System.out.println(sv2);
			System.out.println(sv3);
		} catch (Exception e) {
			System.out.println(e);
		}

		
	}

}
