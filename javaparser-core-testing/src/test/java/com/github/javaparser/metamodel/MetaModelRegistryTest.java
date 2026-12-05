package com.github.javaparser.metamodel;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class MetaModelRegistryTest {

    @AfterEach
    void cleanup() {
        MetaModelRegistry.getInstance().unregister("test");
    }

    @Test
    void registerAndRetrieveExtension() {
        MetaModelRegistry registry = MetaModelRegistry.getInstance();
        List<BaseNodeMetaModel> mvelModels = MvelMetaModel.getNodeMetaModels();
        assertThat(mvelModels).isNotEmpty();

        registry.register("test", mvelModels);
        assertThat(registry.getNodeMetaModels("test")).isEqualTo(mvelModels);
        assertThat(registry.getAllNodeMetaModels()).containsAll(mvelModels);
    }

    @Test
    void unregisteredExtensionReturnsEmpty() {
        MetaModelRegistry registry = MetaModelRegistry.getInstance();
        assertThat(registry.getNodeMetaModels("nonexistent")).isEmpty();
    }

    @Test
    void unregisterRemovesExtension() {
        MetaModelRegistry registry = MetaModelRegistry.getInstance();
        List<BaseNodeMetaModel> mvelModels = MvelMetaModel.getNodeMetaModels();
        registry.register("test", mvelModels);
        registry.unregister("test");
        assertThat(registry.getNodeMetaModels("test")).isEmpty();
    }

    @Test
    void mvelAndDrlMetaModelsRegisterAutomatically() {
        // Force class loading
        MvelMetaModel.getNodeMetaModels();
        DrlMetaModel.getNodeMetaModels();
        MetaModelRegistry registry = MetaModelRegistry.getInstance();
        assertThat(registry.getNodeMetaModels("mvel")).isNotEmpty();
        assertThat(registry.getNodeMetaModels("drl")).isNotEmpty();
        assertThat(registry.getAllNodeMetaModels())
                .containsAll(MvelMetaModel.getNodeMetaModels())
                .containsAll(DrlMetaModel.getNodeMetaModels());
    }
}
