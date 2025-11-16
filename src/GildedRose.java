public class GildedRose {

    // removendo a quantidade de strings replicadas
    private static final String AGED_BRIE = "Aged Brie";
    private static final String BACKSTAGE = "Backstage passes to a TAFKAL80ETC concert";
    private static final String CONJURED = "Conjured Mana Cake";
    private static final String ETERNAL = "Eternal Artifact";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";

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

    // Extração dos métodos da função principal para acabar com o code smell (Método Longo)
    private void updateQualityBeforeSellIn(Item item) {
        if (!isSpecialItem(item)) {
            degradeNormalItem(item);
        } else {
            improveSpecialItem(item);
        }
    }

    private boolean isSpecialItem(Item item) {
        return item.getName().equals(AGED_BRIE)
                || item.getName().equals(BACKSTAGE)
                || item.getName().equals(CONJURED)
                || item.getName().equals(ETERNAL);
    }

    private void degradeNormalItem(Item item) {
        if (item.getQuality() > 0 && !isSulfuras(item)) {
            item.setQuality(item.getQuality()-1);

            if (isPerishable(item)) {
                item.setQuality(item.getQuality()-1);
            }
        }
    }

    private void improveSpecialItem(Item item) {
        if (item.getQuality() < 50) {
            item.setQuality(item.getQuality()+1);

            if (isBackstage(item)) {
                if (item.getSellIn() < 11 && item.getQuality() < 50) item.setQuality(item.getQuality()+1);
                if (item.getSellIn() < 6 && item.getQuality() < 50) item.setQuality(item.getQuality()+1);;
            } else if (isConjured(item)) {
                item.setQuality(item.getQuality()+1);
            } else if (isEternal(item)) {
                if (item.getSellIn() % 2 == 0)
                    item.setQuality(item.getQuality()+1);
            }
        }
    }

    private void updateSellIn(Item item) {
        if (!isSulfuras(item) && !isEternal(item)) {
            item.setSellIn(item.getSellIn()-1);
        }
    }

    private void updateQualityAfterSellIn(Item item) {
        if (item.getSellIn() >= 0) return;

        if (!item.getName().equals(AGED_BRIE)) {
            if (!isBackstage(item)) {
                degradeAfterExpired(item);
            } else {
                item.setQuality(0);
            }
        } else {
            if (item.getQuality() < 50) item.setQuality(item.getQuality()+1);
        }

        if (isEternal(item) && item.getQuality() < 50) {
            item.setQuality(item.getQuality()+1);
        }
    }

    private void degradeAfterExpired(Item item) {
        if (item.getQuality() <= 0 || isSulfuras(item)) return;

        item.setQuality(item.getQuality()-1);

        if (isConjured(item)) item.setQuality(item.getQuality()-1);
        if (isPerishable(item))  item.setQuality(item.getQuality()-2);
    }

    private void ensureQualityBounds(Item item) {
        if (!isSulfuras(item) && item.getQuality() > 50) item.setQuality(50);
        if (item.getQuality() < 0) item.setQuality(0);
    }

    private boolean isSulfuras(Item item) {
        return item.getName().equals(SULFURAS);
    }

    private boolean isBackstage(Item item) {
        return item.getName().equals(BACKSTAGE);
    }

    private boolean isConjured(Item item) {
        return item.getName().equals(CONJURED);
    }

    private boolean isEternal(Item item) {
        return item.getName().equals(ETERNAL);
    }

    private boolean isPerishable(Item item) {
        return item.getName().contains("Perishable");
    }
}
