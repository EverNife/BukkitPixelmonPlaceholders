package br.com.finalcraft.bukkitpixelmonplaceholders.minecraft.compat.v1_21_R1.reforged.parsers;

import br.com.finalcraft.bukkitpixelmonplaceholders.common.placeholderremapper.PlaceholderRemapper;
import br.com.finalcraft.bukkitpixelmonplaceholders.common.regexreplacer.RemappableRegexReplacer;
import br.com.finalcraft.bukkitpixelmonplaceholders.minecraft.compat.v1_21_R1.reforged.util.FilterUtil;
import br.com.finalcraft.evernifecore.cache.CacheableSupplier;
import br.com.finalcraft.evernifecore.playerdata.IPlayerData;
import br.com.finalcraft.ecnmsutils.NMSUtils;
import br.com.finalcraft.evernifecore.placeholder.manipulation.PlaceholderArgs;
import br.com.finalcraft.evernifecore.placeholder.replacer.RegexReplacer;
import br.com.finalcraft.evernifecore.time.FCTimeFrame;
import com.pixelmonmod.pixelmon.api.pokedex.PokeDexStorageProxy;
import com.pixelmonmod.pixelmon.api.pokedex.PokedexStorage;
import com.pixelmonmod.pixelmon.api.pokedex.provider.type.AllPokemonProvider;
import com.pixelmonmod.pixelmon.api.pokemon.Pokemon;
import com.pixelmonmod.pixelmon.api.storage.PlayerPartyStorage;
import com.pixelmonmod.pixelmon.api.storage.StorageProxy;
import com.pixelmonmod.pixelmon.battles.BattleRegistry;
import com.pixelmonmod.pixelmon.battles.controller.BattleController;
import com.pixelmonmod.pixelmon.spawning.PixelmonSpawning;
import com.pixelmonmod.pixelmon.storage.playerData.CaptureCombo;
import net.minecraft.world.entity.player.Player;
import org.bukkit.entity.Entity;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

//This class has an influence from https://github.com/EnvyWare/ForgePlaceholderAPI-Extensions
public class PlayerParserImpl {

