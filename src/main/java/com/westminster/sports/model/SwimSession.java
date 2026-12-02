package com.westminster.sports.model;

public class SwimSession extends Activity {
    private boolean adultsOnly;
    public SwimSession (){
        super();
    }
    public boolean isAdultsOnly(){
        return adultsOnly;
    }
    public SwimSession(Long id, String name, int durationMinutes, boolean adultsOnly){
        super(id,name,durationMinutes);
        this.adultsOnly = adultsOnly;
    }
    @Override
    public String getSummary() {
        String ageGroup  = adultsOnly ? "adults Only" : "all age groups";
        return "Swim: " + getName() + " , " + ageGroup + " (" + getDurationMinutes() + " min)";
    }
}
