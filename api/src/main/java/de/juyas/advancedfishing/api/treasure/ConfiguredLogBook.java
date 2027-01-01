package de.juyas.advancedfishing.api.treasure;

import de.juyas.advancedfishing.api.fish.FishSpecies;
import net.kyori.adventure.text.Component;
import org.bukkit.inventory.meta.BookMeta;

import java.util.List;

/**
 * Represents a configured log book treasure.
 */
public interface ConfiguredLogBook extends ConfiguredTreasure {

    /**
     * Returns the author of the log book.
     *
     * @param fishSpecies the fish species to modify the author
     * @return the author of the log book
     */
    Component author(FishSpecies fishSpecies);

    /**
     * Returns the title of the log book.
     *
     * @param fishSpecies the fish species to modify the title
     * @return the title of the log book
     */
    Component title(FishSpecies fishSpecies);

    /**
     * Returns the description of the log book.
     *
     * @param fishSpecies the fish species to modify the description
     * @return the description of the log book
     */
    List<Component> description(FishSpecies fishSpecies);

    /**
     * Returns the pages of the log book.
     *
     * @param fishSpecies the fish species to modify the pages
     * @return the pages of the log book
     */
    List<Component> pages(FishSpecies fishSpecies);

    /**
     * Returns the generation of the log book.
     *
     * @param fishSpecies the fish species to modify the generation
     * @return the generation of the log book
     */
    BookMeta.Generation generation(FishSpecies fishSpecies);

    /**
     * Returns the degree of readability of the log book.
     * <p>
     * A value between 0 and 1, where 0 is unreadable and 1 is readable.
     * This value is independent of the generation of the log book.
     *
     * @param fishSpecies the fish species to modify the readability
     * @return the readability of the log book
     */
    double readability(FishSpecies fishSpecies);

}