    public static RegexReplacer<IPlayerData> createMainReplacer(){
        final RemappableRegexReplacer<IPlayerData> MAIN_REPLACER = new RemappableRegexReplacer(PlaceholderRemapper.RemapType.NORMAL);
        final DecimalFormat PERCENTAGE = new DecimalFormat("#0.##");

        MAIN_REPLACER.addParser(
                "party_size_all",
                "Number of Pokemons In a player's party",
                player -> {
                    PlayerPartyStorage party = StorageProxy.getParty(player.getUniqueId()).join();
                    return party.countAll();
                }
        );

        MAIN_REPLACER.addParser(
                "party_size_ableonly",
                "Number of Able Pokemons In a player's party",
                player -> {
                    PlayerPartyStorage party = StorageProxy.getParty(player.getUniqueId()).join();
                    return party.countAblePokemon();
                }
        );

        MAIN_REPLACER.addParser(
                "party_size_eggonly",
                "Number of Egg Pokemons In a player's party",
                player -> {
                    PlayerPartyStorage party = StorageProxy.getParty(player.getUniqueId()).join();
                    return party.countEggs();
                }
        );

        MAIN_REPLACER.addParser(
                "party_size_pokemononly",
                "Number of Normal Pokemons In a player's party",
                player -> {
                    PlayerPartyStorage party = StorageProxy.getParty(player.getUniqueId()).join();
                    return party.countPokemon();
                }
        );

        MAIN_REPLACER.addParser(
                "dex_count_caught",
                "Dex Count Caught",
                player -> dexCount(player.getUniqueId()).caught
        );

        MAIN_REPLACER.addParser(
                "dex_count_seen",
                "Dex Count Seen",
                player -> dexCount(player.getUniqueId()).seen
        );

        MAIN_REPLACER.addParser(
                "dex_percentage",
                "Dex Percentage",
                player -> {
                    int caught = dexCount(player.getUniqueId()).caught;
                    int pokedexSize = dexablePokemon().size();
                    if (pokedexSize == 0){
                        return PERCENTAGE.format(0) + "%";
                    }

                    BigDecimal percent = BigDecimal.valueOf(caught)
                            .divide(
                                    BigDecimal.valueOf(pokedexSize),
                                    new MathContext(5, RoundingMode.HALF_EVEN)
                            )
                            .multiply(BigDecimal.valueOf(100L));

                    return PERCENTAGE.format(percent) + "%";
                }
        );

        MAIN_REPLACER.addParser(
                "dex_total_size",
                "Dex Size",
                player -> {
                    return dexablePokemon().size();
                }
        );

        MAIN_REPLACER.addParser(
                "losses",
                "Player's Losses",
                player -> {
                    PlayerPartyStorage party = StorageProxy.getParty(player.getUniqueId()).join();
                    return party.stats != null ? party.stats.getLosses() : 0;
                }
        );

        MAIN_REPLACER.addParser(
                "wins",
                "Player's Wins",
                player -> {
                    PlayerPartyStorage party = StorageProxy.getParty(player.getUniqueId()).join();
                    return party.stats != null ? party.stats.getWins() : 0;
                }
        );

        MAIN_REPLACER.addParser(
                "kdr",
                "Player's Kill Death Ratio",
                player -> {
                    PlayerPartyStorage party = StorageProxy.getParty(player.getUniqueId()).join();

                    if (party.stats == null || party.stats.getLosses() == 0) {
                        return "0";
                    }

                    return PERCENTAGE.format(((party.stats.getWins() * 1D) / party.stats.getLosses()) * 100D);
                }
        );

        MAIN_REPLACER.addParser(
                "average_level",
                "Average Level of the Party",
                player -> {
                    PlayerPartyStorage party = StorageProxy.getParty(player.getUniqueId()).join();
                    return party.getAverageLevel();
                }
        );


        MAIN_REPLACER.addParser(
                "lowest_level",
                "Lowest Level of the Party",
                player -> {
                    PlayerPartyStorage party = StorageProxy.getParty(player.getUniqueId()).join();
                    return party.getLowestLevel();
                }
        );

        MAIN_REPLACER.addParser(
                "highest_level",
                "Highest Level of the Party",
                player -> {
                    PlayerPartyStorage party = StorageProxy.getParty(player.getUniqueId()).join();
                    return party.getHighestLevel();
                }
        );

        MAIN_REPLACER.addParser(
                "next_legendary",
                "The seconds until the next Legendary Spawn",
                player -> {
                    // Pixelmon only advances nextSpawnTime when the spawner completes a cycle; while it
                    // can't run (e.g. capacity full) the value falls behind now, so clamp to avoid negatives.
                    return TimeUnit.MILLISECONDS.toSeconds(Math.max(0L, PixelmonSpawning.legendarySpawner.nextSpawnTime - System.currentTimeMillis()));
                }
        );

        MAIN_REPLACER.addParser(
                "next_legendary_minutes",
                "The minutes until the next Legendary Spawn",
                player -> {
                    return TimeUnit.MILLISECONDS.toMinutes(Math.max(0L, PixelmonSpawning.legendarySpawner.nextSpawnTime - System.currentTimeMillis()));
                }
        );

        MAIN_REPLACER.addParser(
                "next_legendary_formatted",
                "The formatted time until the next Legendary Spawn",
                player -> {
                    return FCTimeFrame.of(
                            Math.max(0L, PixelmonSpawning.legendarySpawner.nextSpawnTime - System.currentTimeMillis())
                    );
                }
        );

        MAIN_REPLACER.addParser(
                "next_megaboss",
                "The seconds until the next Mega Boss Spawn",
                player -> {
                    // Clamp as in next_legendary: nextSpawnTime freezes while the spawner can't run, so avoid negatives.
                    return TimeUnit.MILLISECONDS.toSeconds(Math.max(0L, PixelmonSpawning.megaBossSpawner.nextSpawnTime - System.currentTimeMillis()));
                }
        );

        MAIN_REPLACER.addParser(
                "next_megaboss_minutes",
                "The minutes until the next Mega Boss Spawn",
                player -> {
                    return TimeUnit.MILLISECONDS.toMinutes(Math.max(0L, PixelmonSpawning.megaBossSpawner.nextSpawnTime - System.currentTimeMillis()));
                }
        );

        MAIN_REPLACER.addParser(
                "next_megaboss_formatted",
                "The formatted time until the next Mega Boss Spawn",
                player -> {
                    return FCTimeFrame.of(
                            Math.max(0L, PixelmonSpawning.megaBossSpawner.nextSpawnTime - System.currentTimeMillis())
                    );
                }
        );

        MAIN_REPLACER.addParser(
                "catchcombo_amount",
                "Player's CatchCombo's Amount",
                player -> {
                    PlayerPartyStorage party = StorageProxy.getParty(player.getUniqueId()).join();
                    CaptureCombo combo = party.transientData.captureCombo;
                    if (combo == null){
                        return 0;
                    }
                    return combo.getCurrentCombo();
                }
        );

        MAIN_REPLACER.addParser(
                "catchcombo_species",
                "Player's CatchCombo's Species Name",
                player -> {
                    PlayerPartyStorage party = StorageProxy.getParty(player.getUniqueId()).join();
                    CaptureCombo combo = party.transientData.captureCombo;
                    if (combo == null || combo.getCurrentSpecies() == null){
                        return "";
                    }
                    return combo.getCurrentSpecies();
                }
        );

        MAIN_REPLACER.addParser(
                "catchcombo_species_localized",
                "Player's CatchCombo's Species LocalizedName",
                player -> {
                    PlayerPartyStorage party = StorageProxy.getParty(player.getUniqueId()).join();
                    CaptureCombo combo = party.transientData.captureCombo;
                    if (combo == null || combo.getCurrentSpecies() == null){
                        return "";
                    }
                    return combo.getCurrentSpecies().getLocalizedName();
                }
        );

        MAIN_REPLACER.addParser(
                "is_in_battle",
                "Player Is In Battle",
                player -> {
                    Object minecraftEntity = NMSUtils.get().entities().asMinecraft(player.getPlayer().getDelegate(Entity.class));
                    Player entityPlayer = (Player) minecraftEntity;
                    BattleController battle = BattleRegistry.getBattle(entityPlayer);
                    return battle != null;
                }
        );

        MAIN_REPLACER.addParser(
                "is_in_battle_pvp",
                "Player Is In a PVP Battle",
                player -> {
                    Object minecraftEntity = NMSUtils.get().entities().asMinecraft(player.getPlayer().getDelegate(Entity.class));
                    Player entityPlayer = (Player) minecraftEntity;
                    BattleController battle = BattleRegistry.getBattle(entityPlayer);
                    if (battle == null){
                        return false;
                    }

                    return battle.isPvP();
                }
        );

        MAIN_REPLACER.addParser(
                "is_in_battle_pve",
                "Player Is In a PvE Battle",
                player -> {
                    Object minecraftEntity = NMSUtils.get().entities().asMinecraft(player.getPlayer().getDelegate(Entity.class));
                    Player entityPlayer = (Player) minecraftEntity;
                    BattleController battle = BattleRegistry.getBattle(entityPlayer);
                    if (battle == null){
                        return false;
                    }

                    return !battle.isPvP();
                }
        );

        MAIN_REPLACER.addManipulator("party_contains_spec_[filters]", "How many party Pokemon match every filter: egg, shiny, mega, ultrabeast, legendary ([shiny] = [shiny=true])", (player, context) -> {
            PlaceholderArgs filters = context.getArgs("[filters]");

            PlayerPartyStorage party = StorageProxy.getParty(player.getUniqueId()).join();

            List<Pokemon> pokemons = new ArrayList<>();

            for (Pokemon pokemon : party.getAll()) {
                if (pokemon == null) continue;
                pokemons.add(pokemon);
            }

            return FilterUtil.totalWithFilters(filters, pokemons.toArray(new Pokemon[0]));
        });

        return MAIN_REPLACER;
    }

