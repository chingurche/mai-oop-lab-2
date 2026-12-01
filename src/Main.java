import ad.AdView;
import ad.creator.AdViewCreator;
import ad.creator.PhotoAdViewCreator;
import ad.creator.VideoAdViewCreator;
import media.*;

import java.io.IOException;
import java.util.List;

public class Main {
    public static void clear() {
        System.out.print("\n".repeat(80));
        System.out.flush();
    }

    public static void splitScreen() {
        System.out.println("____________________________________");
    }

    public static void main(String[] args) throws IOException {
        List<AdViewCreator> creators = List.of(
                new PhotoAdViewCreator(
                        "miratorg.com", "ООО Мираторг", "7701234567", 7,
                        new Photo(), "ФАС бездействует? Вкуснейшее мясо!", new PhotoCloseButton()),
                new VideoAdViewCreator(
                        "smeshnie-ceni.com", "ООО Смешные цены", "7701234565", 5,
                        new Video(), new VideoPlayer(), new VideoSkipButton()),
                new PhotoAdViewCreator(
                        "mts.com", "ООО МТС", "7701234566", 10,
                        new Photo(), "Сим-карты по скидке 50%!", new PhotoCloseButton())
        );

        clear();
        for (;;) {
            splitScreen();
            System.out.print("Нажмите enter чтобы посмотреть рекламу");
            if (System.in.read() != '\n') break;
            clear();
            for (AdViewCreator creator : creators) {
                splitScreen();
                AdView adView;

                try {
                    adView = creator.Create();
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                    continue;
                }

                adView.DisplayAll();
            }
        }
    }
}