package woowz.exception;

import woowz.lib.exception.WLException;

public class MCPException extends WLException {
    public MCPException(String Message, Exception e){ super(Message, e); }
    public MCPException(String Message             ){ super(Message   ); }
}
