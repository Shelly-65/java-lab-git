public class Main {

    public static void main(String[] args) {
        System.out.println("软件工程课内实验一");
        newFeature();
    }

    // 显示项目版本信息和当前日期
    public static void newFeature() {
        System.out.println("新增功能：显示项目版本信息");
        System.out.println("项目版本：v1.0.1");
        System.out.println("当前日期：" + java.time.LocalDate.now());
    }
}