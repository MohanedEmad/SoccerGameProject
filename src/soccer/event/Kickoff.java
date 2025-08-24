package soccer.event;

import soccer.play.Team;
public class Kickoff extends GameEvent{
    public Kickoff(Team team, int minute){
        super(team, null, minute);
    }
    @Override
    public String getEventName() { return "Kickoff"; }
}
