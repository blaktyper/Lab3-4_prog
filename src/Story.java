import entities.people.SevenAndHalf;
import entities.creatures.Grasshopper;
import enums.*;
import exceptions.*;
import records.WeatherCondition;

public class Story {
    public static void main(String[] args) {
        java.util.Random rnd = new java.util.Random();

        SevenAndHalf sah = new SevenAndHalf("Семь с половиной", Location.FIELD, Skills.STAY);
        Grasshopper hopper = new Grasshopper("Кузнечик", Location.FIELD, Skills.STAY);
        WeatherCondition weather = new WeatherCondition("Утренняя роса", rnd.nextBoolean());

        System.out.println("Два спутника вышли на " + Location.FIELD.getTitle());

        try {
            sah.addItem(Item.NET);


            if (rnd.nextBoolean()) {
                sah.addItem(Item.FLASK);
                System.out.println(sah.getName() + " несет сачок и флягу.");
            } else {
                sah.setStat(Stat.THIRST);
                System.out.println("Фляга пуста! " + sah.getName() + " мучается от жажды.");
            }

            System.out.println("\nОни находят трухлявый пень.");
            sah.move(Location.STUMP);
            hopper.move(Location.STUMP);

            if (weather.isWet()) {
                throw new StoryException("Блокнот намок! Спор прерван.");
            }

            System.out.println(sah.getName() + " кладет на пень блокнот.");
            hopper.addItem(Item.MAGNIFIER);

            sah.performRole();
            hopper.performRole();

            System.out.println("\n" + sah.getName() + ": «Прекрати искать изъяны, иначе станем пнями!»");


            if (rnd.nextFloat() < 0.3) {
                throw new InvalidActionException("Кузнечик не убрал лупу.");
            }

            sah.setStat(Stat.NORMAL);
            System.out.println("** УГРОЗА МИНОВАЛА **");

        } catch (StoryException e) {
            System.out.println(e.getMessage());
        } catch (InvalidActionException e) {
            System.out.println(e.getMessage());
            sah.setStat(Stat.TRANSFORMED);
            hopper.setStat(Stat.TRANSFORMED);
            System.out.println("** ГЕРОИ СТАЛИ ТРУХЛЯВЫМИ ПНЯМИ **");
        } finally {
            System.out.println("\nКонец истории.");
        }
    }
}