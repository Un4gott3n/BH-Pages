
package com.BHPages;

import net.runelite.client.ui.ColorScheme;

import javax.swing.*;
import java.awt.*;

public class BHP_changelogPanel extends JPanel
{
    public final JPanel changelogPanel = new JPanel();

    public BHP_changelogPanel()
    {
        setLayout(new BorderLayout());
        setBackground(ColorScheme.DARK_GRAY_COLOR);

        changelogPanel.setLayout(new BoxLayout(changelogPanel, BoxLayout.Y_AXIS));
        changelogPanel.setBackground(ColorScheme.DARK_GRAY_COLOR);

        // Version 1.3 - Expanded by default
        changelogPanel.add(createVersionSection(
                "Version 1.3",
                "<html><body style='width:180px;'>" +
                        "<ul style='margin-left:0; padding-left:10px;'>" +
                        "<li><font color='green'>Added:</font> Max hit estimate - \"Inspect gear\" reads your opponent's worn gear & lists the hit & special attack max hit of their weapons.</li>" +
                        "<li><font color='green'>Added:</font> Option to hide the max hit estimate.</li>" +
                        "<li><font color='green'>Added:</font> The ring & prayers picked for the max hit estimate are saved per opponent.</li>" +
                        "</ul></body></html>",
                true
        ));

        // Version 1.2
        changelogPanel.add(createVersionSection(
                "Version 1.2",
                "<html><body style='width:180px;'>" +
                        "<ul style='margin-left:0; padding-left:10px;'>" +
                        "<li><font color='green'>Added:</font> Tabs for a notes panel & target history panel.</li>" +
                        "<li><font color='green'>Added:</font> Buttons for Changelog (here), Discord, Github & Donations.</li>" +
                        "<li><font color='green'>Added:</font> History Log - tiles with player name, last seen & view in notes (eye icon).</li>" +
                        "<li><font color='green'>Added:</font> Right click support \"BH Lookup\" to show note & skills of players.</li>" +
                        "<li><font color='green'>Added:</font> Double click search icon (magnifying glass) to search self.</li>" +
                        "<li><font color='green'>Added:</font> Autocorrect now indexes saved players.</li>" +
                        "<li><font color='orange'>Fixed:</font> Issue where new lines or tabs were being removed from note data.</li>" +
                        "<li><font color='orange'>Fixed:</font> Issue where names had \"-\" or \"_\" characters removed.</li>" +
                        "<li><font color='orange'>Fixed:</font> Issue where the history tab wont scroll.</li>" +
                        "<li><font color='orange'>Fixed:</font> Issue where herblore boost wasn't accounted for in Surge Pot checks.</li>" +
                        "<li><font color='orange'>Fixed:</font> Issue where boss KC panel doesn't show on client restart when enabled.</li>" +
                        "<li><font color='orange'>Fixed:</font> Right-click lookup not working when player offscreen / out of distance.</li>" +
                        "<li><font color='orange'>Fixed:</font> Being assigned a target doesn't trigger auto-open due to in-game message format change.</li>" +
                        "</ul></body></html>",
                false
        ));

        // Version 1.1
        changelogPanel.add(createVersionSection(
                "Version 1.1",
                "<html><body style='width:180px;'>" +
                        "<ul style='margin-left:0; padding-left:10px;'>" +
                        "<li><font color='green'>Added:</font> Name Autocomplete to search function.</li>" +
                        "<li><font color='green'>Added:</font> A note to inform users how autosave works if no player note is present.</li>" +
                        "<li><font color='green'>Added:</font> Merged any duplicate notes using \"---\" as a splitter.</li>" +
                        "<li><font color='orange'>Fixed:</font> Save space data corruption that comes from player names.</li>" +
                        "<li><font color='red'>Removed:</font> Save button in favour of FocusChanged Autosave.</li>" +
                        "</ul></body></html>",
                false
        ));

        // Version 1.0
        changelogPanel.add(createVersionSection(
                "Version 1.0",
                "<html><body style='width:180px;'>" +
                        "<ul style='margin-left:0; padding-left:10px;'>" +
                        "<li><font color='green'>Added:</font> Automatic Activation when target is assigned.</li>" +
                        "<li><font color='green'>Added:</font> Notepad for keeping track of opponent behaviours / traits.</li>" +
                        "<li><font color='green'>Added:</font> Combat level & Total level listed.</li>" +
                        "<li><font color='green'>Added:</font> Skill levels listed.</li>" +
                        "<li><font color='green'>Added:</font> Ability to make surge potion (81 herb - Yes/No).</li>" +
                        "<li><font color='green'>Added:</font> BH & LMS kill counts listed.</li>" +
                        "</ul></body></html>",
                false
        ));

        add(changelogPanel, BorderLayout.CENTER);
    }

    private JPanel createVersionSection(String version, String html, boolean expanded)
    {
        JPanel section = new JPanel(new BorderLayout());
        section.setBackground(ColorScheme.DARK_GRAY_COLOR);

        JButton header = new JButton();
        header.setText((expanded ? "▾  " : "▸  ") + version);
        header.setHorizontalAlignment(SwingConstants.LEFT);
        header.setFocusPainted(false);
        header.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        header.setBackground(ColorScheme.DARKER_GRAY_COLOR);
        header.setForeground(Color.WHITE);

        JEditorPane content = new JEditorPane();
        content.setContentType("text/html");
        content.setEditable(false);
        content.setBackground(ColorScheme.DARK_GRAY_COLOR);
        content.setText(html);

        content.setBorder(BorderFactory.createEmptyBorder());
        content.setVisible(expanded);

        header.addActionListener(e ->
        {
            boolean visible = !content.isVisible();

            content.setVisible(visible);
            header.setText((visible ? "▾  " : "▸  ") + version);

            section.revalidate();
            section.repaint();
        });

        section.add(header, BorderLayout.NORTH);
        section.add(content, BorderLayout.CENTER);

        return section;
    }

    public void rebuild()
    {
        changelogPanel.revalidate();
        changelogPanel.repaint();
    }
}
