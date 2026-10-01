package br.com.finalcraft.bukkitpixelmonplaceholders.common.placeholderremapper.data;

import br.com.finalcraft.evernifecore.util.FCColorUtil;
import br.com.finalcraft.everyconfig.annotation.KeyIndex;
import br.com.finalcraft.everyconfig.annotation.PostLoad;

/** One result remap: the section name is the raw placeholder result, {@code value} what replaces it. */
public class RemapperData {

    @KeyIndex
    public String key;
    public String value;

    //derived on load; no bean accessor, so the binder never writes it back
    private transient String valueParsed;

    public RemapperData() {

    }

    public RemapperData(String key, String value) {
        this.key = key;
        this.value = value;
        parseValue();
    }

    @PostLoad
    private void parseValue() {
        valueParsed = FCColorUtil.colorfy(value);
    }

    public String remap(String input) {
        //TODO create custom remap functions like per-interval or whatever
        return valueParsed;
    }

    @Override
    public String toString() {
        return "RemapperData{" +
                "key='" + key + '\'' +
                ", value='" + value + '\'' +
                '}';
    }
}
