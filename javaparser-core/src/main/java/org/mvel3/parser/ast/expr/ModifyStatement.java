package org.mvel3.parser.ast.expr;

import com.github.javaparser.TokenRange;
import com.github.javaparser.ast.AllFieldsConstructor;
import com.github.javaparser.ast.NodeList;
import com.github.javaparser.ast.expr.Expression;
import com.github.javaparser.ast.stmt.Statement;
import com.github.javaparser.ast.visitor.GenericVisitor;
import com.github.javaparser.ast.visitor.VoidVisitor;
import java.util.Optional;
import com.github.javaparser.ast.visitor.CloneVisitor;
import com.github.javaparser.ast.Generated;
import com.github.javaparser.ast.Node;
import com.github.javaparser.metamodel.ModifyStatementMetaModel;
import com.github.javaparser.metamodel.MvelMetaModel;

public class ModifyStatement extends AbstractContextStatement<ModifyStatement, Expression> {

    @AllFieldsConstructor
    public ModifyStatement(Expression target, NodeList<Statement> expressions) {
        this(null, target, expressions);
    }

    /**
     * This constructor is used by the parser and is considered private.
     */
    @Generated("com.github.javaparser.generator.core.node.MainConstructorGenerator")
    public ModifyStatement(TokenRange tokenRange, Expression target, NodeList<Statement> expressions) {
        super(tokenRange, target, expressions);
        customInitialization();
    }

    @Override
    @Generated("com.github.javaparser.generator.core.node.AcceptGenerator")
    public <R, A> R accept(final GenericVisitor<R, A> v, final A arg) {
        return v.visitExtensionNode(this, arg);
    }

    @Override
    @Generated("com.github.javaparser.generator.core.node.AcceptGenerator")
    public <A> void accept(final VoidVisitor<A> v, final A arg) {
        v.visitExtensionNode(this, arg);
    }

    @Override
    @Generated("com.github.javaparser.generator.core.node.ExtensionNodeMethodsGenerator")
    public ModifyStatement clone() {
        return (ModifyStatement) accept(CloneVisitor.create(), null);
    }

    @Override
    public ModifyStatementMetaModel getMetaModel() {
        return MvelMetaModel.modifyStatementMetaModel;
    }
}
