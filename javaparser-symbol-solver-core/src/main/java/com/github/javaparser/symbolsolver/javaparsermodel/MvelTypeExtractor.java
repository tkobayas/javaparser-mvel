package com.github.javaparser.symbolsolver.javaparsermodel;

import com.github.javaparser.resolution.Solver;
import com.github.javaparser.resolution.TypeSolver;
import com.github.javaparser.resolution.UnsolvedSymbolException;
import com.github.javaparser.resolution.model.Value;
import com.github.javaparser.resolution.types.ResolvedPrimitiveType;
import com.github.javaparser.resolution.types.ResolvedType;
import com.github.javaparser.resolution.types.ResolvedVoidType;
import com.github.javaparser.resolution.model.typesystem.LazyType;
import com.github.javaparser.resolution.model.typesystem.ReferenceTypeImpl;
import org.mvel3.parser.ast.expr.BigDecimalLiteralExpr;
import org.mvel3.parser.ast.expr.BigIntegerLiteralExpr;
import org.mvel3.parser.ast.expr.CompactWithExpression;
import org.mvel3.parser.ast.expr.DrlNameExpr;
import org.mvel3.parser.ast.expr.DrlxExpression;
import org.mvel3.parser.ast.expr.FullyQualifiedInlineCastExpr;
import org.mvel3.parser.ast.expr.HalfBinaryExpr;
import org.mvel3.parser.ast.expr.HalfPointFreeExpr;
import org.mvel3.parser.ast.expr.InfixOperatorExpr;
import org.mvel3.parser.ast.expr.InlineCastExpr;
import org.mvel3.parser.ast.expr.ListCreationLiteralExpression;
import org.mvel3.parser.ast.expr.ListCreationLiteralExpressionElement;
import org.mvel3.parser.ast.expr.MapCreationLiteralExpression;
import org.mvel3.parser.ast.expr.MapCreationLiteralExpressionKeyValuePair;
import org.mvel3.parser.ast.expr.ModifyStatement;
import org.mvel3.parser.ast.expr.NullSafeFieldAccessExpr;
import org.mvel3.parser.ast.expr.NullSafeMethodCallExpr;
import org.mvel3.parser.ast.expr.OOPathChunk;
import org.mvel3.parser.ast.expr.OOPathExpr;
import org.mvel3.parser.ast.expr.PointFreeExpr;
import org.mvel3.parser.ast.expr.RuleBody;
import org.mvel3.parser.ast.expr.RuleConsequence;
import org.mvel3.parser.ast.expr.RuleDeclaration;
import org.mvel3.parser.ast.expr.RuleJoinedPatterns;
import org.mvel3.parser.ast.expr.RulePattern;
import org.mvel3.parser.ast.expr.TemporalLiteralChunkExpr;
import org.mvel3.parser.ast.expr.TemporalLiteralExpr;
import org.mvel3.parser.ast.expr.TemporalLiteralInfiniteChunkExpr;
import org.mvel3.parser.ast.expr.WithStatement;

import java.util.Optional;

public class MvelTypeExtractor extends TypeExtractor {

    private final ResolvedType bigDecimalReferenceType;
    private final ResolvedType bigIntegerReferenceType;
    private final ResolvedType listReferenceType;
    private final ResolvedType mapReferenceType;
    private final ResolvedType mapEntryReferenceType;
    private final ResolvedType objectReferenceType;

    public MvelTypeExtractor(TypeSolver typeSolver, JavaParserFacade facade) {
        super(typeSolver, facade);
        bigDecimalReferenceType = new LazyType(v -> new ReferenceTypeImpl(typeSolver.solveType("java.math.BigDecimal")));
        bigIntegerReferenceType = new LazyType(v -> new ReferenceTypeImpl(typeSolver.solveType("java.math.BigInteger")));
        listReferenceType = new LazyType(v -> new ReferenceTypeImpl(typeSolver.solveType("java.util.List")));
        mapReferenceType = new LazyType(v -> new ReferenceTypeImpl(typeSolver.solveType("java.util.Map")));
        mapEntryReferenceType = new LazyType(v -> new ReferenceTypeImpl(typeSolver.solveType("java.util.Map.Entry")));
        objectReferenceType = new LazyType(v -> new ReferenceTypeImpl(typeSolver.solveType(JAVA_LANG_OBJECT)));
    }

