package com.github.javaparser.generator.core.visitor;

import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.Modifier;
import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.stmt.BlockStmt;
import com.github.javaparser.generator.Generator;
import com.github.javaparser.metamodel.BaseNodeMetaModel;
import com.github.javaparser.utils.Log;
import com.github.javaparser.utils.SourceRoot;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import static com.github.javaparser.StaticJavaParser.parseStatement;

/**
 * Converts extension node visit methods on a base visitor interface from abstract to default.
 * The default body throws UnsupportedOperationException so that base visitors that don't
 * know about extension nodes fail fast rather than silently.
 */
public class ExtensionDefaultMethodGenerator extends Generator {
    private final String pkg;
    private final String visitorClassName;
    private final List<BaseNodeMetaModel> extensionNodes;
    private final boolean isVoid;

    public ExtensionDefaultMethodGenerator(
            SourceRoot sourceRoot,
            String pkg,
            String visitorClassName,
            List<BaseNodeMetaModel> extensionNodes,
            boolean isVoid) {
        super(sourceRoot);
        this.pkg = pkg;
        this.visitorClassName = visitorClassName;
        this.extensionNodes = extensionNodes;
        this.isVoid = isVoid;
    }

    @Override
    public void generate() throws Exception {
        Log.info("Running %s for %s", () -> getClass().getSimpleName(), () -> visitorClassName);

        final CompilationUnit compilationUnit = sourceRoot
                .tryToParse(pkg, visitorClassName + ".java")
                .getResult()
                .get();

        final ClassOrInterfaceDeclaration visitorClass = compilationUnit
                .getInterfaceByName(visitorClassName)
                .orElseThrow(() -> new AssertionError("Can't find interface " + visitorClassName));

        Set<String> extensionNodeNames = extensionNodes.stream()
                .filter(n -> !n.isAbstract())
                .map(BaseNodeMetaModel::getTypeName)
                .collect(Collectors.toSet());

        for (MethodDeclaration method : visitorClass.getMethods()) {
            if (!"visit".equals(method.getNameAsString())) continue;
            if (method.getParameters().isEmpty()) continue;

            String paramType = method.getParameter(0).getType().toString();
            if (!extensionNodeNames.contains(paramType)) continue;

            if (!method.getBody().isPresent()) {
                method.setDefault(true);
                BlockStmt body = new BlockStmt();
                body.addStatement(parseStatement("throw new UnsupportedOperationException();"));
                method.setBody(body);
            }
        }
    }
}
