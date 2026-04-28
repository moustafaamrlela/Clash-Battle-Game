
import java.util.Scanner;
import java.util.Random;

public class Main {
    static int blood; // صحة البطل (دمه)
    static int level = 1; // ليفل البطل
    static int EXP = 0; // نقط الخبرة
    static int attack; // قوة الضربة

    // رسمة عين الوحش اللي بتظهرلك لما المعركة تبدأ
    public static void monsterEyes() {
        System.out.println("     _______                 _______    ");
        System.out.println("    /   ___  \\               /  ___   \\   ");
        System.out.println("   /   / @ \\  \\             /  / @ \\   \\  ");
        System.out.println("  |    \\___/   |           |   \\___/    | ");
        System.out.println("   \\           /           \\           /  ");
        System.out.println("    \\_________/             \\_________/   ");
        System.out.println("          YOU CANNOT RUN FROM ME...       ");
    }
    // السيستم المسؤول عن الضرب والتبادل بينك وبين الوحش لحد ما حد يموت
    public static void battlesystem() {
        int monsterHP = 50;
        line();
        System.out.println("--- BATTLE STARTS! ---");
        line();

        while (blood > 0 && monsterHP > 0) {
            monsterHP -= attack; // بتضرب الوحش وتنقص دمه
            System.out.println("You Hit The Monster! Monster HP: " + monsterHP);

            if (monsterHP <= 0) break;

            blood -= 10; // الوحش بيردلك الضربة وينقص دمك
            System.out.println("Monster HitS You! Your Blood: " + blood);
        }

        if (blood > 0) {
            starline();
            System.out.println("You killed the monster!");
            EXP += 20; // بتاخد خبرة لما تقتل الوحش
            starline();
            checklevelup(); // بنشوف كدة الليفل هيزيد ولا لأ
        } else {
            checkgameover(); // لو دمك خلص بننهي اللعبة
        }
    }
    // بتطبع لك حالتك الحالية (دمك، ليفلك، قوتك)
    public static void states() {
        System.out.println("--- Current Stats ---");
        System.out.println("Level: " + level);
        System.out.println("Blood (HP): " + blood);
        System.out.println("Attack: " + attack);
        System.out.println("EXP: " + EXP + "/60");
    }

    // دي اللي بتحدد حظك وأنت بتتمشى (هتقابل وحش ولا هتلاقي مساعدة؟)
    public static void explore() {
        int chance = random();

        if (chance <= 80) { // احتمال كبير تقع في خناقة
            battle();
        } else if (chance > 80 && chance <= 95) { // احتمال صغير تلاقي هيلث
            help();
        } else { // احتمال ضعيف جداً تلاقي الكنز وتفوز
            vectory();
        }
    }

    // لما تلاقي مساعدة بتزود دمك 10 نقط
    public static void help() {
        System.out.println("you find AIDs !");
        blood = blood + 10;
        System.out.println("YOUR BLOOD HAS INCREASED BY 10");
    }

    // هنا بنختار نوع الوحش اللي هتقابله بشكل عشوائي
    public static void battle() {
        Random rand = new Random();
        int rondommonster = rand.nextInt(6) + 1;
        switch (rondommonster) {
            case 1:
                System.out.println("you will fight goblin he is scary.");
                monsterEyes();
                battlesystem();
                break;
            case 2:
                System.out.println("you will fight skeleton he is nervous .");
                monsterEyes();
                battlesystem();
                break;
            case 3:
                System.out.println("you will fight thanos he is massive .");
                monsterEyes();
                battlesystem();
                break;
            case 4:
                System.out.println("you will fight shadow he is angry .");
                monsterEyes();
                battlesystem();
                break;
            case 5:
                System.out.println("you will fight steve hoking he is coward .");
                monsterEyes();
                battlesystem();
                break;
            case 6:
                System.out.println("you will fight ebestin he is bitch .");
                monsterEyes();
                battlesystem();
                break;
            default:
                break;
        }
    }

    // مجرد بتطبع دمك الحالي
    public static void damadge() {
        System.out.println("your blood now =" + blood);
    }

