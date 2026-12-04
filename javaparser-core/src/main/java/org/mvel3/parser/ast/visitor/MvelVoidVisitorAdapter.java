package org.mvel3.parser.ast.visitor;

import com.github.javaparser.ast.visitor.VoidVisitorAdapter;
import org.mvel3.parser.ast.expr.BigDecimalLiteralExpr;
import org.mvel3.parser.ast.expr.BigIntegerLiteralExpr;
import org.mvel3.parser.ast.expr.DrlxExpression;
import org.mvel3.parser.ast.expr.FullyQualifiedInlineCastExpr;
import org.mvel3.parser.ast.expr.HalfBinaryExpr;
import org.mvel3.parser.ast.expr.HalfPointFreeExpr;
import org.mvel3.parser.ast.expr.InlineCastExpr;
import org.mvel3.parser.ast.expr.ListCreationLiteralExpressionElement;
import org.mvel3.parser.ast.expr.ListCreationLiteralExpression;
import org.mvel3.parser.ast.expr.MapCreationLiteralExpressionKeyValuePair;
import org.mvel3.parser.ast.expr.MapCreationLiteralExpression;
import org.mvel3.parser.ast.expr.ModifyStatement;
import org.mvel3.parser.ast.expr.NullSafeFieldAccessExpr;
import org.mvel3.parser.ast.expr.NullSafeMethodCallExpr;
import org.mvel3.parser.ast.expr.OOPathChunk;
import org.mvel3.parser.ast.expr.OOPathExpr;
import org.mvel3.parser.ast.expr.PointFreeExpr;
import org.mvel3.parser.ast.expr.TemporalLiteralChunkExpr;
import org.mvel3.parser.ast.expr.TemporalLiteralExpr;
import org.mvel3.parser.ast.expr.TemporalLiteralInfiniteChunkExpr;
import org.mvel3.parser.ast.expr.WithStatement;

public class MvelVoidVisitorAdapter<A> extends VoidVisitorAdapter<A> implements MvelVoidVisitor<A> {

    @Override()
    public void visit(BigDecimalLiteralExpr n, A arg) {
        n.getComment().ifPresent(l -> l.accept(this, arg));
    }

    @Override()
    public void visit(BigIntegerLiteralExpr n, A arg) {
        n.getComment().ifPresent(l -> l.accept(this, arg));
    }

    @Override()
    public void visit(DrlxExpression n, A arg) {
        n.getBind().accept(this, arg);
        n.getExpr().accept(this, arg);
        n.getComment().ifPresent(l -> l.accept(this, arg));
    }

    @Override()
    public void visit(FullyQualifiedInlineCastExpr n, A arg) {
        n.getExpression().accept(this, arg);
        n.getType().accept(this, arg);
        n.getComment().ifPresent(l -> l.accept(this, arg));
    }

    @Override()
    public void visit(HalfBinaryExpr n, A arg) {
        n.getRight().accept(this, arg);
        n.getComment().ifPresent(l -> l.accept(this, arg));
    }

    @Override()
    public void visit(HalfPointFreeExpr n, A arg) {
        n.getArg1().accept(this, arg);
        n.getArg2().accept(this, arg);
        n.getArg3().accept(this, arg);
        n.getArg4().accept(this, arg);
        n.getOperator().accept(this, arg);
        n.getRight().forEach(p -> p.accept(this, arg));
        n.getComment().ifPresent(l -> l.accept(this, arg));
    }

    @Override()
    public void visit(InlineCastExpr n, A arg) {
        n.getExpression().accept(this, arg);
        n.getType().accept(this, arg);
        n.getComment().ifPresent(l -> l.accept(this, arg));
    }

    @Override()
    public void visit(ListCreationLiteralExpressionElement n, A arg) {
        n.getValue().accept(this, arg);
        n.getComment().ifPresent(l -> l.accept(this, arg));
    }

    @Override()
    public void visit(ListCreationLiteralExpression n, A arg) {
        n.getExpressions().forEach(p -> p.accept(this, arg));
        n.getComment().ifPresent(l -> l.accept(this, arg));
    }

    @Override()
    public void visit(MapCreationLiteralExpressionKeyValuePair n, A arg) {
        n.getKey().accept(this, arg);
        n.getValue().accept(this, arg);
        n.getComment().ifPresent(l -> l.accept(this, arg));
    }

    @Override()
    public void visit(MapCreationLiteralExpression n, A arg) {
        n.getExpressions().forEach(p -> p.accept(this, arg));
        n.getComment().ifPresent(l -> l.accept(this, arg));
    }

    @Override()
    public void visit(ModifyStatement n, A arg) {
        n.getExpressions().forEach(p -> p.accept(this, arg));
        n.getTarget().accept(this, arg);
        n.getComment().ifPresent(l -> l.accept(this, arg));
    }

    @Override()
    public void visit(NullSafeFieldAccessExpr n, A arg) {
        n.getName().accept(this, arg);
        n.getScope().accept(this, arg);
        n.getTypeArguments().ifPresent(l -> l.forEach(v -> v.accept(this, arg)));
        n.getComment().ifPresent(l -> l.accept(this, arg));
    }

    @Override()
    public void visit(NullSafeMethodCallExpr n, A arg) {
        n.getArguments().forEach(p -> p.accept(this, arg));
        n.getName().accept(this, arg);
        n.getScope().ifPresent(l -> l.accept(this, arg));
        n.getTypeArguments().ifPresent(l -> l.forEach(v -> v.accept(this, arg)));
        n.getComment().ifPresent(l -> l.accept(this, arg));
    }

    @Override()
    public void visit(OOPathChunk n, A arg) {
        n.getCondition().forEach(p -> p.accept(this, arg));
        n.getField().accept(this, arg);
        n.getInlineCast().ifPresent(l -> l.accept(this, arg));
        n.getComment().ifPresent(l -> l.accept(this, arg));
    }

    @Override()
    public void visit(OOPathExpr n, A arg) {
        n.getChunks().forEach(p -> p.accept(this, arg));
        n.getComment().ifPresent(l -> l.accept(this, arg));
    }

    @Override()
    public void visit(PointFreeExpr n, A arg) {
        n.getArg1().accept(this, arg);
        n.getArg2().accept(this, arg);
        n.getArg3().accept(this, arg);
        n.getArg4().accept(this, arg);
        n.getLeft().accept(this, arg);
        n.getOperator().accept(this, arg);
        n.getRight().forEach(p -> p.accept(this, arg));
        n.getComment().ifPresent(l -> l.accept(this, arg));
    }

    @Override()
    public void visit(TemporalLiteralChunkExpr n, A arg) {
        n.getComment().ifPresent(l -> l.accept(this, arg));
    }

    @Override()
    public void visit(TemporalLiteralExpr n, A arg) {
        n.getChunks().forEach(p -> p.accept(this, arg));
        n.getComment().ifPresent(l -> l.accept(this, arg));
    }

    @Override()
    public void visit(TemporalLiteralInfiniteChunkExpr n, A arg) {
        n.getComment().ifPresent(l -> l.accept(this, arg));
    }

    @Override()
    public void visit(WithStatement n, A arg) {
        n.getExpressions().forEach(p -> p.accept(this, arg));
        n.getTarget().accept(this, arg);
        n.getComment().ifPresent(l -> l.accept(this, arg));
    }
}
