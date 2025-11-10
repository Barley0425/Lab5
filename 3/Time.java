interface TimeUnit {
    long getMilliseconds();
    long getSeconds();
    long getMinutes();
    long getHours(); // добавляем новый метод
}

class Milliseconds implements TimeUnit { //implements - мы типа "обещаем", что этот класс будет полностью соответствовать шаблону нашего интерфейса
    private final long value;

    public Milliseconds(long value) {
        this.value = value;
    }

    @Override
    public long getMilliseconds() {
        return value;
    }

    @Override
    public long getSeconds() {
        return value / 1000;
    }

    @Override
    public long getMinutes() {
        return value / 1000 / 60;
    }

    @Override
    public long getHours() {
        return value / 1000 / 60 / 60;
    }

    @Override
    public String toString() {
        return value + " ms";
    }
}

class Seconds implements TimeUnit {
    private final long value;

    public Seconds(long value) {
        this.value = value;
    }

    @Override
    public long getMilliseconds() {
        return value * 1000;
    }

    @Override
    public long getSeconds() {
        return value;
    }

    @Override
    public long getMinutes() {
        return value / 60;
    }

    @Override
    public long getHours() {
        return value / 60 / 60;
    }

    @Override
    public String toString() {
        return value + " sec";
    }
}

class Minutes implements TimeUnit {
    private final long value;

    public Minutes(long value) {
        this.value = value;
    }

    @Override
    public long getMilliseconds() {
        return value * 60 * 1000;
    }

    @Override
    public long getSeconds() {
        return value * 60;
    }

    @Override
    public long getMinutes() {
        return value;
    }

    @Override
    public long getHours() {
        return value / 60;
    }

    @Override
    public String toString() {
        return value + " min";
    }
}

class Hours implements TimeUnit {
    private final long value;

    public Hours(long value) {
        this.value = value;
    }

    @Override
    public long getMilliseconds() {
        return value * 60 * 60 * 1000;
    }

    @Override
    public long getSeconds() {
        return value * 60 * 60;
    }

    @Override
    public long getMinutes() {
        return value * 60;
    }

    @Override
    public long getHours() {
        return value;
    }

    @Override
    public String toString() {
        return value + " h";
    }
}

//мы берём время в любом состоянии t из TimeUnit, а он универсально к нему подходит и возвращает, что просят
class TimeUnitUtils {
    public static Milliseconds toMilliseconds(TimeUnit t) {
        return new Milliseconds(t.getMilliseconds());
    }

    public static Seconds toSeconds(TimeUnit t) {
        return new Seconds(t.getSeconds());
    }

    public static Minutes toMinutes(TimeUnit t) {
        return new Minutes(t.getMinutes());
    }

    public static Hours toHours(TimeUnit t) {
        return new Hours(t.getHours());
    }
}

public class Time {
    public static void main(String[] args) {
        Milliseconds ms = new Milliseconds(7200000);
        Seconds s = new Seconds(3600);
        Minutes m = new Minutes(120);
        Hours h = new Hours(2);

        System.out.println("ms as hours: " + ms.getHours());
        System.out.println("seconds as hours: " + s.getHours());
        System.out.println("minutes as hours: " + m.getHours());
        System.out.println("hours: " + h.getHours());

        System.out.println("120 minutes into ms: " + TimeUnitUtils.toMilliseconds(m));
        System.out.println("2 hours into seconds: " + TimeUnitUtils.toSeconds(h));
        System.out.println("3600 seconds into hours: " + TimeUnitUtils.toHours(s));
    }
}