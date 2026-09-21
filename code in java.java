class Book {
    long bookId;
    String title;
    String author;
    double price;

    Book(long bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
    }
}

public class Main {

    // Task 1: Remove duplicate books based on bookId
    static int removeDuplicates(Book[] books, int n) {
        int newSize = 0;

        for (int i = 0; i < n; i++) {
            boolean duplicate = false;

            for (int j = 0; j < newSize; j++) {
                if (books[i].bookId == books[j].bookId) {
                    duplicate = true;
                    break;
                }
            }

            if (!duplicate) {
                books[newSize] = books[i];
                newSize++;
            }
        }

        return newSize;
    }

    // Task 2: Search books using partial title
    static void searchByTitle(Book[] books, int n, String query) {
        for (int i = 0; i < n; i++) {
            if (books[i].title.toLowerCase().contains(query.toLowerCase())) {
                System.out.println(books[i].title);
            }
        }
    }

    // Task 3: Sort books by price
    static void sortByPrice(Book[] books, int n) {
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (books[j].price > books[j + 1].price) {
                    Book temp = books[j];
                    books[j] = books[j + 1];
                    books[j + 1] = temp;
                }
            }
        }
    }

    // Task 4: Binary search by price
    static int searchByPrice(Book[] books, int n, double price) {
        int low = 0;
        int high = n - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (books[mid].price == price) {
                return mid;
            }

            if (books[mid].price < price) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return -1;
    }

    // Task 5: Minimum consecutive books for target price
    static int minBooksForTarget(Book[] books, int n, double target) {
        int left = 0;
        double sum = 0;
        int min = Integer.MAX_VALUE;

        for (int right = 0; right < n; right++) {
            sum += books[right].price;

            while (sum >= target) {
                min = Math.min(min, right - left + 1);
                sum -= books[left].price;
                left++;
            }
        }

        if (min == Integer.MAX_VALUE) {
            return -1;
        }

        return min;
    }

    public static void main(String[] args) {

        Book[] books = {
                new Book(101, "Java Basics", "James", 500),
                new Book(102, "Python Guide", "John", 300),
                new Book(101, "Java Basics", "James", 500),
                new Book(103, "Data Structures", "Robert", 700),
                new Book(104, "Java Programming", "James", 600)
        };

        int n = books.length;

        System.out.println("Task 1");
        n = removeDuplicates(books, n);
        System.out.println("Number of books: " + n);

        System.out.println("\nTask 2");
        searchByTitle(books, n, "java");

        System.out.println("\nTask 3");
        sortByPrice(books, n);

        for (int i = 0; i < n; i++) {
            System.out.println(books[i].title + " - " + books[i].price);
        }

        System.out.println("\nTask 4");
        int index = searchByPrice(books, n, 600);
        System.out.println("Index: " + index);

        System.out.println("\nTask 5");
        int result = minBooksForTarget(books, n, 1000);
        System.out.println("Minimum books: " + result);
    }
}