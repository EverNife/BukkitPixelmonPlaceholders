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
import br.com.finalcraft.evernifecore.placeholder.parser.SimpleParser;
import br.com.finalcraft.evernifecore.ranking.RankedList;
import br.com.finalcraft.evernifecore.util.FCColorUtil;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;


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

        List<SimpleParser> allPossiblePlaceholders = new ArrayList<>();

        allPossiblePlaceholders.addAll(
                PixelmonPlaceholders.MAIN_REPLACER.getProvider()
                        .getParserMap()
                        .values()
                        .stream()
                        .sorted(Comparator.comparing(SimpleParser::getId))
                        .collect(Collectors.toList())
        );

        allPossiblePlaceholders.addAll(
                PixelmonPlaceholders.POKEMON_REPLACER.getProvider()
                        .getParserMap()
                        .values()
                        .stream()
                        .sorted(Comparator.comparing(SimpleParser::getId))
                        .collect(Collectors.toList())
        );

        String prefix = BPPSettings.get().getSettings().getPapiPlaceholderPrefix();

        //Apply format on the placeholder based on its parser
        Function<SimpleParser, String> getPlaceholder = simpleParser -> {
            if (PixelmonPlaceholders.MAIN_REPLACER.getProvider().getParserMap().containsValue(simpleParser)){
                return "§6%" + prefix + "_§e" + simpleParser.getId() + "§6%";
            }else {
                return "§6%" + prefix + "_party_slot_1_§e" + simpleParser.getId() + "§6%";
            }
        };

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

    @FinalCMD.SubCMD(
            subcmd = {"reload"},
            permission = PermissionNodes.COMMAND_RELOAD,
            locales = @FCLocale(lang = LocaleType.EN_US, text = "Reloads the plugin!")
    )
    public void reload(FCommandSender sender) {
        ECPluginManager.reloadPlugin(sender, BukkitPixelmonPlaceholders.get().getPluginData());
    }

}
