package org.mvel3.parser.ast.visitor;

import com.github.javaparser.ast.visitor.HashCodeVisitor;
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

public class MvelHashCodeVisitor extends HashCodeVisitor implements MvelGenericVisitor<Integer, Void> {

    @Override()
    public Integer visit(BigDecimalLiteralExpr n, Void arg) {
        return n.getValue().hashCode();
    }

    @Override()
    public Integer visit(BigIntegerLiteralExpr n, Void arg) {
        return n.getValue().hashCode();
    }

    @Override()
    public Integer visit(DrlxExpression n, Void arg) {
        return n.getBind().hashCode();
    }

    @Override()
    public Integer visit(FullyQualifiedInlineCastExpr n, Void arg) {
        return n.getExpression().hashCode();
    }

    @Override()
    public Integer visit(HalfBinaryExpr n, Void arg) {
        return n.getOperator().hashCode();
    }

    @Override()
    public Integer visit(HalfPointFreeExpr n, Void arg) {
        return n.getArg1().hashCode();
    }

    @Override()
    public Integer visit(InlineCastExpr n, Void arg) {
        return n.getExpression().hashCode();
    }

    @Override()
    public Integer visit(ListCreationLiteralExpressionElement n, Void arg) {
        return n.getValue().hashCode();
    }

    @Override()
    public Integer visit(ListCreationLiteralExpression n, Void arg) {
        return n.getExpressions().hashCode();
    }

    @Override()
    public Integer visit(MapCreationLiteralExpressionKeyValuePair n, Void arg) {
        return n.getKey().hashCode();
    }

    @Override()
    public Integer visit(MapCreationLiteralExpression n, Void arg) {
        return n.getExpressions().hashCode();
    }

    @Override()
    public Integer visit(ModifyStatement n, Void arg) {
        return n.getExpressions().hashCode();
    }

    @Override()
    public Integer visit(NullSafeFieldAccessExpr n, Void arg) {
        return n.getName().hashCode();
    }

    @Override()
    public Integer visit(NullSafeMethodCallExpr n, Void arg) {
        return n.getArguments().hashCode();
    }

    @Override()
    public Integer visit(OOPathChunk n, Void arg) {
        return n.getCondition().hashCode();
    }

    @Override()
    public Integer visit(OOPathExpr n, Void arg) {
        return n.getChunks().hashCode();
    }

    @Override()
    public Integer visit(PointFreeExpr n, Void arg) {
        return n.getArg1().hashCode();
    }

    @Override()
    public Integer visit(TemporalLiteralChunkExpr n, Void arg) {
        return n.getTimeUnit().hashCode();
    }

    @Override()
    public Integer visit(TemporalLiteralExpr n, Void arg) {
        return n.getChunks().hashCode();
    }

    @Override()
    public Integer visit(TemporalLiteralInfiniteChunkExpr n, Void arg) {
        return n.getTimeUnit().hashCode();
    }

    @Override()
    public Integer visit(WithStatement n, Void arg) {
        return n.getExpressions().hashCode();
    }
}
