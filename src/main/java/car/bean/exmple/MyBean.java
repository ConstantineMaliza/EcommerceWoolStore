package car.bean.exmple;

public class MyBean {
    private String userName;

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void ShowUserName() {
        System.out.println("userName" + userName);
    }

    @Override
    public String toString() {
        return  "MyBean{" + "userName=" + userName + '}';
    }


}
