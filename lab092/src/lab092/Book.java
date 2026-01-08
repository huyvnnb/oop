
package lab092;

import java.io.Serializable;
import java.util.Scanner;


public class Book implements Serializable {
    private String id;
    private String authors;
    private String title;
    private Category category;
    
    public Book(){}

    public Book(String id, String authors, String title, Category category) {
        this.id = id;
        this.authors = authors;
        this.title = title;
        this.category = category;
    }
    
    public void nhapThongTin(Scanner sc){
        System.out.println("Nhap thong tin sach");
        System.out.print("ID: "); this.id = sc.nextLine();
        System.out.print("Author: "); this.authors = sc.nextLine();
        System.out.print("Title: "); this.title = sc.nextLine();
        System.out.print("Category(TAP_CHI, KHXH, KHTN, LUAN_VAN): "); this.category = Category.valueOf(sc.nextLine().toUpperCase());
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAuthors() {
        return authors;
    }

    public void setAuthors(String authors) {
        this.authors = authors;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return "Book{" + "id=" + id + ", authors=" + authors + ", title=" + title + ", category=" + category + '}';
    }
    
    
    
}
