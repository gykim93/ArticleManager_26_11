package controller;
import dto.Member;
public class Controller {
  public static Member loginedMember;

  public void doAction(String cmd, String actionMethod) {
    //구현x
  }
  public static boolean isLogined(){
    return loginedMember != null;
  }
}
