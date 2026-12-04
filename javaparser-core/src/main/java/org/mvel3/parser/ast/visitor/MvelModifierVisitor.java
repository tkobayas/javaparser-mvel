package org.mvel3.parser.ast.visitor;

import com.github.javaparser.ast.visitor.ModifierVisitor;
import com.github.javaparser.ast.visitor.Visitable;
import com.github.javaparser.ast.Node;
import com.github.javaparser.ast.NodeList;
import org.mvel3.parser.ast.expr.BigDecimalLiteralExpr;
import com.github.javaparser.ast.comments.Comment;
import org.mvel3.parser.ast.expr.BigIntegerLiteralExpr;
import org.mvel3.parser.ast.expr.CompactWithExpression;
import com.github.javaparser.ast.expr.AssignExpr;
import com.github.javaparser.ast.expr.NameExpr;
import org.mvel3.parser.ast.expr.DrlNameExpr;
import com.github.javaparser.ast.expr.SimpleName;
import org.mvel3.parser.ast.expr.DrlxExpression;
import com.github.javaparser.ast.expr.Expression;
import org.mvel3.parser.ast.expr.FullyQualifiedInlineCastExpr;
import com.github.javaparser.ast.type.Type;
import org.mvel3.parser.ast.expr.HalfBinaryExpr;
import org.mvel3.parser.ast.expr.HalfPointFreeExpr;
import org.mvel3.parser.ast.expr.InfixOperatorExpr;
import org.mvel3.parser.ast.expr.InlineCastExpr;
import org.mvel3.parser.ast.expr.ListCreationLiteralExpressionElement;
import org.mvel3.parser.ast.expr.ListCreationLiteralExpression;
import org.mvel3.parser.ast.expr.MapCreationLiteralExpressionKeyValuePair;
import org.mvel3.parser.ast.expr.MapCreationLiteralExpression;
import org.mvel3.parser.ast.expr.ModifyStatement;
import com.github.javaparser.ast.stmt.Statement;
import org.mvel3.parser.ast.expr.NullSafeFieldAccessExpr;
import org.mvel3.parser.ast.expr.NullSafeMethodCallExpr;
import org.mvel3.parser.ast.expr.OOPathChunk;
import org.mvel3.parser.ast.expr.OOPathExpr;
import org.mvel3.parser.ast.expr.PointFreeExpr;
import org.mvel3.parser.ast.expr.TemporalLiteralChunkExpr;
import org.mvel3.parser.ast.expr.TemporalLiteralExpr;
import org.mvel3.parser.ast.expr.TemporalChunkExpr;
import org.mvel3.parser.ast.expr.TemporalLiteralInfiniteChunkExpr;
import org.mvel3.parser.ast.expr.WithStatement;

public class MvelModifierVisitor<A> extends ModifierVisitor<A> implements MvelGenericVisitor<Visitable, A> {

    @Override()
    public Visitable visit(BigDecimalLiteralExpr n, A arg) {
        if (n.getComment().isPresent()) {
            n.setComment((Comment) n.getComment().get().accept(this, arg));
        }
        return n;
    }

    @Override()
    public Visitable visit(BigIntegerLiteralExpr n, A arg) {
        if (n.getComment().isPresent()) {
            n.setComment((Comment) n.getComment().get().accept(this, arg));
        }
        return n;
    }

    @Override()
    public Visitable visit(CompactWithExpression n, A arg) {
        NodeList<AssignExpr> assignments = modifyList(n.getAssignments(), arg);
        n.setAssignments(assignments);
        n.setTarget((NameExpr) n.getTarget().accept(this, arg));
        if (n.getComment().isPresent()) {
            n.setComment((Comment) n.getComment().get().accept(this, arg));
        }
        return n;
    }

    @Override()
    public Visitable visit(DrlNameExpr n, A arg) {
        n.setName((SimpleName) n.getName().accept(this, arg));
        if (n.getComment().isPresent()) {
            n.setComment((Comment) n.getComment().get().accept(this, arg));
        }
        return n;
    }

