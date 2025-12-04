package model;

import java.sql.Timestamp;

public class Show {
    private  int id;
    private  int movieId;
    private  int auditoriumId;
    private Timestamp showTime;
    private  Timestamp endTime;
    public Show(){
        public Show(int moviId,int auditoriumId,timestamp showTime,Timestamp endTime){
            this.movieId=moviId;
            this.auditoriumId=auditoriumId;
            this.showTime=showTime;
            this.endTime=endTime;
        }
        public int getId(){return id;}
        public void setId(int id){this.id=id;}
        public int getMovieId() { return movieId; }
        public int getAuditoriumId() { return auditoriumId; }
        public Timestamp getShowTime() { return showTime; }
        public Timestamp getEndTime() { return endTime; }

    }
}
