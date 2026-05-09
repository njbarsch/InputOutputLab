package streaming;

import java.io.IOException;

public class TotallyRandoIOException extends IOException{
    private String description;

    public TotallyRandoIOException(String msg){
        description = msg;
    }

    public String getDescription(){
        return description;
    }
}
