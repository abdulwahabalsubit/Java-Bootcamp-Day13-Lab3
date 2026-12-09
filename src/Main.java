//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    User user1 = new User("user1@books.dev", "USER1");
    User user2 = new User("user2@books.dev", "USER2");
    User user3 = new User("user3@books.dev", "USER3");

    Book book1 = new Book("abdulwahab", "ISBN:56789330", 54.8, "Java 1", 8);
    Book book2 = new Book("Ahmad", "ISBN:56789331", 58.8, "Java 2", 10);
    Book book3 = new Book("Rashed", "ISBN:56789332", 70.0, "Java 3 Edition", 3);
    Book book4 = new Book("Suad", "ISBN:56789333", 54.8, "Springboot 1", 8);
    Book book5 = new Book("Ahmad", "ISBN:56789334", 58.8, "PHP", 25);
    Book book6 = new Book("Ali", "ISBN:56789335", 70.0, "DesignPattern", 11);
    Movie movie1 = new Movie("Khalid", "ISBN: 56789336", 4.3, "Action", 15);
    Movie movie2 = new Movie("Ali", "ISBN: 56789337", 1.89, "Java Tutorial", 15);
    Movie movie3 = new Movie("Khalid", "ISBN: 56789338", 7, "SaterDay", 15);
    Music music1 = new Music("Yasser", "ISBN: 56789339", 28.9, "Quran", "Yasser");
    Music music2 = new Music("Maher", "ISBN: 56789340", 28.9, "Quran", "Maher");
    Novel novel1 = new Novel("Mustafa", "ISBN: 56789341", 55.5, "test", 4, "genre");
    AcademicBook academicBook1 = new AcademicBook("Tuwaq team", "ISBN: 56789342", 44.5, "Tuwaq Book", 5, "Program");


    Store s1 = new Store();
    s1.addUser(user1);
    s1.addMedia(book1);
    s1.addMedia(book2);
    s1.addMedia(book3);
    s1.addMedia(movie1);
    s1.addMedia(music1);
    s1.addMedia(academicBook1);
    s1.addMedia(novel1);

    Store s2 = new Store();
    s2.addUser(user1);
    s2.addMedia(book1);
    s2.addMedia(book2);
    s2.addMedia(book3);
    s2.addMedia(movie1);
    s2.addMedia(music1);
    s1.addMedia(academicBook1);
    s2.addMedia(novel1);

    Store s3 = new Store();
    s3.addUser(user3);
    s3.addMedia(book1);
    s3.addMedia(book2);
    s3.addMedia(book3);
    s3.addMedia(movie1);
    s3.addMedia(music1);
    s3.addMedia(academicBook1);
    s3.addMedia(novel1);

    user1.addToCart(book1);
    user1.addToCart(book2);
    user1.addToCart(book3);
    user1.addToCart(book3);
    user1.addToCart(movie1);
    user1.addToCart(music1);
    user1.addToCart(academicBook1);
    user1.addToCart(novel1);

    user2.addToCart(book1);
    user2.addToCart(book2);
    user2.addToCart(book3);
    user2.addToCart(movie3);
    user2.addToCart(music2);
    user1.addToCart(academicBook1);
    user2.addToCart(novel1);

    user3.addToCart(book1);
    user3.addToCart(book2);
    user3.addToCart(book3);
    user3.addToCart(movie3);
    user3.addToCart(music1);
    user1.addToCart(academicBook1);
    user3.addToCart(novel1);


    book1.addReview(new Review("user1", 4, "good"));
    book1.addReview(new Review("user2", 2, "nice"));
    book1.addReview(new Review("user3", 2, "nice"));
    book2.addReview(new Review("user1", 4, "good"));
    book2.addReview(new Review("user2", 2, "nice"));
    book2.addReview(new Review("user3", 4, "good"));


}
