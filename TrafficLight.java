class TrafficLight {
    String color;
    int duration;

    TrafficLight(String color, int duration) {
        this.color = color;
        this.duration = duration;
    }

    void changeColor(String newColor, int newDuration) {
        color = newColor;
        duration = newDuration;
    }

    boolean isRed() {
        return color.equalsIgnoreCase("red");
    }

    boolean isGreen() {
        return color.equalsIgnoreCase("green");
    }

    public static void main(String[] args) {
        TrafficLight t = new TrafficLight("Red", 30);
        System.out.println("Is Red? " + t.isRed());

        t.changeColor("Green", 40);
        System.out.println("Is Green? " + t.isGreen());
    }
}
