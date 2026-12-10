package controller;

import dto.Member;
import util.Util;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MemberController extends Controller {
  private Scanner sc;
  private int lastMemberId = 3;
  private List<Member> members;
  private String cmd;

  public MemberController(Scanner sc) {
    this.sc = sc;
    this.members = new ArrayList<>();
  }

  public void doAction(String cmd, String actionMethodName) {
    this.cmd = cmd;
    switch (actionMethodName) {
      case "join":
        doJoin();
        break;
    }
  }

  // 회원가입
  private void doJoin() {
    System.out.println("== 회원가입 ==");
    int id = lastMemberId + 1;
    String loginId = null;
    while (true) {
      System.out.print("로그인 아이디 : ");
      loginId = sc.nextLine().trim();
      if (isJoinableLoginId(loginId, members) == false) {
        System.out.println("이미 사용중인 로그인 아이디");
        continue;
      }
      break;
    }
    String password = null;
    while (true) {
      System.out.print("비밀번호 : ");
      password = sc.nextLine().trim();
      System.out.print("비밀번호 확인 : ");
      String passwordConfirm = sc.nextLine().trim();
      if (password.equals(passwordConfirm) == false) {
        System.out.println("비밀번호를 확인해주세요.");
        continue;
      }
      break;
    }
    System.out.print("이름 : ");
    String name = sc.nextLine().trim();
    String regDate = Util.getNowStr();
    String updateDate = Util.getNowStr();

    Member member = new Member(id, regDate, updateDate, loginId, password, name);
    members.add(member);

    System.out.println(id + "번 회원이 가입 되었습니다.");
    lastMemberId++;
  }

  // 회원 아이디 중복체크함수
  private static boolean isJoinableLoginId(String loginId, List<Member> members) {
    for (Member member : members) {
      if (member.getLoginId().equals(loginId)) {
        return false;
      }
    }
    return true;
  }

  // 회원테스트 데이터생성 함수
  public void memberMakeTestData() {
    System.out.println("== 회원 테스트 데이터 생성 ==");
    members.add(new Member(1, Util.getNowStr(), Util.getNowStr(), "test1", "test1", "회원1"));
    members.add(new Member(2, Util.getNowStr(), Util.getNowStr(), "test2", "test2", "회원2"));
    members.add(new Member(3, Util.getNowStr(), Util.getNowStr(), "test3", "test3", "회원3"));
  }
}

