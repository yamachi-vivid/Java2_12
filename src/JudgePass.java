import java.util.Scanner;

public class JudgePass {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		Exp12_Warning wa = new Exp12_Warning();
		
		String correctPass = "1192kmkr";
		
		while(true) {
			wa.showPassCaution();
			System.out.println("パスワードを入力してください：");
			String input = sc.nextLine();
			
			if (correctPass.equals(input)) {
				System.out.println("ログインに成功しました");
				break;
				
				}else {
					wa.showFailPass();
				}
		}
		
		
		sc.close();
	}
}
