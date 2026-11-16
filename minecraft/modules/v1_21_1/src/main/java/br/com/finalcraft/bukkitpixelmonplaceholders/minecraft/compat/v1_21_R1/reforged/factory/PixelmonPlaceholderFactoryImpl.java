package br.com.finalcraft.bukkitpixelmonplaceholders.minecraft.compat.v1_21_R1.reforged.factory;

import br.com.finalcraft.bukkitpixelmonplaceholders.common.factory.PixelmonPlaceholderFactory;
import br.com.finalcraft.bukkitpixelmonplaceholders.common.settings.BPPSettings;
import br.com.finalcraft.bukkitpixelmonplaceholders.minecraft.compat.v1_21_R1.reforged.parsers.PixelmonParserImpl;
import br.com.finalcraft.bukkitpixelmonplaceholders.minecraft.compat.v1_21_R1.reforged.parsers.PlayerParserImpl;
import br.com.finalcraft.evernifecore.playerdata.IPlayerData;
import br.com.finalcraft.evernifecore.placeholder.replacer.RegexReplacer;
import br.com.finalcraft.everylibs.util.FCInputReader;
import br.com.finalcraft.everylibs.util.numberwrapper.NumberWrapper;
import com.pixelmonmod.pixelmon.api.pokemon.Pokemon;
import com.pixelmonmod.pixelmon.api.storage.PartyStorage;
import com.pixelmonmod.pixelmon.api.storage.StorageProxy;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class PixelmonPlaceholderFactoryImpl extends PixelmonPlaceholderFactory<Pokemon> {

    public RegexReplacer<IPlayerData> MAIN_REPLACER;
    public RegexReplacer<Pokemon> POKEMON_REPLACER;

    public PixelmonPlaceholderFactoryImpl() {
        this.MAIN_REPLACER = PlayerParserImpl.createMainReplacer();
        this.POKEMON_REPLACER = PixelmonParserImpl.createPokemonReplacer();

        MAIN_REPLACER.addManipulator("party_slot_{slotNumber}_{pokemonPlaceholder}", "A Pokemon placeholder read from party slot 1-6", POKEMON_REPLACER, (iPlayerData, pokemonRContext) -> {
            Integer slot = FCInputReader.parseInt(pokemonRContext.getString("{slotNumber}"));

            if (slot == null || !NumberWrapper.of(slot).isBounded(1,6)){
                String slotNumber = pokemonRContext.getString("{slotNumber}");

                List<String> charsCodes = new ArrayList<>();
                if (slotNumber != null){
                    for (char c : slotNumber.toCharArray()) {
                        charsCodes.add(String.format("'%s' -> '%s'", c, (int) c));
                    }
                }

                return "[Invalid Party Slot Number] Received '" + slotNumber + "' as PartySlot with codes: " + charsCodes.stream().collect(Collectors.joining(" | "));
            }

            String pokemonPlaceholder = pokemonRContext.getString("{pokemonPlaceholder}");

            PartyStorage partyStorage = StorageProxy.getParty(iPlayerData.getUniqueId()).join();
            Pokemon pokemon = partyStorage.get(slot - 1);

            if (pokemon != null){
                return pokemonRContext.quoteAndParse(pokemon, pokemonPlaceholder);
            }else {
                try {
                    return pokemonRContext.quoteAndParse(null, pokemonPlaceholder);
                }catch (Exception e){
                    if (pokemon == null){
                        return BPPSettings.get().getSettings().getDefaultPlaceholderWhenNoPokemon();
                    }
                    return ""; //Empty String when there is a Pokemon Dependent Placeholder
                }
            }
        });
    }

    @Override
    public RegexReplacer<IPlayerData> getMainReplacer() {
        return MAIN_REPLACER;
    }

    @Override
    public RegexReplacer<Pokemon> getPokemonReplacer() {
        return POKEMON_REPLACER;
    }

}
