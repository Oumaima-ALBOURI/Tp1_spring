

package presentation;

import dao.IDao;
import metier.IMetier;

import java.io.File;
import java.lang.reflect.Method;
import java.util.Scanner;

public class Presentation2 {

    public static void main(String[] args) throws Exception {

        // Lecture du fichier de configuration
        File file = new File("config.txt");
        System.out.println("Fichier : " + file.getAbsolutePath());

        Scanner scanner = new Scanner(file);

        // Vérification de la première ligne
        if (!scanner.hasNextLine()) {
            System.out.println("Le fichier config.txt est vide !");
            scanner.close();
            return;
        }

        // Lecture du nom de la classe DAO
        String daoClassName = scanner.nextLine();
        System.out.println("DAO : " + daoClassName);

        // Chargement de la classe DAO par réflexion
        Class<?> cDao = Class.forName(daoClassName);
        IDao dao = (IDao) cDao.getDeclaredConstructor().newInstance();

        // Vérification de la deuxième ligne
        if (!scanner.hasNextLine()) {
            System.out.println("Il manque le nom de la classe Metier !");
            scanner.close();
            return;
        }

        // Lecture du nom de la classe Metier
        String metierClassName = scanner.nextLine();
        System.out.println("Metier : " + metierClassName);

        // Chargement de la classe Metier par réflexion
        Class<?> cMetier = Class.forName(metierClassName);
        IMetier metier = (IMetier) cMetier.getDeclaredConstructor().newInstance();

        // Injection de la DAO dans Metier par réflexion
        Method setDaoMethod = cMetier.getMethod("setDao", IDao.class);
        setDaoMethod.invoke(metier, dao);

        // Calcul et affichage du résultat
        System.out.println("Résultats = " + metier.calcul());

        scanner.close();
    }
}
