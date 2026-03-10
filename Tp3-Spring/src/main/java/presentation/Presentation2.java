package presentation;

import metier.IMetier;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import config.PropertyDrivenConfig;

@Configuration
@ComponentScan(basePackages = {"dao", "metier", "config"})
public class Presentation2 {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(Presentation2.class, PropertyDrivenConfig.class);

        IMetier metier = context.getBean("metier", IMetier.class);
        System.out.println("Résultat = " + metier.calcul());

        context.close();
    }
}