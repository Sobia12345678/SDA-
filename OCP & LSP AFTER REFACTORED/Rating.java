import java.util.ArrayList;

public class Rating {
    private ArrayList<Integer> ratings = new ArrayList<>();
    private int totalStars = 0;
    
    public void addRating(int stars) {
        if(stars >= 1 && stars <= 5) {
            ratings.add(stars);
            totalStars += stars;
        } else {
            System.out.println("Rating must be between 1 and 5 stars");
        }
    }
    
    public double getAverageRating() {
        if(ratings.isEmpty()) return 0;
        return (double) totalStars / ratings.size();
    }
    
    public int getNumberOfRatings() {
        return ratings.size();
    }
    
    public String getStarDisplay() {
        double avg = getAverageRating();
        int fullStars = (int) avg;
        StringBuilder stars = new StringBuilder();
        
        // Add full stars
        for(int i = 0; i < fullStars; i++) {
            stars.append("★");
        }
        
        // Add half star if needed
        if(avg - fullStars >= 0.5) {
            stars.append("½");
        }
        
        // Add empty stars
        int emptyStars = 5 - fullStars - (avg - fullStars >= 0.5 ? 1 : 0);
        for(int i = 0; i < emptyStars; i++) {
            stars.append("☆");
        }
        
        return stars.toString() + " (" + String.format("%.1f", avg) + "/5 from " + ratings.size() + " reviews)";
    }
    
    public String getSimpleRating() {
        if(ratings.isEmpty()) return "No ratings yet";
        return String.format("%.1f", getAverageRating()) + "/5 (" + ratings.size() + " reviews)";
    }
    
    public ArrayList<Integer> getAllRatings() {
        return new ArrayList<>(ratings);
    }
    
    public int getTotalStars() {
        return totalStars;
    }
}