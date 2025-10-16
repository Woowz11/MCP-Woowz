package slf4j_trash;

import org.slf4j.ILoggerFactory;
import org.slf4j.IMarkerFactory;
import org.slf4j.helpers.BasicMarkerFactory;
import org.slf4j.spi.MDCAdapter;
import org.slf4j.spi.SLF4JServiceProvider;
import org.slf4j.helpers.NOPMDCAdapter;

public class TrashSLF4JServiceProvider implements SLF4JServiceProvider {
    private static final String REQUESTED_API_VERSION = "2.0.99"; // обязательное поле

    private final ILoggerFactory loggerFactory = new TrashLoggerFactory();
    private final IMarkerFactory markerFactory = new BasicMarkerFactory();
    private final MDCAdapter mdcAdapter = new NOPMDCAdapter();

    @Override public void initialize() {}

    @Override public ILoggerFactory getLoggerFactory() { return loggerFactory; }

    @Override public IMarkerFactory getMarkerFactory() { return markerFactory; }

    @Override public MDCAdapter getMDCAdapter() { return mdcAdapter; }

    @Override
    public String getRequestedApiVersion() {
        return REQUESTED_API_VERSION;
    }
}
