package hw.ch01;

public class Book {
    private String name;
    //필드 추가
    private String genre;
    private int year;
    private double price;

    //기존 생성자 유지
    public Book(String name) {
        this.name = name;
        this.genre = "unknown"; 
        this.year = 0;
        this.price = 0.0;
    }

    //새 생성자
    public Book(String name, String genre, int year, double price) {
        this.name = name;
        // 추가된 필드 입력받도록 수정
        this.genre = genre;
        this.year = year;
        this.price = price;
    }

    //Getter
    public String getName() {
        return name;
    }
    // 추가된 필드의 getter 메소드
    public String getGenre() {
        return genre;
    }

    public int getYear() {
        return year;
    }

    public double getPrice() {
        return price;
    }
}

//영상멘트 : 교수님께서 주신 기본 BOOK 클래스에 장르, 출판년도, 가격 필드를 
// 추가하였습니다. 값들을 초기화할 수 있게 생성자를 확장하고 
// 외부에서 읽을 수 있도록 Getter 메소드도 추가하였습니다. 

