package weatherP;

import java.util.Date;
import java.util.HashMap;

public class WeatherQueryResultByLocationAndNow {
    private String code;
    private String updateTime;
    private String fxLink;

    private HashMap<String,String[]> refer;

    private HashMap<String,String> now;

    public WeatherQueryResultByLocationAndNow() {
    }

    @Override
    public String toString() {
        return "WeatherQueryResultByLocationAndNow{" +
                "code='" + code + '\'' +
                ", updateTime=" + updateTime +
                ", fxLink='" + fxLink + '\'' +
                ", refer=" + refer +
                ", now=" + now +
                '}';
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }

    public String getFxLink() {
        return fxLink;
    }

    public void setFxLink(String fxLink) {
        this.fxLink = fxLink;
    }

    public HashMap<String, String[]> getRefer() {
        return refer;
    }

    public void setRefer(HashMap<String, String[]> refer) {
        this.refer = refer;
    }

    public HashMap<String, String> getNow() {
        return now;
    }

    public void setNow(HashMap<String, String> now) {
        this.now = now;
    }
}

