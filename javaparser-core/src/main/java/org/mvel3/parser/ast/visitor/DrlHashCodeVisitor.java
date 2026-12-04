package org.mvel3.parser.ast.visitor;

import org.mvel3.parser.ast.visitor.MvelHashCodeVisitor;
import org.mvel3.parser.ast.expr.RuleBody;
import org.mvel3.parser.ast.expr.RuleConsequence;
import org.mvel3.parser.ast.expr.RuleDeclaration;
import org.mvel3.parser.ast.expr.RuleJoinedPatterns;
import org.mvel3.parser.ast.expr.RulePattern;

public class DrlHashCodeVisitor extends MvelHashCodeVisitor implements DrlGenericVisitor<Integer, Void> {

    @Override()
    public Integer visit(RuleBody n, Void arg) {
        return n.getItems().hashCode();
    }

    @Override()
    public Integer visit(RuleConsequence n, Void arg) {
        return n.getStatement().hashCode();
    }

    @Override()
    public Integer visit(RuleDeclaration n, Void arg) {
        return n.getRuleBody().hashCode();
    }

    @Override()
    public Integer visit(RuleJoinedPatterns n, Void arg) {
        return n.getItems().hashCode();
    }

    @Override()
    public Integer visit(RulePattern n, Void arg) {
        return n.getBind().hashCode();
    }
}
