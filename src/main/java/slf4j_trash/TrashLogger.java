package slf4j_trash;

import org.slf4j.Logger;
import org.slf4j.Marker;

public class TrashLogger implements Logger {
    private final String name;

    public TrashLogger(String name) {
        this.name = name;
    }

    @Override public String getName() { return name; }

    @Override public void info(String msg) {  woowz.lib.Logger.Info("[" + name + "] " + msg); }

    @Override
    public void info(String s, Object o) {

    }

    @Override
    public void info(String s, Object o, Object o1) {

    }

    @Override
    public void info(String s, Object... objects) {

    }

    @Override public void error(String msg) { woowz.lib.Logger.Error("[" + name + "] " + msg); }

    @Override
    public void error(String s, Object o) {

    }

    @Override
    public void error(String s, Object o, Object o1) {

    }

    @Override
    public void error(String s, Object... objects) {

    }

    @Override public void debug(String msg) { woowz.lib.Logger.Info("[" + name + "] " + msg); }

    @Override
    public void debug(String s, Object o) {

    }

    @Override
    public void debug(String s, Object o, Object o1) {

    }

    @Override
    public void debug(String s, Object... objects) {

    }

    @Override public void warn(String msg) { woowz.lib.Logger.Info("[" + name + "] " + msg); }

    @Override
    public void warn(String s, Object o) {

    }

    @Override
    public void warn(String s, Object... objects) {

    }

    @Override
    public void warn(String s, Object o, Object o1) {

    }

    @Override public void trace(String msg) { woowz.lib.Logger.Info("[" + name + "] " + msg); }

    @Override
    public void trace(String s, Object o) {

    }

    @Override
    public void trace(String s, Object o, Object o1) {

    }

    @Override
    public void trace(String s, Object... objects) {

    }

    // Остальные методы просто игнорируем для краткости:
    @Override public boolean isInfoEnabled() { return true; }
    @Override public boolean isErrorEnabled() { return true; }
    @Override public boolean isDebugEnabled() { return true; }
    @Override public boolean isWarnEnabled() { return true; }
    @Override public boolean isTraceEnabled() { return true; }

    // Методы с Throwable или форматами
    @Override public void info(String msg, Throwable t) { woowz.lib.Logger.Info(msg, t); }

    @Override
    public boolean isInfoEnabled(Marker marker) {
        return false;
    }

    @Override public void error(String msg, Throwable t) { woowz.lib.Logger.Error(msg, t); }

    @Override
    public boolean isErrorEnabled(Marker marker) {
        return false;
    }

    @Override public void debug(String msg, Throwable t) { woowz.lib.Logger.Info(msg, t); }

    @Override
    public boolean isDebugEnabled(Marker marker) {
        return false;
    }

    @Override public void warn(String msg, Throwable t) { woowz.lib.Logger.Info(msg, t); }

    @Override
    public boolean isWarnEnabled(Marker marker) {
        return false;
    }

    @Override public void trace(String msg, Throwable t) { woowz.lib.Logger.Info(msg, t); }

    @Override
    public boolean isTraceEnabled(Marker marker) {
        return false;
    }

    // Остальные — пустые
    @Override public void info(Marker marker, String msg) {}

    @Override
    public void info(Marker marker, String s, Object o) {

    }

    @Override
    public void info(Marker marker, String s, Object o, Object o1) {

    }

    @Override
    public void info(Marker marker, String s, Object... objects) {

    }

    @Override
    public void info(Marker marker, String s, Throwable throwable) {

    }

    @Override public void error(Marker marker, String msg) {}

    @Override
    public void error(Marker marker, String s, Object o) {

    }

    @Override
    public void error(Marker marker, String s, Object o, Object o1) {

    }

    @Override
    public void error(Marker marker, String s, Object... objects) {

    }

    @Override
    public void error(Marker marker, String s, Throwable throwable) {

    }

    @Override public void debug(Marker marker, String msg) {}

    @Override
    public void debug(Marker marker, String s, Object o) {

    }

    @Override
    public void debug(Marker marker, String s, Object o, Object o1) {

    }

    @Override
    public void debug(Marker marker, String s, Object... objects) {

    }

    @Override
    public void debug(Marker marker, String s, Throwable throwable) {

    }

    @Override public void warn(Marker marker, String msg) {}

    @Override
    public void warn(Marker marker, String s, Object o) {

    }

    @Override
    public void warn(Marker marker, String s, Object o, Object o1) {

    }

    @Override
    public void warn(Marker marker, String s, Object... objects) {

    }

    @Override
    public void warn(Marker marker, String s, Throwable throwable) {

    }

    @Override public void trace(Marker marker, String msg) {}

    @Override
    public void trace(Marker marker, String s, Object o) {

    }

    @Override
    public void trace(Marker marker, String s, Object o, Object o1) {

    }

    @Override
    public void trace(Marker marker, String s, Object... objects) {

    }

    @Override
    public void trace(Marker marker, String s, Throwable throwable) {

    }
}
