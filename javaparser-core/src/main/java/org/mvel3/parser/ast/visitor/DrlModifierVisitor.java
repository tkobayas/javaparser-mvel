package org.mvel3.parser.ast.visitor;

import org.mvel3.parser.ast.visitor.MvelModifierVisitor;
import com.github.javaparser.ast.visitor.Visitable;
import com.github.javaparser.ast.Node;
import com.github.javaparser.ast.NodeList;
import org.mvel3.parser.ast.expr.RuleBody;
import org.mvel3.parser.ast.expr.RuleItem;
import com.github.javaparser.ast.comments.Comment;
import org.mvel3.parser.ast.expr.RuleConsequence;
import com.github.javaparser.ast.stmt.Statement;
import org.mvel3.parser.ast.expr.RuleDeclaration;
import com.github.javaparser.ast.body.BodyDeclaration;
import com.github.javaparser.ast.Modifier;
import com.github.javaparser.ast.expr.SimpleName;
import com.github.javaparser.ast.expr.AnnotationExpr;
import org.mvel3.parser.ast.expr.RuleJoinedPatterns;
import org.mvel3.parser.ast.expr.RulePattern;
import org.mvel3.parser.ast.expr.OOPathExpr;

public class DrlModifierVisitor<A> extends MvelModifierVisitor<A> implements DrlGenericVisitor<Visitable, A> {

    @Override()
    public Visitable visit(RuleBody n, A arg) {
        NodeList<RuleItem> items = modifyList(n.getItems(), arg);
        n.setItems(items);
        if (n.getComment().isPresent()) {
            n.setComment((Comment) n.getComment().get().accept(this, arg));
        }
        return n;
    }

    @Override()
    public Visitable visit(RuleConsequence n, A arg) {
        n.setStatement((Statement) n.getStatement().accept(this, arg));
        if (n.getComment().isPresent()) {
            n.setComment((Comment) n.getComment().get().accept(this, arg));
        }
        return n;
    }

    @Override()
    public Visitable visit(RuleDeclaration n, A arg) {
        n.setRuleBody((RuleBody) n.getRuleBody().accept(this, arg));
        NodeList<BodyDeclaration<?>> members = modifyList(n.getMembers(), arg);
        n.setMembers(members);
        NodeList<Modifier> modifiers = modifyList(n.getModifiers(), arg);
        n.setModifiers(modifiers);
        n.setName((SimpleName) n.getName().accept(this, arg));
        NodeList<AnnotationExpr> annotations = modifyList(n.getAnnotations(), arg);
        n.setAnnotations(annotations);
        if (n.getComment().isPresent()) {
            n.setComment((Comment) n.getComment().get().accept(this, arg));
        }
        return n;
    }

    @Override()
    public Visitable visit(RuleJoinedPatterns n, A arg) {
        NodeList<RuleItem> items = modifyList(n.getItems(), arg);
        n.setItems(items);
        if (n.getComment().isPresent()) {
            n.setComment((Comment) n.getComment().get().accept(this, arg));
        }
        return n;
    }

    @Override()
    public Visitable visit(RulePattern n, A arg) {
        n.setBind((SimpleName) n.getBind().accept(this, arg));
        n.setExpr((OOPathExpr) n.getExpr().accept(this, arg));
        n.setType((SimpleName) n.getType().accept(this, arg));
        if (n.getComment().isPresent()) {
            n.setComment((Comment) n.getComment().get().accept(this, arg));
        }
        return n;
    }
}
