// Generated from /home/rodolphe/kot/src/main/antlr4/kot/antlr/Kot.g4 by ANTLR 4.13.1

import kot.ast.*;
import kot.ast.var.*;
import kot.ast.function.CallExp;
import java.util.*;
import kot.antlr.*;
import kot.ast.type.*;
import kot.ast.function.FunctionDec;
import kot.ast.function.ReturnExp;
import kot.ast.OpExp;
import kot.utils.Op;
import kot.utils.Position;

import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link KotParser}.
 */
public interface KotListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link KotParser#ast}.
	 * @param ctx the parse tree
	 */
	void enterAst(KotParser.AstContext ctx);
	/**
	 * Exit a parse tree produced by {@link KotParser#ast}.
	 * @param ctx the parse tree
	 */
	void exitAst(KotParser.AstContext ctx);
	/**
	 * Enter a parse tree produced by {@link KotParser#seqExp}.
	 * @param ctx the parse tree
	 */
	void enterSeqExp(KotParser.SeqExpContext ctx);
	/**
	 * Exit a parse tree produced by {@link KotParser#seqExp}.
	 * @param ctx the parse tree
	 */
	void exitSeqExp(KotParser.SeqExpContext ctx);
	/**
	 * Enter a parse tree produced by {@link KotParser#stmt}.
	 * @param ctx the parse tree
	 */
	void enterStmt(KotParser.StmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link KotParser#stmt}.
	 * @param ctx the parse tree
	 */
	void exitStmt(KotParser.StmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link KotParser#type}.
	 * @param ctx the parse tree
	 */
	void enterType(KotParser.TypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link KotParser#type}.
	 * @param ctx the parse tree
	 */
	void exitType(KotParser.TypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link KotParser#var}.
	 * @param ctx the parse tree
	 */
	void enterVar(KotParser.VarContext ctx);
	/**
	 * Exit a parse tree produced by {@link KotParser#var}.
	 * @param ctx the parse tree
	 */
	void exitVar(KotParser.VarContext ctx);
	/**
	 * Enter a parse tree produced by {@link KotParser#varList}.
	 * @param ctx the parse tree
	 */
	void enterVarList(KotParser.VarListContext ctx);
	/**
	 * Exit a parse tree produced by {@link KotParser#varList}.
	 * @param ctx the parse tree
	 */
	void exitVarList(KotParser.VarListContext ctx);
	/**
	 * Enter a parse tree produced by {@link KotParser#argList}.
	 * @param ctx the parse tree
	 */
	void enterArgList(KotParser.ArgListContext ctx);
	/**
	 * Exit a parse tree produced by {@link KotParser#argList}.
	 * @param ctx the parse tree
	 */
	void exitArgList(KotParser.ArgListContext ctx);
	/**
	 * Enter a parse tree produced by {@link KotParser#callExp}.
	 * @param ctx the parse tree
	 */
	void enterCallExp(KotParser.CallExpContext ctx);
	/**
	 * Exit a parse tree produced by {@link KotParser#callExp}.
	 * @param ctx the parse tree
	 */
	void exitCallExp(KotParser.CallExpContext ctx);
	/**
	 * Enter a parse tree produced by {@link KotParser#varDec}.
	 * @param ctx the parse tree
	 */
	void enterVarDec(KotParser.VarDecContext ctx);
	/**
	 * Exit a parse tree produced by {@link KotParser#varDec}.
	 * @param ctx the parse tree
	 */
	void exitVarDec(KotParser.VarDecContext ctx);
	/**
	 * Enter a parse tree produced by {@link KotParser#for}.
	 * @param ctx the parse tree
	 */
	void enterFor(KotParser.ForContext ctx);
	/**
	 * Exit a parse tree produced by {@link KotParser#for}.
	 * @param ctx the parse tree
	 */
	void exitFor(KotParser.ForContext ctx);
	/**
	 * Enter a parse tree produced by {@link KotParser#if}.
	 * @param ctx the parse tree
	 */
	void enterIf(KotParser.IfContext ctx);
	/**
	 * Exit a parse tree produced by {@link KotParser#if}.
	 * @param ctx the parse tree
	 */
	void exitIf(KotParser.IfContext ctx);
	/**
	 * Enter a parse tree produced by {@link KotParser#elifList}.
	 * @param ctx the parse tree
	 */
	void enterElifList(KotParser.ElifListContext ctx);
	/**
	 * Exit a parse tree produced by {@link KotParser#elifList}.
	 * @param ctx the parse tree
	 */
	void exitElifList(KotParser.ElifListContext ctx);
	/**
	 * Enter a parse tree produced by {@link KotParser#elif}.
	 * @param ctx the parse tree
	 */
	void enterElif(KotParser.ElifContext ctx);
	/**
	 * Exit a parse tree produced by {@link KotParser#elif}.
	 * @param ctx the parse tree
	 */
	void exitElif(KotParser.ElifContext ctx);
	/**
	 * Enter a parse tree produced by {@link KotParser#else}.
	 * @param ctx the parse tree
	 */
	void enterElse(KotParser.ElseContext ctx);
	/**
	 * Exit a parse tree produced by {@link KotParser#else}.
	 * @param ctx the parse tree
	 */
	void exitElse(KotParser.ElseContext ctx);
	/**
	 * Enter a parse tree produced by {@link KotParser#while}.
	 * @param ctx the parse tree
	 */
	void enterWhile(KotParser.WhileContext ctx);
	/**
	 * Exit a parse tree produced by {@link KotParser#while}.
	 * @param ctx the parse tree
	 */
	void exitWhile(KotParser.WhileContext ctx);
	/**
	 * Enter a parse tree produced by {@link KotParser#return}.
	 * @param ctx the parse tree
	 */
	void enterReturn(KotParser.ReturnContext ctx);
	/**
	 * Exit a parse tree produced by {@link KotParser#return}.
	 * @param ctx the parse tree
	 */
	void exitReturn(KotParser.ReturnContext ctx);
	/**
	 * Enter a parse tree produced by {@link KotParser#exp}.
	 * @param ctx the parse tree
	 */
	void enterExp(KotParser.ExpContext ctx);
	/**
	 * Exit a parse tree produced by {@link KotParser#exp}.
	 * @param ctx the parse tree
	 */
	void exitExp(KotParser.ExpContext ctx);
}