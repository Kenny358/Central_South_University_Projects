package weatherP;

public class WeatherInfo {
    private String code;
    private String updateTime;
    private String temp;  // 举例：温度属性，你需要根据实际 JSON 结构添加其他属性

    // 添加相应的 getter 和 setter 方法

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

    public String getTemp() {
        return temp;
    }

    public void setTemp(String temp) {
        this.temp = temp;
    }
}
