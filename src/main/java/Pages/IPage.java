package Pages;

public interface IPage {
    public boolean clickElement(String text) throws Exception;

    public boolean enterValue(String value, String place) throws Exception;
}
