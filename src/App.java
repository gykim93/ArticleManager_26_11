import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
  public void run() {
    System.out.println("== 프로그램 시작 ==");
    Scanner sc = new Scanner(System.in);
    List<Article> articles = new ArrayList<>();
    MemberController memberController = new MemberController(sc);
    ArticleController articleController = new ArticleController(sc);

    int lastArticleId = 3;
    memberController.memberMakeTestData();
    articleController.makeTestData();

    while (true) {
      System.out.print("명령어 ) ");
      String cmd = sc.nextLine().trim();

      if (cmd.equals("exit")) {
        break;
      } else if (cmd.length() == 0) {
        System.out.println("명령어를 입력해주세요.");
        continue;
      }
      if (cmd.equals("member join")) {
        memberController.doJoin();
      } else if (cmd.equals("article write")) {
        articleController.doWrite();
      } else if (cmd.startsWith("article list")) {
        articleController.showList(cmd);
      } else if (cmd.startsWith("article delete")) {
        articleController.doDelete(cmd);
      } else if (cmd.startsWith("article modify")) {
        articleController.doModify(cmd);
      } else if (cmd.startsWith("article detail")) {
        articleController.showDetail(cmd);
      }
    }
    System.out.println("== 프로그램 종료 ==");
    sc.close();
  }

}
