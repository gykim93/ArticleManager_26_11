import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
  // static List<Article> articles = new ArrayList<>();

  public static void main(String[] args) {
    System.out.println("== 프로그램 시작 ==");
    Scanner sc = new Scanner(System.in);
    List<Article> articles = new ArrayList<>();
    List<Member> members = new ArrayList<>();

    int lastArticleId = 3;
    int lastMemberId = 3;

    makeTestData(articles);
    memberMakeTestData(members);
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
      } else if (cmd.equals("article write")) {
        System.out.println("== 게시글 작성 ==");

        int id = lastArticleId + 1;
        System.out.print("제목 : ");
        String title = sc.nextLine().trim();

        System.out.print("내용 : ");
        String body = sc.nextLine().trim();
        String regDate = Util.getNowStr();
        String updateDate = Util.getNowStr();

        Article article = new Article(id, regDate, updateDate, title, body);
        articles.add(article);

        System.out.printf("%d번 글이 작성되었습니다.\n", id);
        lastArticleId++;
      } else if (cmd.startsWith("article list")) { //article list 제목
        System.out.println("== 게시글 목록 ==");
        if (articles.size() == 0) {
          System.out.println("게시글이 존재하지 않습니다.");
          continue;
        }
        String searchKeyword = cmd.substring("article list".length()).trim();
        List<Article> forPrintArticles = articles;
        if (searchKeyword.length() > 0) {
          System.out.println("검색어 : " + searchKeyword);
          forPrintArticles = new ArrayList<>();
          for (Article article : articles) {
            if (article.getTitle().contains(searchKeyword)) {
              forPrintArticles.add(article);
            }
          }
          if (forPrintArticles.size() == 0) {
            System.out.println("검색 결과 없음");
            continue;
          }
        }
        System.out.println("번호  /  날짜  /  제목  /  내용");
        for (int i = forPrintArticles.size() - 1; i >= 0; i--) {
          Article article = forPrintArticles.get(i);
          if (Util.getNowStr().split(" ")[0].equals(article.getRegDate().split(" ")[0])) {
            System.out.printf("%d  /  %s  /  %s  /  %s\n", article.getId(), article.getRegDate().split(" ")[1], article.getTitle(), article.getBody());
          } else {
            System.out.printf("%d  /  %s  /  %s  /  %s\n", article.getId(), article.getRegDate().split(" ")[0], article.getTitle(), article.getBody());
          }
        }
        //"article delete 3"
      } else if (cmd.startsWith("article delete")) {
        System.out.println("== 게시글 삭제 ==");
        int id = Integer.parseInt(cmd.split(" ")[2]);

        Article foundArticle = getArticleById(id, articles);
        if (foundArticle == null) {
          System.out.println("해당 게시글은 없습니다.");
          continue;
        }
        articles.remove(foundArticle);
        System.out.println(id + "번 게시글이 삭제되었습니다.");
      } else if (cmd.startsWith("article modify")) {
        int id = Integer.parseInt(cmd.split(" ")[2]);

        Article foundArticle = getArticleById(id, articles);
        if (foundArticle == null) {
          System.out.println("해당 게시글은 없습니다.");
          continue;
        }
        System.out.println("기존 title : " + foundArticle.getTitle());
        System.out.println("기존 body : " + foundArticle.getBody());

        System.out.print("새 제목 : ");
        String newTitle = sc.nextLine().trim();

        System.out.print("새 내용 : ");
        String newBody = sc.nextLine().trim();

        foundArticle.setTitle(newTitle);
        foundArticle.setBody(newBody);

        foundArticle.setUpdateDate(Util.getNowStr());
        System.out.println(id + "번 게시글이 수정되었습니다.");
      } else if (cmd.startsWith("article detail")) {
        int id = Integer.parseInt(cmd.split(" ")[2]);

        Article foundArticle = getArticleById(id, articles);
        if (foundArticle == null) {
          System.out.println("해당 게시글은 없습니다.");
          continue;
        }
        System.out.println("번호 : " + foundArticle.getId());
        System.out.println("작성날짜 : " + foundArticle.getRegDate());
        System.out.println("수정날짜 : " + foundArticle.getUpdateDate());
        System.out.println("제목 : " + foundArticle.getTitle());
        System.out.println("내용 : " + foundArticle.getBody());

      }
    }
    System.out.println("== 프로그램 종료 ==");
    sc.close();
  }

  private static boolean isJoinableLoginId(String loginId, List<Member> members) {
    for (Member member : members) {
      if (member.getLoginId().equals(loginId)) {
        return false;
      }
    }
    return true;
  }

  private static Article getArticleById(int id, List<Article> articles) {
    for (Article article : articles) {
      if (article.getId() == id) {
        return article;
      }
    }
    return null;
  }
  private static void memberMakeTestData(List<Member> members) {
    System.out.println("== 회원 테스트 데이터 생성 ==");
    members.add(new Member(1, Util.getNowStr(), Util.getNowStr(), "test1", "test1", "회원1"));
    members.add(new Member(2, Util.getNowStr(), Util.getNowStr(), "test2", "test2", "회원2"));
    members.add(new Member(3, Util.getNowStr(), Util.getNowStr(), "test3", "test3", "회원3"));
  }
  private static void makeTestData(List<Article> articles) {
    System.out.println("== 테스트 데이터 생성 ==");
    articles.add(new Article(1, "2026-12-03 18:00:00", "2026-12-03 18:30:00", "제목1", "내용1"));
    articles.add(new Article(2, Util.getNowStr(), Util.getNowStr(), "제목2", "내용2"));
    articles.add(new Article(3, Util.getNowStr(), Util.getNowStr(), "제목3", "내용3"));
  }
}

class Article {

  private int id;
  private String title;
  private String body;
  private String updateDate;
  private String regDate;

  public String getUpdateDate() {
    return updateDate;
  }

  public void setUpdateDate(String updateDate) {
    this.updateDate = updateDate;
  }

  public String getRegDate() {
    return regDate;
  }

  public void setRegDate(String regDate) {
    this.regDate = regDate;
  }


  public int getId() {
    return id;
  }

  public String getTitle() {
    return title;
  }

  public String getBody() {
    return body;
  }

  public void setId(int id) {
    this.id = id;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public void setBody(String body) {
    this.body = body;
  }

  public Article(int id, String regDate, String updateDate, String title, String body) {
    this.id = id;
    this.regDate = regDate;
    this.updateDate = updateDate;
    this.title = title;
    this.body = body;
  }
}

class Member {
  private int id;
  private String regDate;
  private String updateDate;
  private String loginId;
  private String loginPw;
  private String name;

  public Member(int id, String regDate, String updateDate, String loginId, String loginPw, String name) {
    this.id = id;
    this.regDate = regDate;
    this.updateDate = updateDate;
    this.loginId = loginId;
    this.loginPw = loginPw;
    this.name = name;
  }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public String getRegDate() {
    return regDate;
  }

  public void setRegDate(String regDate) {
    this.regDate = regDate;
  }

  public String getUpdateDate() {
    return updateDate;
  }

  public void setUpdateDate(String updateDate) {
    this.updateDate = updateDate;
  }

  public String getLoginId() {
    return loginId;
  }

  public void setLoginId(String loginId) {
    this.loginId = loginId;
  }

  public String getLoginPw() {
    return loginPw;
  }

  public void setLoginPw(String loginPw) {
    this.loginPw = loginPw;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }
}