package com.github.javaparser.generator.core.node;

import static com.github.javaparser.StaticJavaParser.parseBodyDeclaration;
import static com.github.javaparser.utils.CodeGenerationUtils.f;

import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.Generated;
import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.visitor.CloneVisitor;
import com.github.javaparser.generator.Generator;
import com.github.javaparser.metamodel.BaseNodeMetaModel;
import com.github.javaparser.utils.Log;
import com.github.javaparser.utils.SourceRoot;

import java.util.List;

public class ExtensionNodeMethodsGenerator extends Generator {

    private final List<BaseNodeMetaModel> extensionNodes;
    private final String metaModelClassName;

    public ExtensionNodeMethodsGenerator(
            SourceRoot sourceRoot,
            List<BaseNodeMetaModel> extensionNodes,
            String metaModelClassName) {
        super(sourceRoot);
        this.extensionNodes = extensionNodes;
        this.metaModelClassName = metaModelClassName;
    }

    @Override
    public void generate() throws Exception {
        Log.info("Running %s for %s", () -> getClass().getSimpleName(), () -> metaModelClassName);
        for (BaseNodeMetaModel node : extensionNodes) {
            if (node.isAbstract()) continue;

            CompilationUnit cu = sourceRoot.parse(node.getPackageName(), node.getTypeName() + ".java");
            ClassOrInterfaceDeclaration clazz = cu.getClassByName(node.getTypeName())
                    .orElseThrow(() -> new AssertionError("Can't find class " + node.getTypeName()));

            generateGetMetaModel(node, cu, clazz);
            generateClone(node, cu, clazz);
        }
    }

    private void generateGetMetaModel(BaseNodeMetaModel node, CompilationUnit cu, ClassOrInterfaceDeclaration clazz) {
        String metaModelFieldName = node.getMetaModelFieldName();
        String metaModelTypeName = node.getClass().getSimpleName();

        MethodDeclaration method = (MethodDeclaration) parseBodyDeclaration(f(
                "@Override public %s getMetaModel() { return %s.%s; }",
                metaModelTypeName, metaModelClassName, metaModelFieldName));

        addOrReplaceWhenSameSignature(clazz, method);
        cu.addImport(Generated.class);
        cu.addImport(node.getClass().getName());
        cu.addImport("com.github.javaparser.metamodel." + metaModelClassName);
    }

    private void generateClone(BaseNodeMetaModel node, CompilationUnit cu, ClassOrInterfaceDeclaration clazz) {
        cu.addImport(CloneVisitor.class);
        cu.addImport(Generated.class);
        MethodDeclaration method = (MethodDeclaration) parseBodyDeclaration(f(
                "@Override public %s clone() { return (%s) accept(CloneVisitor.create(), null); }",
                node.getTypeNameGenerified(), node.getTypeNameGenerified()));

        addOrReplaceWhenSameSignature(clazz, method);
    }
}
