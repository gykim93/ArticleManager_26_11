package articlemanager;

import controller.ArticleController;
import controller.Controller;
import controller.MemberController;

import java.util.Scanner;

public class App {
  public void run() {
    System.out.println("== 프로그램 시작 ==");
    Scanner sc = new Scanner(System.in);

    MemberController memberController = new MemberController(sc);
    ArticleController articleController = new ArticleController(sc);

    memberController.memberMakeTestData();
    articleController.makeTestData();
    Controller controller = null;
    while (true) {
      System.out.print("명령어 ) ");
      String cmd = sc.nextLine().trim();

      if (cmd.equals("exit")) {
        break;
      } else if (cmd.length() == 0) {
        System.out.println("명령어를 입력해주세요.");
        continue;
      }
      String[] cmdBits = cmd.split(" ");
      String controllerName = cmdBits[0];
      if (cmdBits.length == 1) {
        System.out.println("명령어 확인이 필요합니다.");
        continue;
      }
      String actionMethodName = cmdBits[1];
      // article write => article/write
      String forLoginChecks = controllerName + "/" + actionMethodName;
      switch (forLoginChecks){
        case "article/write":
        case "article/delete":
        case "article/modify":
        case "member/logout":
          if (Controller.isLogined() == false) {
            System.out.println("로그인을 해주세요!");
            continue;
          }
          break;
      }
      switch (forLoginChecks){
        case "member/login":
        case "member/join":
          if (Controller.isLogined()){
            System.out.println("로그아웃을 해주세요!");
            continue;
          }
          break;
      }
      if (controllerName.equals("article")) {
        controller = articleController;
      } else if (controllerName.equals("member")) {
        controller = memberController;
      } else {
        System.out.println("지원하지 않는 기능");
        continue;
      }
      controller.doAction(cmd, actionMethodName);
    }
    System.out.println("== 프로그램 종료 ==");
    sc.close();
  }

}
