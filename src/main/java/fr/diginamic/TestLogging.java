package fr.diginamic;

import fr.diginamic.service.AppService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TestLogging {

    private static final Logger MONLOGGER = LoggerFactory.getLogger(TestLogging.class);

    public static void main(String[] args) {
        
        int i = 0;
        while(i < 100){
            System.out.println("Hello World");
            MONLOGGER.info("Je suis un Logger");
            AppService.executer("Oui !");
            i++;
        }

    }

}
