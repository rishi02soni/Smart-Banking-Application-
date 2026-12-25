
package in.strikes;

import in.strikes.config.AppConfig;
import in.strikes.ui.BankingConsole;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    static void main(String[] args) {

        System.out.println("Project Started");

//        var appContext = new ClassPathXmlApplicationContext("app.xml");
        
        var appContext = new AnnotationConfigApplicationContext(AppConfig.class);

        BankingConsole bankingConsole =
                appContext.getBean("bankingConsole", BankingConsole.class);

        bankingConsole.start();

        appContext.close();
    }
}
