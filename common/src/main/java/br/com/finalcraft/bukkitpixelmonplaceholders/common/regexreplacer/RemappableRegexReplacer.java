package br.com.finalcraft.bukkitpixelmonplaceholders.common.regexreplacer;

import br.com.finalcraft.bukkitpixelmonplaceholders.common.placeholderremapper.PlaceholderRemapper;
import br.com.finalcraft.evernifecore.placeholder.replacer.Closures;
import br.com.finalcraft.evernifecore.placeholder.replacer.RegexReplacer;

/** A {@code %key%} replacer whose parsers' results go through the {@link PlaceholderRemapper}. */
public class RemappableRegexReplacer<O extends Object> extends RegexReplacer<O> {

    public RemappableRegexReplacer(PlaceholderRemapper.RemapType remapType) {
        super(Closures.PERCENT, new RemappablePlaceholderProvider<>(remapType));
    }

    @Override
    public RemappablePlaceholderProvider<O> getProvider() {
        return (RemappablePlaceholderProvider<O>) super.getProvider();
    }

    public PlaceholderRemapper.RemapType getRemapType() {
        return getProvider().getRemapType();
    }
}
