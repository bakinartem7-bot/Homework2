//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println( "Задача №1");
        byte a = 10;
        short b = 1000;
        int c = 1000000;
        long d = 10000000000L;
        float f = 12.34f;
        double p = 3.14789456123;
        System.out.println("Значение переменной а с типом byte равно " + a);
        System.out.println("Значение переменной b с типом short равно " + b);
        System.out.println("Значение переменной c с типом int равно " + c);
        System.out.println("Значение переменной d с типом long равно " + d);
        System.out.println("Значение переменной f с типом float равно " + f);
        System.out.println("Значение переменной p с типом double равно " + p);

        System.out.println();
        System.out.println(" Задача №2");
        byte a1 = 67;
        short c1 = 569;
        short c2 = -159;
        short c3 = 27897;
        long b1 = 987678965549L;
        float f1 = 27.12f;
        float f2 = 2.786f;

        System.out.println();
        System.out.println("Задача №3");
        byte lp = 23;
        byte as = 27;
        byte ea= 30;
        short paper = 480;
        short numberOfStudent = (short) (lp + as + ea);
        byte result = (byte) (paper/numberOfStudent);
        System.out.println("На каждого ученика расчитано " + result + " листов бумаги.");

        System.out.println();
        System.out.println("Задача №4");
        byte bottle = 16;
        byte time = 2;
        byte minute = 20;
        byte day = 24;
        byte threeDays = 3;
        byte month = 1;
        byte bottleTime = (byte) (bottle/time);//количество бутылок в минуту
        short minute20 =(short) (bottleTime * minute);
        System.out.println("За " + minute + " минут машина произвела " + minute20 + " штук бутылок.");
        short dayMinute = (short) (day * 60);
        short dayBottle = (short) (dayMinute * bottleTime);
        System.out.println("За один день машина произвела " + dayBottle + " бутылок");
        int ThDayBottle = dayBottle * 3;
        System.out.println("За " + threeDays + " дня машина произвела " + ThDayBottle + " бутылок");
        byte mounthDay = (byte) (month * 30);
        int mounthBottle = mounthDay * dayBottle;
        System.out.println("За " + month + " месяц машина произвела " + mounthBottle + " бутылок");


        System.out.println();
        System.out.println("Задача №5");
        byte paintCans = 120;
        byte white = 2;
        byte brown = 4;
        byte cansClass = (byte) (white + brown); // банок на класс
        byte classes = (byte) (paintCans / cansClass); // количество классов
        byte cansWhite = (byte) (classes * white);
        byte cansBrown = (byte) (classes * brown);
        System.out.println("в школе где " + classes + " классов, нужно " + cansWhite + " банок белой краски и " + cansBrown + " банок коричневой краски");

        System.out.println();
        System.out.println("Задача №6");
        short bananas = (short) (5 * 80);
        short milk = (short) (2 * 105);
        short iceCream = (short) (2 *100);
        short egg = (short) (4 * 70);
        int brutto = bananas + milk + iceCream + egg;
        int kg = 1000;
        float netto = brutto / (float) kg;
        System.out.println("Вес завтра ка спортсмена равен " + brutto + " грамм, или " + netto + " килограмм");

        System.out.println();
        System.out.println("Задача №7");
        byte totalWeight = 7;
        float loss250 = 250f / 1000;
        float loss500 = 500f / 1000;
        byte day250 = (byte) (totalWeight / loss250);
        byte day500 = (byte) (totalWeight / loss500);
        byte averageValue = (byte) (day250 + day500);
        byte rst = (byte) (averageValue / 2);
        System.out.println("При потере " + loss250 + " грамм в день, спортсмен потеряет " + totalWeight + " киллограмм за " + day250 + " дней или при потере " + loss500 + " грамм в день, спортсмен потеряет за " + day500 + " дней, среднее значение " + rst + " дней.");

        System.out.println();
        System.out.println("Задача №8");
        int mary = 67760;
        int denis = 83690;
        int kris = 76230;
        int newMary10 = mary / 10;
        int newMary = mary + newMary10;
        int newDenis10 = denis / 10;
        int newDenis = denis + newDenis10;
        int newKris10 = kris / 10;
        int newKris = kris + newKris10;
        int yearMary = mary * 12;
        int yearDenis = denis * 12;
        int yearKris = kris * 12;
        int newYearMary = newMary * 12;
        int newYearDenis = newDenis * 12;
        int newYearKris = newKris *12;
        int resultMary = newYearMary % yearMary;
        int resultDenis = newYearDenis % yearDenis;
        int resultKris = newYearKris % yearKris;
        System.out.println("У Маши с нынешней зарплатой годовой доход составляет " + yearMary + " рублей, после повышения составит " + newYearMary + " рублей, разница составляет " + resultMary + "рублей." );
        System.out.println("У Дениса с нынешней зарплатой годовой доход составляет " + yearDenis + " рублей, после повышения составит " + newYearDenis + " рублей, разница составляет " + resultDenis + "рублей.");
        System.out.println("У Кристины с нынешней зарплатой годовой доход составляет " + yearKris + " рублей, после повышения составит " + newYearKris + " рублей, разница составляет " + resultKris + "рублей.");



    }
}