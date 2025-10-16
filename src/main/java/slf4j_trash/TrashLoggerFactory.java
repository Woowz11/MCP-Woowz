package slf4j_trash;

import org.slf4j.ILoggerFactory;
import org.slf4j.Logger;

import java.util.concurrent.ConcurrentHashMap;

public class TrashLoggerFactory implements ILoggerFactory {
    private final ConcurrentHashMap<String, Logger> cache = new ConcurrentHashMap<>();

    @Override
    public Logger getLogger(String name) {
        return cache.computeIfAbsent(name, TrashLogger::new);
    }
}
