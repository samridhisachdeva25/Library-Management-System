import java.util.*;

public class LibraryManagement {

    /* Abstract Base Class */
    abstract class Resource {
        private int resourceId;
        private String resourceTitle;
        private String resourceCreator;
        private boolean inStock = true;

        Resource(int resourceId, String resourceTitle, String resourceCreator) {
            this.resourceId = resourceId;
            this.resourceTitle = resourceTitle;
            this.resourceCreator = resourceCreator;
        }

        int getResourceId() { return resourceId; }
        String getResourceTitle() { return resourceTitle; }
        String getResourceCreator() { return resourceCreator; }
        boolean isInStock() { return inStock; }

        void checkOut() throws Exception {
            if (!inStock) {
                throw new Exception("Resource already borrowed: " + this.resourceTitle);
            }
            inStock = false;
        }

        void checkIn() {
            inStock = true;
        }

        double computeFine(int overdueDays, double ratePerDay) {
            return overdueDays * ratePerDay;
        }

        abstract void showInfo();
    }

    /* Interface for playable items */
    public interface Playable {
        void previewAudio();
    }

    /* PrintedBook Class */
    class PrintedBook extends Resource {
        private int totalPages;

        PrintedBook(int resourceId, String resourceTitle, String resourceCreator, int totalPages) {
            super(resourceId, resourceTitle, resourceCreator);
            this.totalPages = totalPages;
        }

        int getTotalPages() {
            return this.totalPages;
        }

        @Override
        void showInfo() {
            System.out.println("Book ID: " + getResourceId());
            System.out.println("Title: " + getResourceTitle());
            System.out.println("Author: " + getResourceCreator());
            System.out.println("Pages: " + getTotalPages());
            System.out.println("Status: " + (isInStock() ? " Available" : " Borrowed"));
        }
    }

    /* SpokenBook Class */
    class SpokenBook extends Resource implements Playable {
        private double lengthInHours;

        SpokenBook(int resourceId, String resourceTitle, String resourceCreator, double lengthInHours) {
            super(resourceId, resourceTitle, resourceCreator);
            this.lengthInHours = lengthInHours;
        }

        double getLengthInHours() {
            return this.lengthInHours;
        }

        @Override
        public void previewAudio() {
            System.out.println("Playing sample audio snippet...");
        }

        @Override
        void showInfo() {
            System.out.println("Audiobook ID: " + getResourceId());
            System.out.println("Title: " + getResourceTitle());
            System.out.println("Narrator: " + getResourceCreator());
            System.out.println("Duration: " + getLengthInHours() + " hours");
            System.out.println("Status: " + (isInStock() ? " Available" : " Borrowed"));
        }
    }

    /* DigitalMagazine Class */
    class DigitalMagazine extends Resource {
        private int editionNumber;

        DigitalMagazine(int resourceId, String resourceTitle, String resourceCreator, int editionNumber) {
            super(resourceId, resourceTitle, resourceCreator);
            this.editionNumber = editionNumber;
        }

        int getEditionNumber() {
            return this.editionNumber;
        }

        public void archiveEdition() {
            System.out.println("Archiving edition " + editionNumber + " of " + getResourceTitle());
        }

        @Override
        void showInfo() {
            System.out.println("Magazine ID: " + getResourceId());
            System.out.println("Title: " + getResourceTitle());
            System.out.println("Editor: " + getResourceCreator());
            System.out.println("Edition: " + getEditionNumber());
            System.out.println("Status: " + (isInStock() ? " Available" : " Borrowed"));
        }
    }

    /* Catalog Class */
    class Catalog {
        Map<Integer, Resource> resources = new HashMap<>();
        Map<Integer, Double> fineLedger = new HashMap<>();

        void addResource(Resource resource) {
            int id = resource.getResourceId();
            resources.put(id, resource);
        }

        void borrowResource(int resourceId) {
            Resource resource = resources.get(resourceId);

            if (resource != null) {
                try {
                    resource.checkOut();
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
            } else {
                System.out.println("Resource not found.");
            }
        }

        void returnResource(int resourceId, int overdueDays, int fineRate) {
            Resource resource = resources.get(resourceId);

            if (resource != null) {
                resource.checkIn();
                double pendingFine = resource.computeFine(overdueDays, fineRate);
                fineLedger.put(resourceId, pendingFine);
                System.out.println("Returned: " + resource.getResourceTitle() + ", Fine: " + pendingFine);
            } else {
                System.out.println("Resource not found.");
            }
        }

        void filterByType(Class<?> type) {
            System.out.println("Listing " + type.getSimpleName() + ":");
            for (Resource resource : resources.values()) {
                if (type.isInstance(resource)) {
                    resource.showInfo();
                    System.out.println("---------------------");
                }
            }
        }
    }

    public static void main(String[] args) {
        LibraryManagement app = new LibraryManagement();
        Catalog catalog = app.new Catalog();

        PrintedBook book = app.new PrintedBook(1, "Mastering Java", "James Gosling", 550);
        SpokenBook audioBook = app.new SpokenBook(2, "Sherlock Holmes", "Arthur Conan Doyle", 7.2);
        DigitalMagazine magazine = app.new DigitalMagazine(3, "Tech World", "Sophia Clark", 45);

        catalog.addResource(book);
        catalog.addResource(audioBook);
        catalog.addResource(magazine);

        catalog.borrowResource(1);
        catalog.returnResource(1, 2, 10);

        audioBook.previewAudio();
        magazine.archiveEdition();

        catalog.filterByType(PrintedBook.class);
        catalog.filterByType(SpokenBook.class);
        catalog.filterByType(DigitalMagazine.class);
    }
}
// this is my file
