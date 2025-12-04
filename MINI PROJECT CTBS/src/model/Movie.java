package model;

public class Movie {
    private  int id;
    private  String title;
    private String language;
    private  int durationmin;
    private String Certification;

    public  Movie(){}
    public Movie (String title,String language,int durationmin,String certification){
        this.title=title;
        this.language=language;
        this.durationMin=durationMin;
        this.certification=certification;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public int getDurationMin() {
        return durationMin;
    }

    public void setDurationMin(int durationMin) {
        this.durationMin = durationMin;
    }

    public String getCertification() {
        return Certification;
    }

    public void setCertification(String certification) {
        Certification = certification;
    }
    @Override
    public  String toString(){
        return "Movie{id="+ id + ", title='" + title + "', language='" + language +
                "', duration=" + durationMin + "min, cert='" + certification + "'}";
    }
}
