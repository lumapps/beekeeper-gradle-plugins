package io.beekeeper.gradle.security;

import org.cyclonedx.gradle.CyclonedxAggregateTask;
import org.cyclonedx.gradle.CyclonedxPlugin;
import org.gradle.api.Plugin;
import org.gradle.api.Project;
import org.gradle.api.file.Directory;
import org.gradle.api.provider.Provider;

public class BeekeeperCycloneDxPlugin implements Plugin<Project> {

    public static String IDENTIFIER = "io.beekeeper.gradle.plugins.security.cyclonedx";

    @Override
    public void apply(Project project) {
        project.getPluginManager().apply(CyclonedxPlugin.class);

        // cycloneDX 3.x writes to build/reports/cyclonedx; CI expects the BOM directly in build/reports.
        Provider<Directory> reportsDir = project.getLayout().getBuildDirectory().dir("reports");
        project.getTasks().named("cyclonedxBom", CyclonedxAggregateTask.class, task -> {
            task.getXmlOutput().convention(reportsDir.map(dir -> dir.file("bom.xml")));
            task.getJsonOutput().convention(reportsDir.map(dir -> dir.file("bom.json")));
        });
    }

}