    @Override()
    public Visitable visit(DrlxExpression n, A arg) {
        n.setBind((SimpleName) n.getBind().accept(this, arg));
        n.setExpr((Expression) n.getExpr().accept(this, arg));
        if (n.getComment().isPresent()) {
            n.setComment((Comment) n.getComment().get().accept(this, arg));
        }
        return n;
    }

    @Override()
    public Visitable visit(FullyQualifiedInlineCastExpr n, A arg) {
        n.setExpression((Expression) n.getExpression().accept(this, arg));
        n.setType((Type) n.getType().accept(this, arg));
        if (n.getComment().isPresent()) {
            n.setComment((Comment) n.getComment().get().accept(this, arg));
        }
        return n;
    }

    @Override()
    public Visitable visit(HalfBinaryExpr n, A arg) {
        n.setRight((Expression) n.getRight().accept(this, arg));
        if (n.getComment().isPresent()) {
            n.setComment((Comment) n.getComment().get().accept(this, arg));
        }
        return n;
    }

    @Override()
    public Visitable visit(HalfPointFreeExpr n, A arg) {
        n.setArg1((Expression) n.getArg1().accept(this, arg));
        n.setArg2((Expression) n.getArg2().accept(this, arg));
        n.setArg3((Expression) n.getArg3().accept(this, arg));
        n.setArg4((Expression) n.getArg4().accept(this, arg));
        n.setOperator((SimpleName) n.getOperator().accept(this, arg));
        NodeList<Expression> right = modifyList(n.getRight(), arg);
        n.setRight(right);
        if (n.getComment().isPresent()) {
            n.setComment((Comment) n.getComment().get().accept(this, arg));
        }
        return n;
    }

    @Override()
    public Visitable visit(InfixOperatorExpr n, A arg) {
        NodeList<Expression> arguments = modifyList(n.getArguments(), arg);
        n.setArguments(arguments);
        n.setLeft((Expression) n.getLeft().accept(this, arg));
        n.setOperator((SimpleName) n.getOperator().accept(this, arg));
        n.setRight((Expression) n.getRight().accept(this, arg));
        if (n.getComment().isPresent()) {
            n.setComment((Comment) n.getComment().get().accept(this, arg));
        }
        return n;
    }

    @Override()
    public Visitable visit(InlineCastExpr n, A arg) {
        n.setExpression((Expression) n.getExpression().accept(this, arg));
        n.setType((Type) n.getType().accept(this, arg));
        if (n.getComment().isPresent()) {
            n.setComment((Comment) n.getComment().get().accept(this, arg));
        }
        return n;
    }

    @Override()
    public Visitable visit(ListCreationLiteralExpressionElement n, A arg) {
        n.setValue((Expression) n.getValue().accept(this, arg));
        if (n.getComment().isPresent()) {
            n.setComment((Comment) n.getComment().get().accept(this, arg));
        }
        return n;
    }

    @Override()
    public Visitable visit(ListCreationLiteralExpression n, A arg) {
        NodeList<Expression> expressions = modifyList(n.getExpressions(), arg);
        n.setExpressions(expressions);
        if (n.getComment().isPresent()) {
            n.setComment((Comment) n.getComment().get().accept(this, arg));
        }
        return n;
    }

    @Override()
    public Visitable visit(MapCreationLiteralExpressionKeyValuePair n, A arg) {
        n.setKey((Expression) n.getKey().accept(this, arg));
        n.setValue((Expression) n.getValue().accept(this, arg));
        if (n.getComment().isPresent()) {
            n.setComment((Comment) n.getComment().get().accept(this, arg));
        }
        return n;
    }

    @Override()
    public Visitable visit(MapCreationLiteralExpression n, A arg) {
        NodeList<Expression> expressions = modifyList(n.getExpressions(), arg);
        n.setExpressions(expressions);
        if (n.getComment().isPresent()) {
            n.setComment((Comment) n.getComment().get().accept(this, arg));
        }
        return n;
    }

    @Override()
    public Visitable visit(ModifyStatement n, A arg) {
        NodeList<Statement> expressions = modifyList(n.getExpressions(), arg);
        n.setExpressions(expressions);
        n.setTarget((Expression) n.getTarget().accept(this, arg));
        if (n.getComment().isPresent()) {
            n.setComment((Comment) n.getComment().get().accept(this, arg));
        }
        return n;
    }

