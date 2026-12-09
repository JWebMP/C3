package com.jwebmp.plugins.c3;

import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgScript;
import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgStyleSheet;
import com.jwebmp.core.base.angular.client.annotations.typescript.TsDependency;
import com.jwebmp.core.plugins.PluginInformation;
import com.jwebmp.core.services.IPageConfigurator;
import com.jwebmp.plugins.c3.implementations.C3ExclusionsModule;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class C3PageConfiguratorTest {

    @Test
    void declaresTheC3NpmPackageAtItsFinalRelease() {
        TsDependency dependency = C3PageConfigurator.class.getAnnotation(TsDependency.class);
        assertNotNull(dependency);
        assertEquals("c3", dependency.value());
        assertEquals("^0.7.20", dependency.version());
    }

    @Test
    void scriptAndStylesheetUseThePathsThatShipInTheNpmPackage() {
        NgScript script = C3PageConfigurator.class.getAnnotation(NgScript.class);
        assertNotNull(script);
        assertEquals("node_modules/c3/c3.min.js", script.value());
        NgStyleSheet css = C3PageConfigurator.class.getAnnotation(NgStyleSheet.class);
        assertNotNull(css);
        assertEquals("node_modules/c3/c3.min.css", css.value());
    }

    @Test
    void loadsAfterD3WhichRegistersItsScriptAtTheDefaultSortOrder() {
        int d3DefaultSortOrder = 100;
        assertTrue(C3PageConfigurator.class.getAnnotation(NgScript.class).sortOrder() > d3DefaultSortOrder,
                "c3 builds on the d3 global, so it has to be ordered after the d3 plugin's script");
    }

    @Test
    void declaresD3AsItsPluginDependency() {
        PluginInformation information = C3PageConfigurator.class.getAnnotation(PluginInformation.class);
        assertNotNull(information);
        assertEquals("d3", information.pluginDependancyUniqueIDs());
        assertEquals("com.jwebmp.plugins.c3", information.pluginModuleName());
        assertEquals("c3", information.pluginArtifactId());
    }

    @Test
    void isDiscoveredThroughTheServiceLoader() {
        var descriptor = C3PageConfigurator.class.getModule().getDescriptor();
        assertNotNull(descriptor, "the plugin must run as a named JPMS module");
        assertEquals("com.jwebmp.plugins.c3", descriptor.name());
        boolean provided = descriptor.provides().stream()
                .filter(p -> p.service().equals(IPageConfigurator.class.getName()))
                .anyMatch(p -> p.providers().contains(C3PageConfigurator.class.getName()));
        assertTrue(provided, "module-info must provide C3PageConfigurator as an IPageConfigurator");
        try (var in = C3PageConfigurator.class.getResourceAsStream(
                "/META-INF/services/" + IPageConfigurator.class.getName())) {
            assertNotNull(in);
            assertEquals(C3PageConfigurator.class.getName(), new String(in.readAllBytes()).trim());
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Test
    void excludesOnlyItsOwnModuleFromScanning() {
        C3ExclusionsModule exclusions = new C3ExclusionsModule();
        assertEquals(Set.of("com.jwebmp.plugins.c3"), exclusions.excludeModules());
        assertTrue(exclusions.excludeJars().stream().allMatch(j -> j.startsWith("c3")), exclusions.excludeJars().toString());
        assertTrue(exclusions.excludeJars().contains("c3.jar"));
    }
}