    // لو الـ EXP وصل 60، الليفل بيزيد والقدرات بتعلى
    public static void checklevelup() {
        int expneeded = 60;
        if (EXP >= expneeded) {
            level++;
            EXP -= expneeded;
            blood += 20;
            attack += 5;
            System.out.println("*** LEVEL UP! ***");
            System.out.println("You are now Level " + level + "!");
            System.out.println("Max Health increased (+20) and Attack increased (+5)!");
        }
    }

    // بتشوف لو دمك صفر بتموت وتقفل البرنامج
    public static void checkgameover() {
        if (blood <= 0) { // تعديل بسيط لضمان الدقة لو نزل تحت الصفر
            System.out.println("you are dead , game over");
            exit();
        } else {
            System.out.println("you are alive , keep going");
        }
    }

    // رسالة الفوز الكبيرة لما تخلص الرحلة
    public static void vectory() {
        System.out.println("************************************");
        System.out.println("YOUUUU DID IT ,YOU WIINNN");
        System.out.println("CONGRATULATIONS! You found the artifact!");
        System.out.println("************************************");
        exit();
    }

    // دالة بتطلع رقم عشوائي من 1 لـ 100
    public static int random() {
        Random rand = new Random();
        int randomNumber = rand.nextInt(100) + 1;
        return randomNumber;
    }

    // بنحدد طاقة الهيرو (دم وهجوم) على حسب النوع اللي اختاره اللاعب
    public static int creathero(String name, String category) {
        if (category.equalsIgnoreCase("warrior")) {
            attack = 20;
            blood = 100;
        } else if (category.equalsIgnoreCase("mage")) {
            attack = 30;
            blood = 70;
        } else {
            attack = 25;
            blood = 150;
        }
        return attack;
    }

    // مجرد خط للفصل بين الكلام عشان الشكل
    public static void line() {
        System.out.println("______________________________________________");
    }

    // خط نجوم للفصل عشان الشكل برضه
    public static void starline() {
        System.out.println("******************************");
    }

    // المنيو اللي بتظهر في أول اللعبة خالص
    public static void mainmenu() {
        starline();
        System.out.println("WELCOME TO (CLASH BATTLE)\nSATART YOUR JOUNREY");
        starline();
        System.out.println("1.START\n2.STORY OF CLASH BATLLE\n3.ABOUT HEROS\n4.EXIT\npress(1-->4)");
        starline();
    }

    // رسالة ترحيب باسم اللاعب
    public static void hellow(String playername) {
        System.out.println("welcome to Clash Battle , " + playername);
    }

    // قصة اللعبة
    public static void story() {
        System.out.println("The Legend of the Ethereal Heart..."); // اختصاراً للوقت
    }

    // شرح لكل فئة من الأبطال وقدراتهم
    public static void aboutheros() {
        System.out.println("The Warriors (High Health & Physical Power)..."); // اختصاراً للوقت
    }

    // أمر قفل اللعبة فوراً
    public static void exit() {
        System.exit(0);
    }

    // نقطة بداية البرنامج والتحكم في المنيو واللوب الأساسية للعب
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            while (true) {
            mainmenu();
            int choice = input.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("ENTER YOUR NAME , WARRIOR :");
                    starline();
                    String name = input.next();
                    hellow(name);
                    starline();
                    System.out.println("ENTER YOUR CATEGORY ( warrior , mage , Rogues )");
                    starline();
                    String category = input.next();
                    System.out.println("Great Choise , Now We Are On The Path to Victory");
                    starline();
                    creathero(name, category);
                    random();
                    while (blood >= 0) {
                        line();
                        System.out.println("1.EXPLORE\n2.VIEW STATES\n3.EXIt\npress(1-->3)");
                        line();
                        int nextstep = input.nextInt();
                        if (nextstep == 1) {
                            explore();
                        } else if (nextstep == 2) {
                            states();
                        } else {
                            exit();
                        }
                    }
                    break;
                case 2:
                    story();
                    break;
                case 3:
                    aboutheros();
                    break;
                case 4:
                    exit();
                    break;
                default:
                    break;
            }
   }
        }
    }
}