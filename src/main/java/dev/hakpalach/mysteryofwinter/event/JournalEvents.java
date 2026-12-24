package dev.hakpalach.mysteryofwinter.event;

import dev.hakpalach.mysteryofwinter.TheMysteryOfWinter;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.List;

@Mod.EventBusSubscriber(modid = TheMysteryOfWinter.MOD_ID)
public final class JournalEvents {
    private static final String GIVEN_KEY = "mysteryofwinter_journal_given";
    private JournalEvents() {}

    @SubscribeEvent
    public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        CompoundTag data = player.getPersistentData();
        if (data.getBoolean(GIVEN_KEY)) return;
        ItemStack journal = createJournal();
        if (!player.getInventory().add(journal)) player.drop(journal, false);
        data.putBoolean(GIVEN_KEY, true);
    }

    private static ItemStack createJournal() {
        ItemStack book = new ItemStack(Items.WRITTEN_BOOK);
        CompoundTag tag = book.getOrCreateTag();
        tag.putString("title", "Дневник исследователя");
        tag.putString("author", "Экспедиционный архив");
        tag.putBoolean("resolved", true);
        ListTag pages = new ListTag();
        List<String> textPages = List.of(
            "{\"text\":\"THE MYSTERY OF WINTER\\n\\nДНЕВНИК ИССЛЕДОВАТЕЛЯ\\n\\nВаша задача — найти двадцать заброшенных домов, изучить истории их бывших жильцов и сфотографировать каждый дом с помощью камеры Exposure. У каждого места своя история. Осматривайте комнаты и читайте оставленные записи.\"}",
            "{\"text\":\"АРХИВ ИССЛЕДОВАНИЙ\\n\\n01. Дом лесника — Тайга\\n02. Дом часовщика — Равнины\\n03. Дом рыбака — Берег реки\\n04. Горное убежище — Ветреные холмы\\n05. Хижина ботаника — Болото\\n06. Снежная почтовая станция — Снежная тайга\\n07. Дом пастуха — Луга\\n08. Коттедж картографа — Лес\\n09. Гончарная мастерская — Равнины\\n10. Дом смотрителя маяка — Каменистый берег\"}",
            "{\"text\":\"АРХИВ ИССЛЕДОВАНИЙ\\n\\n11. Дом портного — Старый лес\\n12. Жильё железнодорожника — Лесная опушка\\n13. Пасека — Цветочный лес\\n14. Дом мельника — Равнины\\n15. Станция наблюдателя снега — Снежные равнины\\n16. Дом резчика по дереву — Берёзовый лес\\n17. Постоялый двор — Лесная дорога\\n18. Дом садовника — Цветочный лес\\n19. Дом наблюдателя скал — Каменистые вершины\\n20. Зимний семейный дом — Снежная тайга\\n\\nУдачи в экспедиции!\"}"
        );
        for (String page : textPages) pages.add(StringTag.valueOf(page));
        tag.put("pages", pages);
        return book;
    }
}
