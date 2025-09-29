public abstract class Cricket implements iCricket {
    String batsmanName;
    String stadiumName;
    int totalRunsScored;
    public Cricket(String batsmanName,String stadiumName, int totalRunsScored) {
        this.batsmanName = batmansName;
        this.stadiumName = stadiumName;
        this.totalRunsScored = totalRunsScored;
    }
    @Override
    public String getBatmansName(){
        return batmansName;
    }
    @Override
    public String getStadiumName(){
        return stadiumName;
    }

    @Override
    public int getTotalRunsScored(){

        return totalRunsScored;
    }

}
