package br.com.finalcraft.bukkitpixelmonplaceholders.common.command;

import br.com.finalcraft.bukkitpixelmonplaceholders.common.BukkitPixelmonPlaceholders;
import br.com.finalcraft.bukkitpixelmonplaceholders.common.PermissionNodes;
import br.com.finalcraft.bukkitpixelmonplaceholders.common.placeholder.PixelmonPlaceholders;
import br.com.finalcraft.bukkitpixelmonplaceholders.common.settings.BPPSettings;
import br.com.finalcraft.evernifecore.EverNifeCore;
import br.com.finalcraft.evernifecore.api.common.commandsender.FCommandSender;
import br.com.finalcraft.evernifecore.api.common.player.FPlayer;
import br.com.finalcraft.evernifecore.commands.finalcmd.annotations.Arg;
import br.com.finalcraft.evernifecore.commands.finalcmd.annotations.CMDHelpType;
import br.com.finalcraft.evernifecore.commands.finalcmd.annotations.FinalCMD;
import br.com.finalcraft.evernifecore.ecplugin.ECPluginManager;
import br.com.finalcraft.evernifecore.fancytext.FancyText;
import br.com.finalcraft.evernifecore.integration.placeholders.PAPIIntegration;
import br.com.finalcraft.evernifecore.locale.FCLocale;
import br.com.finalcraft.evernifecore.locale.LocaleType;
import br.com.finalcraft.evernifecore.pageviewer.PageViewer;
import br.com.finalcraft.evernifecore.pageviewer.theme.PageTheme;
import br.com.finalcraft.evernifecore.placeholder.parser.ManipulatedParser;
import br.com.finalcraft.evernifecore.placeholder.parser.SimpleParser;
import br.com.finalcraft.evernifecore.placeholder.replacer.RegexReplacer;
import br.com.finalcraft.evernifecore.ranking.RankedList;
import br.com.finalcraft.evernifecore.util.FCColorUtil;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;


@FinalCMD(
        aliases = {"bukkitpixelmonplaceholders", "bpp"},
        useDefaultHelp = CMDHelpType.EXCEPT_EMPTY
)
public class CMDCoreCommand {

    @FinalCMD.SubCMD(
            subcmd = {"list","test"},
            permission = PermissionNodes.COMMAND_TEST
    )
    public void test(FPlayer player, @Arg(value = "[page]", context = "[1:*]") Integer page){

        if (PixelmonPlaceholders.MAIN_REPLACER == null){
            player.sendMessage("§cNo Pixelmon compat module is active on this server, so there are no placeholders to list.");
            return;
        }

        String prefix = BPPSettings.get().getSettings().getPapiPlaceholderPrefix();

        //each row with the placeholder it is shown and typed as; rows of a manipulator without a bare form cannot run
        Map<SimpleParser, String> placeholderOf = new LinkedHashMap<>();
        Set<SimpleParser> notRunnable = new HashSet<>();
        addRows(placeholderOf, notRunnable, PixelmonPlaceholders.MAIN_REPLACER, "§6%" + prefix + "_§e");
        addRows(placeholderOf, notRunnable, PixelmonPlaceholders.POKEMON_REPLACER, "§6%" + prefix + "_party_slot_1_§e");
        List<SimpleParser> allPossiblePlaceholders = new ArrayList<>(placeholderOf.keySet());
        Function<SimpleParser, String> getPlaceholder = placeholderOf::get;

        //no orderBy: the page keeps the order the list above was built in
        PageViewer.of(RankedList.anonymous(SimpleParser.class)
                        .source(() -> allPossiblePlaceholders)
                        .unlimitedEntries()
                        .build())
                .theme(PageTheme.none()) //the header below is the whole page chrome, no rule above it
                .setFormatHeader(
                        EverNifeCore.getPlatform().getChatAdapter().alignCenter("§6 §l[§ePixelmon Placeholders§6§l]§6 §r","§e§m-")
                )
                .setFormatLine(
                        FancyText.of("§7#  ${number}:   §7${the_placeholder}§r - §b${the_result}")
                                .setHover("§bDescription" +
                                        "\n" +
                                        "\n§2-§a ${description}" +
                                        "\n" +
                                        "\n§e[Click to Copy]")
                                .setClickSuggest("${the_placeholder_striped}")
                )
                .addViewerPlaceholder("the_placeholder", (simpleParser, viewer) -> getPlaceholder.apply(simpleParser))
                .addViewerPlaceholder("the_placeholder_striped", (simpleParser, viewer) -> FCColorUtil.stripColor(getPlaceholder.apply(simpleParser)))
                .addViewerPlaceholder("the_result", (simpleParser, viewer) -> {
                    if (notRunnable.contains(simpleParser)) {
                        return "§7(template)";
                    }
                    String placeholder = getPlaceholder.apply(simpleParser);
                    try {
                        return PAPIIntegration.parse(player, FCColorUtil.stripColor(placeholder));
                    }catch (Throwable e) {
                        return "§cError on parsing it";
                    }
                })
                .addViewerPlaceholder("description", (simpleParser, viewer) -> simpleParser.getDescription())
                .build()
                .send(page, player);
    }

    /** The parsers of {@code replacer} by id, then its manipulators in registration order, typed by their bare form when they have one. */
    private static void addRows(Map<SimpleParser, String> placeholderOf, Set<SimpleParser> notRunnable, RegexReplacer<?> replacer, String head) {
        replacer.getProvider().getParserMap().values().stream()
                .sorted(Comparator.comparing(SimpleParser::getId))
                .forEach(parser -> placeholderOf.put(parser, head + parser.getId() + "§6%"));

        Map<String, String> bareForms = new HashMap<>();
        for (ManipulatedParser<?> manipulated : replacer.getManipulators()) {
            String bare = manipulated.getManipulator().bareForm();
            if (bare != null) {
                bareForms.put(manipulated.getId(), bare);
            }
        }
        replacer.describeManipulators().forEach((template, description) -> {
            String typed = bareForms.getOrDefault(template, template);
            SimpleParser<Object> row = new SimpleParser<>(typed, description, ignored -> null);
            placeholderOf.put(row, head + typed + "§6%");
            if (!bareForms.containsKey(template)) {
                notRunnable.add(row);
            }
        });
    }

    @FinalCMD.SubCMD(
            subcmd = {"reload"},
            permission = PermissionNodes.COMMAND_RELOAD,
            locales = @FCLocale(lang = LocaleType.EN_US, text = "Reloads the plugin!")
    )
    public void reload(FCommandSender sender) {
        ECPluginManager.reloadPlugin(sender, BukkitPixelmonPlaceholders.get().getPluginData());
    }

}