    public ResolvedType visit(InlineCastExpr node, Boolean solveLambdas) {
        return facade.convertToUsage(node.getType(), JavaParserFactory.getContext(node, typeSolver));
    }

    public ResolvedType visit(FullyQualifiedInlineCastExpr node, Boolean solveLambdas) {
        return facade.convertToUsage(node.getType(), JavaParserFactory.getContext(node, typeSolver));
    }

    public ResolvedType visit(HalfBinaryExpr node, Boolean solveLambdas) {
        return ResolvedPrimitiveType.BOOLEAN;
    }

    public ResolvedType visit(HalfPointFreeExpr node, Boolean solveLambdas) {
        return ResolvedPrimitiveType.BOOLEAN;
    }

    public ResolvedType visit(PointFreeExpr node, Boolean solveLambdas) {
        return ResolvedPrimitiveType.BOOLEAN;
    }

    public ResolvedType visit(ListCreationLiteralExpression node, Boolean solveLambdas) {
        return listReferenceType;
    }

    public ResolvedType visit(ListCreationLiteralExpressionElement node, Boolean solveLambdas) {
        return node.getValue().accept(this, solveLambdas);
    }

    public ResolvedType visit(MapCreationLiteralExpression node, Boolean solveLambdas) {
        return mapReferenceType;
    }

    public ResolvedType visit(MapCreationLiteralExpressionKeyValuePair node, Boolean solveLambdas) {
        return mapEntryReferenceType;
    }

    public ResolvedType visit(NullSafeFieldAccessExpr node, Boolean solveLambdas) {
        Optional<Value> value = createSolver().solveSymbolAsValue(node.getName().getId(), node.getScope());
        if (value.isPresent()) {
            return value.get().getType();
        }
        throw new UnsolvedSymbolException(node.getName().getId());
    }

    public ResolvedType visit(NullSafeMethodCallExpr node, Boolean solveLambdas) {
        return node.getScope()
                .map(scope -> scope.accept(this, solveLambdas))
                .orElseThrow(() -> new IllegalStateException("Null-safe method call without scope: " + node));
    }

    public ResolvedType visit(OOPathExpr node, Boolean solveLambdas) {
        return objectReferenceType;
    }

    public ResolvedType visit(OOPathChunk node, Boolean solveLambdas) {
        return objectReferenceType;
    }

    public ResolvedType visit(RuleDeclaration node, Boolean solveLambdas) {
        return objectReferenceType;
    }

    public ResolvedType visit(RuleBody node, Boolean solveLambdas) {
        return objectReferenceType;
    }

    public ResolvedType visit(RulePattern node, Boolean solveLambdas) {
        return objectReferenceType;
    }

    public ResolvedType visit(RuleJoinedPatterns node, Boolean solveLambdas) {
        return objectReferenceType;
    }

    public ResolvedType visit(RuleConsequence node, Boolean solveLambdas) {
        return objectReferenceType;
    }

    public ResolvedType visit(TemporalLiteralExpr node, Boolean solveLambdas) {
        return objectReferenceType;
    }

    public ResolvedType visit(TemporalLiteralChunkExpr node, Boolean solveLambdas) {
        return ResolvedPrimitiveType.INT;
    }

    public ResolvedType visit(TemporalLiteralInfiniteChunkExpr node, Boolean solveLambdas) {
        return objectReferenceType;
    }

    public ResolvedType visit(ModifyStatement node, Boolean solveLambdas) {
        return ResolvedVoidType.INSTANCE;
    }

    public ResolvedType visit(WithStatement node, Boolean solveLambdas) {
        return ResolvedVoidType.INSTANCE;
    }

    public ResolvedType visit(CompactWithExpression node, Boolean solveLambdas) {
        return node.getTarget().accept(this, solveLambdas);
    }

    public ResolvedType visit(BigIntegerLiteralExpr node, Boolean solveLambdas) {
        return bigIntegerReferenceType;
    }

    public ResolvedType visit(BigDecimalLiteralExpr node, Boolean solveLambdas) {
        return bigDecimalReferenceType;
    }

    public ResolvedType visit(DrlNameExpr node, Boolean solveLambdas) {
        return visit((com.github.javaparser.ast.expr.NameExpr) node, solveLambdas);
    }

    public ResolvedType visit(DrlxExpression node, Boolean solveLambdas) {
        return node.getExpr().accept(this, solveLambdas);
    }

    public ResolvedType visit(InfixOperatorExpr node, Boolean solveLambdas) {
        return objectReferenceType;
    }
}
