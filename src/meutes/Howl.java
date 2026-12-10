package meutes;

public class Howl {
    private final HowlType type;
    private final Werewolf howler;
    private final Werewolf target;
    private final boolean response;

    public Howl(HowlType type, Werewolf howler, Werewolf target, boolean response) {
        this.type = type;
        this.howler = howler;
        this.target = target;
        this.response = response;
    }

    public HowlType getType() {
        return type;
    }

    public Werewolf getHowler() {
        return howler;
    }

    public Werewolf getTarget() {
        return target;
    }

    public boolean isResponse() {
        return response;
    }

    public void display() {
        System.out.println(howler.getName() + " : a fait un hurlement de type : " + type);
    }
}