    //The national dex's own provider: every species but MissingNo and the ones tagged undexable. Read through the
    //provider, not the Pokedex registry - a hybrid remaps a plugin's net.minecraft.core.Registry reference to
    //IdMap and the call dies with NoSuchMethodError. A fresh provider caches forever, so it is rebuilt each minute.
    private static final CacheableSupplier<List<Pokemon>> DEXABLE_POKEMON = CacheableSupplier
            .of(() -> new AllPokemonProvider().getPokemon())
            .withInterval(TimeUnit.MINUTES, 1);

    private static List<Pokemon> dexablePokemon(){
        return DEXABLE_POKEMON.getValue();
    }

    //Counted over the dexable list rather than the storage's own counter, which also keeps undexable entries.
    //Ten seconds per player; one entry per player seen since boot, never evicted (a few bytes each)
    private static final Map<UUID, CacheableSupplier<DexCount>> DEX_COUNTS = new ConcurrentHashMap<>();

    private static DexCount dexCount(UUID playerId){
        return DEX_COUNTS.computeIfAbsent(playerId, id -> CacheableSupplier
                .of(() -> {
                    PokedexStorage pokedexStorage = PokeDexStorageProxy.getStorage(id).join();
                    DexCount count = new DexCount();
                    for (Pokemon pokemon : dexablePokemon()) {
                        if (pokedexStorage.hasCaught(pokemon)) count.caught++;
                        if (pokedexStorage.hasSeen(pokemon)) count.seen++;
                    }
                    return count;
                })
                .withInterval(TimeUnit.SECONDS, 10)
        ).getValue();
    }

    private static class DexCount {
        int caught;
        int seen;
    }

}
