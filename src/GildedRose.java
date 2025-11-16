public class GildedRose {
    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (int i = 0; i < items.length; i++) {
            Item item = items[i];

            updateQualityBeforeSellIn(item);
            updateSellIn(item);
            updateQualityAfterSellIn(item);
            ensureQualityBounds(item);
        }
    }

    // Extração dos métodos da função principal para acabar com o code smell 2 (Método Longo)
    private void updateQualityBeforeSellIn(Item item) {
        if (!isSpecialItem(item)) {
            degradeNormalItem(item);
        } else {
            improveSpecialItem(item);
        }
    }

    private boolean isSpecialItem(Item item) {
        return item.name.equals("Aged Brie")
                || item.name.equals("Backstage passes to a TAFKAL80ETC concert")
                || item.name.equals("Conjured Mana Cake")
                || item.name.equals("Eternal Artifact");
    }

    private void degradeNormalItem(Item item) {
        if (item.quality > 0 && !isSulfuras(item)) {
            item.quality -= 1;

            if (isPerishable(item)) {
                item.quality -= 1;
            }
        }
    }

    private void improveSpecialItem(Item item) {
        if (item.quality < 50) {
            item.quality += 1;

            if (isBackstage(item)) {
                if (item.sellIn < 11 && item.quality < 50) item.quality++;
                if (item.sellIn < 6 && item.quality < 50) item.quality++;
            } else if (isConjured(item)) {
                item.quality += 1; // lógica original mantida
            } else if (isEternal(item)) {
                if (item.sellIn % 2 == 0)
                    item.quality += 1;
            }
        }
    }

    private void updateSellIn(Item item) {
        if (!isSulfuras(item) && !isEternal(item)) {
            item.sellIn--;
        }
    }

    private void updateQualityAfterSellIn(Item item) {
        if (item.sellIn >= 0) return;

        if (!item.name.equals("Aged Brie")) {
            if (!isBackstage(item)) {
                degradeAfterExpired(item);
            } else {
                item.quality = 0;
            }
        } else {
            if (item.quality < 50) item.quality++;
        }

        if (isEternal(item) && item.quality < 50) {
            item.quality++;
        }
    }

    private void degradeAfterExpired(Item item) {
        if (item.quality <= 0 || isSulfuras(item)) return;

        item.quality--;

        if (isConjured(item)) item.quality--;
        if (isPerishable(item)) item.quality -= 2;
    }

    private void ensureQualityBounds(Item item) {
        if (!isSulfuras(item) && item.quality > 50) item.quality = 50;
        if (item.quality < 0) item.quality = 0;
    }

    private boolean isSulfuras(Item item) {
        return item.name.equals("Sulfuras, Hand of Ragnaros");
    }

    private boolean isBackstage(Item item) {
        return item.name.equals("Backstage passes to a TAFKAL80ETC concert");
    }

    private boolean isConjured(Item item) {
        return item.name.equals("Conjured Mana Cake");
    }

    private boolean isEternal(Item item) {
        return item.name.equals("Eternal Artifact");
    }

    private boolean isPerishable(Item item) {
        return item.name.contains("Perishable");
    }
}