    @Override()
    public Visitable visit(NullSafeFieldAccessExpr n, A arg) {
        n.setName((SimpleName) n.getName().accept(this, arg));
        n.setScope((Expression) n.getScope().accept(this, arg));
        NodeList<Type> typeArguments = modifyList(n.getTypeArguments(), arg);
        n.setTypeArguments(typeArguments);
        if (n.getComment().isPresent()) {
            n.setComment((Comment) n.getComment().get().accept(this, arg));
        }
        return n;
    }

    @Override()
    public Visitable visit(NullSafeMethodCallExpr n, A arg) {
        NodeList<Expression> arguments = modifyList(n.getArguments(), arg);
        n.setArguments(arguments);
        n.setName((SimpleName) n.getName().accept(this, arg));
        if (n.getScope().isPresent()) {
            n.setScope((Expression) n.getScope().get().accept(this, arg));
        }
        NodeList<Type> typeArguments = modifyList(n.getTypeArguments(), arg);
        n.setTypeArguments(typeArguments);
        if (n.getComment().isPresent()) {
            n.setComment((Comment) n.getComment().get().accept(this, arg));
        }
        return n;
    }

    @Override()
    public Visitable visit(OOPathChunk n, A arg) {
        NodeList<DrlxExpression> condition = modifyList(n.getCondition(), arg);
        n.setCondition(condition);
        n.setField((SimpleName) n.getField().accept(this, arg));
        if (n.getInlineCast().isPresent()) {
            n.setInlineCast((SimpleName) n.getInlineCast().get().accept(this, arg));
        }
        if (n.getComment().isPresent()) {
            n.setComment((Comment) n.getComment().get().accept(this, arg));
        }
        return n;
    }

    @Override()
    public Visitable visit(OOPathExpr n, A arg) {
        NodeList<OOPathChunk> chunks = modifyList(n.getChunks(), arg);
        n.setChunks(chunks);
        if (n.getComment().isPresent()) {
            n.setComment((Comment) n.getComment().get().accept(this, arg));
        }
        return n;
    }

    @Override()
    public Visitable visit(PointFreeExpr n, A arg) {
        n.setArg1((Expression) n.getArg1().accept(this, arg));
        n.setArg2((Expression) n.getArg2().accept(this, arg));
        n.setArg3((Expression) n.getArg3().accept(this, arg));
        n.setArg4((Expression) n.getArg4().accept(this, arg));
        n.setLeft((Expression) n.getLeft().accept(this, arg));
        n.setOperator((SimpleName) n.getOperator().accept(this, arg));
        NodeList<Expression> right = modifyList(n.getRight(), arg);
        n.setRight(right);
        if (n.getComment().isPresent()) {
            n.setComment((Comment) n.getComment().get().accept(this, arg));
        }
        return n;
    }

    @Override()
    public Visitable visit(TemporalLiteralChunkExpr n, A arg) {
        if (n.getComment().isPresent()) {
            n.setComment((Comment) n.getComment().get().accept(this, arg));
        }
        return n;
    }

    @Override()
    public Visitable visit(TemporalLiteralExpr n, A arg) {
        NodeList<TemporalChunkExpr> chunks = modifyList(n.getChunks(), arg);
        n.setChunks(chunks);
        if (n.getComment().isPresent()) {
            n.setComment((Comment) n.getComment().get().accept(this, arg));
        }
        return n;
    }

    @Override()
    public Visitable visit(TemporalLiteralInfiniteChunkExpr n, A arg) {
        if (n.getComment().isPresent()) {
            n.setComment((Comment) n.getComment().get().accept(this, arg));
        }
        return n;
    }

    @Override()
    public Visitable visit(WithStatement n, A arg) {
        NodeList<Statement> expressions = modifyList(n.getExpressions(), arg);
        n.setExpressions(expressions);
        n.setTarget((Expression) n.getTarget().accept(this, arg));
        if (n.getComment().isPresent()) {
            n.setComment((Comment) n.getComment().get().accept(this, arg));
        }
        return n;
    }
}
