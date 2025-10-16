package woowz.mcp.step;

import woowz.exception.MCPException;
import woowz.lib.Logger;

/**
 * Превращение в промежуточное представление (IR)
 */
public class Transformation {
    public static void Start(){
        try{
            Logger.Info("Начало трансформации!");



            Logger.Info("Конец трансформации!");
        }catch(Exception e){
            throw new MCPException("Произошла ошибка при трансформации!", e);
        }
    }
}
