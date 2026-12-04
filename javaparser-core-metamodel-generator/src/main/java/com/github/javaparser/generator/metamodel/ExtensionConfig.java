package com.github.javaparser.generator.metamodel;

import com.github.javaparser.ast.Node;
import java.util.List;

public record ExtensionConfig(
    String prefix,
    List<Class<? extends Node>> nodeClasses,
    String parentMetaModelClass,
    String outputPackage
) {}
