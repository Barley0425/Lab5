import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Logger {

    public enum Level {
        DEBUG, INFO, WARNING, ERROR
    }

    private final String name;
    private Level level = Level.DEBUG;
    private static final List<Logger> allLoggers = new ArrayList<>();

    private Logger(String name) {
        this.name = name;
    }

    public static Logger getLogger(String name) {
        // ищем логгер с таким же именем
        for (Logger logger : allLoggers) {
            if (logger.name.equals(name)) {
                return logger;
            }
        }

        // если не нашли - создаём новый
        Logger newLogger = new Logger(name);
        allLoggers.add(newLogger);
        return newLogger;
    }

    public String getName() {
        return name;
    }

    public void setLevel(Level level) {
        this.level = level;
    }

    public Level getLevel() {
        return level;
    }

    private void printMessage(Level msgLevel, String message) {
        //если уровень сообщения < info (т.е. debug), то его не выводим
        if (msgLevel.ordinal() < level.ordinal()) {
            return;
        }
        Date date = new Date();
        SimpleDateFormat dfDate = new SimpleDateFormat("yyyy.MM.dd");
        SimpleDateFormat dfTime = new SimpleDateFormat("HH:mm:ss");
        String s = "[" + msgLevel + "] " + dfDate.format(date) + " " + dfTime.format(date) + " " + name + " - " + message;
        System.out.println(s);
    }

    public void log(Level lvl, String message) {
        printMessage(lvl, message);
    }

    public void log(Level lvl, String format, Object... args) {
        printMessage(lvl, String.format(format, args));
    }

    public void debug(String message) {
        printMessage(Level.DEBUG, message);
    }

    public void debug(String format, Object... args) {
        printMessage(Level.DEBUG, String.format(format, args));
    }

    public void info(String message) {
        printMessage(Level.INFO, message);
    }

    public void info(String format, Object... args) {
        printMessage(Level.INFO, String.format(format, args));
    }

    public void warning(String message) {
        printMessage(Level.WARNING, message);
    }

    public void warning(String format, Object... args) {
        printMessage(Level.WARNING, String.format(format, args));
    }

    public void error(String message) {
        printMessage(Level.ERROR, message);
    }

    public void error(String format, Object... args) {
        printMessage(Level.ERROR, String.format(format, args));
    }

    // тест
    public static void main(String[] args) {
        Logger log1 = Logger.getLogger("test");
        Logger log2 = Logger.getLogger("test");

        System.out.println(log1 == log2); // должно быть true

        log1.setLevel(Level.INFO);
        log1.debug("DO NOT SHOW THIS");
        log1.info("HELLO WORLD");
        log1.warning("W A R N I N G!");
        log1.error("Error 404");
    }
}