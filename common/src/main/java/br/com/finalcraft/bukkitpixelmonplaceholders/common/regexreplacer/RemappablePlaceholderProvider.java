package br.com.finalcraft.bukkitpixelmonplaceholders.common.regexreplacer;

import br.com.finalcraft.bukkitpixelmonplaceholders.common.placeholderremapper.PlaceholderRemapper;
import br.com.finalcraft.evernifecore.placeholder.base.PlaceholderProvider;
import br.com.finalcraft.evernifecore.placeholder.parser.SimpleParser;

import java.util.Locale;
import java.util.function.Function;

/** A provider whose own parsers hand their result through the {@link PlaceholderRemapper} before it is returned. */
public class RemappablePlaceholderProvider<O extends Object> extends PlaceholderProvider<O> {

    private final PlaceholderRemapper.RemapType remapType;

    public RemappablePlaceholderProvider(PlaceholderRemapper.RemapType remapType) {
        this.remapType = remapType;
    }

    public PlaceholderRemapper.RemapType getRemapType() {
        return remapType;
    }

    @Override
    public PlaceholderProvider<O> addParser(String name, Function<O, Object> parser) {
        super.addParser(name, parser); //runs the core's case-collision check
        getParserMap().put(name.toLowerCase(Locale.ROOT), new RemappableSimpleParser<>(name, parser, remapType));
        return this;
    }

    @Override
    public PlaceholderProvider<O> addParser(String name, String description, Function<O, Object> parser) {
        super.addParser(name, description, parser); //runs the core's case-collision check
        getParserMap().put(name.toLowerCase(Locale.ROOT), new RemappableSimpleParser<>(name, description, parser, remapType));
        return this;
    }

    @Override
    public String parse(O object, String parameters) {
        String result = super.parse(object, parameters);
        if (result == null) {
            return null;
        }

        //only a result of our own parser is remapped, never the default parser's answer to an unknown key
        SimpleParser<O> parser = getParserMap().get(parameters.toLowerCase(Locale.ROOT));
        return parser instanceof RemappableSimpleParser
                ? ((RemappableSimpleParser<O>) parser).remap(result)
                : result;
    }

}
