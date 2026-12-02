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

import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class KotParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9, 
		T__9=10, T__10=11, T__11=12, T__12=13, T__13=14, T__14=15, T__15=16, T__16=17, 
		T__17=18, T__18=19, T__19=20, T__20=21, T__21=22, T__22=23, T__23=24, 
		T__24=25, INT_NAME=26, FLOAT_NAME=27, STRING_NAME=28, BOOL_NAME=29, VOID_NAME=30, 
		RETURN=31, INT=32, FLOAT=33, STRING=34, ID=35, WS=36, LINE_COMMENT=37, 
		BLOCK_COMMENT=38;
	public static final int
		RULE_ast = 0, RULE_seqExp = 1, RULE_stmt = 2, RULE_type = 3, RULE_var = 4, 
		RULE_varList = 5, RULE_argList = 6, RULE_callExp = 7, RULE_varDec = 8, 
		RULE_for = 9, RULE_if = 10, RULE_elifList = 11, RULE_elif = 12, RULE_else = 13, 
		RULE_while = 14, RULE_return = 15, RULE_exp = 16;
	private static String[] makeRuleNames() {
		return new String[] {
			"ast", "seqExp", "stmt", "type", "var", "varList", "argList", "callExp", 
			"varDec", "for", "if", "elifList", "elif", "else", "while", "return", 
			"exp"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "';'", "'('", "')'", "'{'", "'}'", "','", "'='", "'for'", "'if'", 
			"'elif'", "'else'", "'while'", "'break'", "'*'", "'/'", "'+'", "'-'", 
			"'++'", "'--'", "'<'", "'<='", "'>'", "'>='", "'=='", "'!='", "'int'", 
			"'float'", "'string'", "'bool'", "'void'", "'return'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, "INT_NAME", "FLOAT_NAME", "STRING_NAME", "BOOL_NAME", "VOID_NAME", 
			"RETURN", "INT", "FLOAT", "STRING", "ID", "WS", "LINE_COMMENT", "BLOCK_COMMENT"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "Kot.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public KotParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AstContext extends ParserRuleContext {
		public Ast node;
		public SeqExpContext s;
		public TerminalNode EOF() { return getToken(KotParser.EOF, 0); }
		public List<SeqExpContext> seqExp() {
			return getRuleContexts(SeqExpContext.class);
		}
		public SeqExpContext seqExp(int i) {
			return getRuleContext(SeqExpContext.class,i);
		}
		public AstContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ast; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof KotListener ) ((KotListener)listener).enterAst(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof KotListener ) ((KotListener)listener).exitAst(this);
		}
	}

	public final AstContext ast() throws RecognitionException {
		AstContext _localctx = new AstContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_ast);
		 ((AstContext)_localctx).node =  new Ast(); 
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(39);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 60062446340L) != 0)) {
				{
				{
				setState(34);
				((AstContext)_localctx).s = seqExp();
				 _localctx.node.exps.add(((AstContext)_localctx).s.node); 
				}
				}
				setState(41);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(42);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SeqExpContext extends ParserRuleContext {
		public SeqExp node;
		public StmtContext s;
		public List<StmtContext> stmt() {
			return getRuleContexts(StmtContext.class);
		}
		public StmtContext stmt(int i) {
			return getRuleContext(StmtContext.class,i);
		}
		public SeqExpContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_seqExp; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof KotListener ) ((KotListener)listener).enterSeqExp(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof KotListener ) ((KotListener)listener).exitSeqExp(this);
		}
	}

	public final SeqExpContext seqExp() throws RecognitionException {
		SeqExpContext _localctx = new SeqExpContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_seqExp);
		 ((SeqExpContext)_localctx).node =  new SeqExp(new Position(_localctx.start.getLine(), _localctx.start.getCharPositionInLine())); 
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(47); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(44);
					((SeqExpContext)_localctx).s = stmt();
					 _localctx.node.add(((SeqExpContext)_localctx).s.node); 
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(49); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,1,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StmtContext extends ParserRuleContext {
		public Exp node;
		public ExpContext e;
		public TypeContext t;
		public Token ID;
		public VarListContext l;
		public SeqExpContext s;
		public IfContext i;
		public ForContext f;
		public WhileContext w;
		public ReturnContext r;
		public ExpContext exp() {
			return getRuleContext(ExpContext.class,0);
		}
		public TerminalNode ID() { return getToken(KotParser.ID, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public VarListContext varList() {
			return getRuleContext(VarListContext.class,0);
		}
		public SeqExpContext seqExp() {
			return getRuleContext(SeqExpContext.class,0);
		}
		public IfContext if_() {
			return getRuleContext(IfContext.class,0);
		}
		public ForContext for_() {
			return getRuleContext(ForContext.class,0);
		}
		public WhileContext while_() {
			return getRuleContext(WhileContext.class,0);
		}
		public ReturnContext return_() {
			return getRuleContext(ReturnContext.class,0);
		}
		public StmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_stmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof KotListener ) ((KotListener)listener).enterStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof KotListener ) ((KotListener)listener).exitStmt(this);
		}
	}

	public final StmtContext stmt() throws RecognitionException {
		StmtContext _localctx = new StmtContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_stmt);
		try {
			setState(77);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,2,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(51);
				((StmtContext)_localctx).e = exp(0);
				setState(52);
				match(T__0);
				 ((StmtContext)_localctx).node =  ((StmtContext)_localctx).e.node; 
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(55);
				((StmtContext)_localctx).t = type();
				setState(56);
				((StmtContext)_localctx).ID = match(ID);
				setState(57);
				match(T__1);
				setState(58);
				((StmtContext)_localctx).l = varList();
				setState(59);
				match(T__2);
				setState(60);
				match(T__3);
				setState(61);
				((StmtContext)_localctx).s = seqExp();
				setState(62);
				match(T__4);
				 ((StmtContext)_localctx).node =  new FunctionDec(((StmtContext)_localctx).t.node, (((StmtContext)_localctx).ID!=null?((StmtContext)_localctx).ID.getText():null), ((StmtContext)_localctx).l.list, ((StmtContext)_localctx).s.node, new Position(_localctx.start.getLine(), _localctx.start.getCharPositionInLine())); 
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(65);
				((StmtContext)_localctx).i = if_();
				 ((StmtContext)_localctx).node =  ((StmtContext)_localctx).i.node; 
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(68);
				((StmtContext)_localctx).f = for_();
				 ((StmtContext)_localctx).node =  ((StmtContext)_localctx).f.node; 
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(71);
				((StmtContext)_localctx).w = while_();
				 ((StmtContext)_localctx).node =  ((StmtContext)_localctx).w.node; 
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(74);
				((StmtContext)_localctx).r = return_();
				 ((StmtContext)_localctx).node =  ((StmtContext)_localctx).r.node; 
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TypeContext extends ParserRuleContext {
		public Type node;
		public TerminalNode INT_NAME() { return getToken(KotParser.INT_NAME, 0); }
		public TerminalNode FLOAT_NAME() { return getToken(KotParser.FLOAT_NAME, 0); }
		public TerminalNode STRING_NAME() { return getToken(KotParser.STRING_NAME, 0); }
		public TerminalNode BOOL_NAME() { return getToken(KotParser.BOOL_NAME, 0); }
		public TerminalNode VOID_NAME() { return getToken(KotParser.VOID_NAME, 0); }
		public TypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof KotListener ) ((KotListener)listener).enterType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof KotListener ) ((KotListener)listener).exitType(this);
		}
	}

	public final TypeContext type() throws RecognitionException {
		TypeContext _localctx = new TypeContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_type);
		try {
			setState(89);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case INT_NAME:
				enterOuterAlt(_localctx, 1);
				{
				setState(79);
				match(INT_NAME);
				 ((TypeContext)_localctx).node =  IntType.getInstance(); 
				}
				break;
			case FLOAT_NAME:
				enterOuterAlt(_localctx, 2);
				{
				setState(81);
				match(FLOAT_NAME);
				 ((TypeContext)_localctx).node =  FloatType.getInstance(); 
				}
				break;
			case STRING_NAME:
				enterOuterAlt(_localctx, 3);
				{
				setState(83);
				match(STRING_NAME);
				 ((TypeContext)_localctx).node =  StringType.getInstance(); 
				}
				break;
			case BOOL_NAME:
				enterOuterAlt(_localctx, 4);
				{
				setState(85);
				match(BOOL_NAME);
				 ((TypeContext)_localctx).node =  BoolType.getInstance(); 
				}
				break;
			case VOID_NAME:
				enterOuterAlt(_localctx, 5);
				{
				setState(87);
				match(VOID_NAME);
				 ((TypeContext)_localctx).node =  VoidType.getInstance(); 
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VarContext extends ParserRuleContext {
		public VarDec node;
		public TypeContext t;
		public Token ID;
		public TerminalNode ID() { return getToken(KotParser.ID, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public VarContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_var; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof KotListener ) ((KotListener)listener).enterVar(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof KotListener ) ((KotListener)listener).exitVar(this);
		}
	}

	public final VarContext var() throws RecognitionException {
		VarContext _localctx = new VarContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_var);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(91);
			((VarContext)_localctx).t = type();
			setState(92);
			((VarContext)_localctx).ID = match(ID);
			 ((VarContext)_localctx).node =  new VarDec((((VarContext)_localctx).ID!=null?((VarContext)_localctx).ID.getText():null), ((VarContext)_localctx).t.node, null, new Position(_localctx.start.getLine(), _localctx.start.getCharPositionInLine())); 
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VarListContext extends ParserRuleContext {
		public List<VarDec> list;
		public VarContext v;
		public List<VarContext> var() {
			return getRuleContexts(VarContext.class);
		}
		public VarContext var(int i) {
			return getRuleContext(VarContext.class,i);
		}
		public VarListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_varList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof KotListener ) ((KotListener)listener).enterVarList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof KotListener ) ((KotListener)listener).exitVarList(this);
		}
	}

	public final VarListContext varList() throws RecognitionException {
		VarListContext _localctx = new VarListContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_varList);
		 ((VarListContext)_localctx).list =  new ArrayList<>(); 
		int _la;
		try {
			setState(107);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case INT_NAME:
			case FLOAT_NAME:
			case STRING_NAME:
			case BOOL_NAME:
			case VOID_NAME:
				enterOuterAlt(_localctx, 1);
				{
				setState(95);
				((VarListContext)_localctx).v = var();
				 _localctx.list.add(((VarListContext)_localctx).v.node); 
				setState(103);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__5) {
					{
					{
					setState(97);
					match(T__5);
					setState(98);
					((VarListContext)_localctx).v = var();
					 _localctx.list.add(((VarListContext)_localctx).v.node); 
					}
					}
					setState(105);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			case T__2:
				enterOuterAlt(_localctx, 2);
				{
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgListContext extends ParserRuleContext {
		public List<Exp> list;
		public ExpContext e;
		public List<ExpContext> exp() {
			return getRuleContexts(ExpContext.class);
		}
		public ExpContext exp(int i) {
			return getRuleContext(ExpContext.class,i);
		}
		public ArgListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_argList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof KotListener ) ((KotListener)listener).enterArgList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof KotListener ) ((KotListener)listener).exitArgList(this);
		}
	}

	public final ArgListContext argList() throws RecognitionException {
		ArgListContext _localctx = new ArgListContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_argList);
		 ((ArgListContext)_localctx).list =  new ArrayList<>(); 
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(109);
			((ArgListContext)_localctx).e = exp(0);
			 _localctx.list.add(((ArgListContext)_localctx).e.node); 
			setState(117);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__5) {
				{
				{
				setState(111);
				match(T__5);
				setState(112);
				((ArgListContext)_localctx).e = exp(0);
				 _localctx.list.add(((ArgListContext)_localctx).e.node); 
				}
				}
				setState(119);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CallExpContext extends ParserRuleContext {
		public CallExp node;
		public Token ID;
		public ArgListContext a;
		public TerminalNode ID() { return getToken(KotParser.ID, 0); }
		public ArgListContext argList() {
			return getRuleContext(ArgListContext.class,0);
		}
		public CallExpContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_callExp; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof KotListener ) ((KotListener)listener).enterCallExp(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof KotListener ) ((KotListener)listener).exitCallExp(this);
		}
	}

	public final CallExpContext callExp() throws RecognitionException {
		CallExpContext _localctx = new CallExpContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_callExp);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(120);
			((CallExpContext)_localctx).ID = match(ID);
			setState(121);
			match(T__1);
			setState(123);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 57914957828L) != 0)) {
				{
				setState(122);
				((CallExpContext)_localctx).a = argList();
				}
			}

			setState(125);
			match(T__2);
			 ((CallExpContext)_localctx).node =  new CallExp((((CallExpContext)_localctx).ID!=null?((CallExpContext)_localctx).ID.getText():null), (((CallExpContext)_localctx).a != null) ? ((CallExpContext)_localctx).a.list : new ArrayList<>(), null, new Position(_localctx.start.getLine(), _localctx.start.getCharPositionInLine())); 
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VarDecContext extends ParserRuleContext {
		public VarDec node;
		public TypeContext t;
		public Token ID;
		public ExpContext e;
		public TerminalNode ID() { return getToken(KotParser.ID, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public ExpContext exp() {
			return getRuleContext(ExpContext.class,0);
		}
		public VarDecContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_varDec; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof KotListener ) ((KotListener)listener).enterVarDec(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof KotListener ) ((KotListener)listener).exitVarDec(this);
		}
	}

	public final VarDecContext varDec() throws RecognitionException {
		VarDecContext _localctx = new VarDecContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_varDec);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(128);
			((VarDecContext)_localctx).t = type();
			setState(129);
			((VarDecContext)_localctx).ID = match(ID);
			setState(130);
			match(T__6);
			setState(131);
			((VarDecContext)_localctx).e = exp(0);
			 ((VarDecContext)_localctx).node =  new VarDec((((VarDecContext)_localctx).ID!=null?((VarDecContext)_localctx).ID.getText():null), ((VarDecContext)_localctx).t.node, ((VarDecContext)_localctx).e.node, new Position(_localctx.start.getLine(), _localctx.start.getCharPositionInLine())); 
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ForContext extends ParserRuleContext {
		public ForExp node;
		public VarDecContext v;
		public ExpContext o;
		public ExpContext e;
		public SeqExpContext b;
		public VarDecContext varDec() {
			return getRuleContext(VarDecContext.class,0);
		}
		public List<ExpContext> exp() {
			return getRuleContexts(ExpContext.class);
		}
		public ExpContext exp(int i) {
			return getRuleContext(ExpContext.class,i);
		}
		public SeqExpContext seqExp() {
			return getRuleContext(SeqExpContext.class,0);
		}
		public ForContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_for; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof KotListener ) ((KotListener)listener).enterFor(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof KotListener ) ((KotListener)listener).exitFor(this);
		}
	}

	public final ForContext for_() throws RecognitionException {
		ForContext _localctx = new ForContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_for);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(134);
			match(T__7);
			setState(135);
			match(T__1);
			setState(136);
			((ForContext)_localctx).v = varDec();
			setState(137);
			match(T__0);
			setState(138);
			((ForContext)_localctx).o = exp(0);
			setState(139);
			match(T__0);
			setState(140);
			((ForContext)_localctx).e = exp(0);
			setState(141);
			match(T__2);
			setState(142);
			match(T__3);
			setState(143);
			((ForContext)_localctx).b = seqExp();
			setState(144);
			match(T__4);
			 ((ForContext)_localctx).node =  new ForExp(((ForContext)_localctx).v.node, ((ForContext)_localctx).o.node, ((ForContext)_localctx).e.node, ((ForContext)_localctx).b.node, new Position(_localctx.start.getLine(), _localctx.start.getCharPositionInLine())); 
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IfContext extends ParserRuleContext {
		public IfExp node;
		public ExpContext o;
		public SeqExpContext b;
		public ElifListContext el;
		public ElseContext es;
		public ExpContext exp() {
			return getRuleContext(ExpContext.class,0);
		}
		public SeqExpContext seqExp() {
			return getRuleContext(SeqExpContext.class,0);
		}
		public ElifListContext elifList() {
			return getRuleContext(ElifListContext.class,0);
		}
		public ElseContext else_() {
			return getRuleContext(ElseContext.class,0);
		}
		public IfContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_if; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof KotListener ) ((KotListener)listener).enterIf(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof KotListener ) ((KotListener)listener).exitIf(this);
		}
	}

	public final IfContext if_() throws RecognitionException {
		IfContext _localctx = new IfContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_if);
		try {
			setState(187);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,8,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(147);
				match(T__8);
				setState(148);
				match(T__1);
				setState(149);
				((IfContext)_localctx).o = exp(0);
				setState(150);
				match(T__2);
				setState(151);
				match(T__3);
				setState(152);
				((IfContext)_localctx).b = seqExp();
				setState(153);
				match(T__4);
				 ((IfContext)_localctx).node =  new IfExp(((IfContext)_localctx).o.node, ((IfContext)_localctx).b.node, new ArrayList<>(), null, new Position(_localctx.start.getLine(), _localctx.start.getCharPositionInLine())); 
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(156);
				match(T__8);
				setState(157);
				match(T__1);
				setState(158);
				((IfContext)_localctx).o = exp(0);
				setState(159);
				match(T__2);
				setState(160);
				match(T__3);
				setState(161);
				((IfContext)_localctx).b = seqExp();
				setState(162);
				match(T__4);
				setState(163);
				((IfContext)_localctx).el = elifList();
				 ((IfContext)_localctx).node =  new IfExp(((IfContext)_localctx).o.node, ((IfContext)_localctx).b.node, ((IfContext)_localctx).el.node, null, new Position(_localctx.start.getLine(), _localctx.start.getCharPositionInLine())); 
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(166);
				match(T__8);
				setState(167);
				match(T__1);
				setState(168);
				((IfContext)_localctx).o = exp(0);
				setState(169);
				match(T__2);
				setState(170);
				match(T__3);
				setState(171);
				((IfContext)_localctx).b = seqExp();
				setState(172);
				match(T__4);
				setState(173);
				((IfContext)_localctx).es = else_();
				 ((IfContext)_localctx).node =  new IfExp(((IfContext)_localctx).o.node, ((IfContext)_localctx).b.node, new ArrayList<>(), ((IfContext)_localctx).es.node, new Position(_localctx.start.getLine(), _localctx.start.getCharPositionInLine())); 
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(176);
				match(T__8);
				setState(177);
				match(T__1);
				setState(178);
				((IfContext)_localctx).o = exp(0);
				setState(179);
				match(T__2);
				setState(180);
				match(T__3);
				setState(181);
				((IfContext)_localctx).b = seqExp();
				setState(182);
				match(T__4);
				setState(183);
				((IfContext)_localctx).el = elifList();
				setState(184);
				((IfContext)_localctx).es = else_();
				 ((IfContext)_localctx).node =  new IfExp(((IfContext)_localctx).o.node, ((IfContext)_localctx).b.node, ((IfContext)_localctx).el.node, ((IfContext)_localctx).es.node, new Position(_localctx.start.getLine(), _localctx.start.getCharPositionInLine())); 
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ElifListContext extends ParserRuleContext {
		public ArrayList<IfExp> node;
		public ElifContext i;
		public List<ElifContext> elif() {
			return getRuleContexts(ElifContext.class);
		}
		public ElifContext elif(int i) {
			return getRuleContext(ElifContext.class,i);
		}
		public ElifListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_elifList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof KotListener ) ((KotListener)listener).enterElifList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof KotListener ) ((KotListener)listener).exitElifList(this);
		}
	}

	public final ElifListContext elifList() throws RecognitionException {
		ElifListContext _localctx = new ElifListContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_elifList);
		 ((ElifListContext)_localctx).node =  new ArrayList<>(); 
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(192); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(189);
				((ElifListContext)_localctx).i = elif();
				 _localctx.node.add(((ElifListContext)_localctx).i.node); 
				}
				}
				setState(194); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==T__9 );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ElifContext extends ParserRuleContext {
		public IfExp node;
		public ExpContext o;
		public SeqExpContext b;
		public ExpContext exp() {
			return getRuleContext(ExpContext.class,0);
		}
		public SeqExpContext seqExp() {
			return getRuleContext(SeqExpContext.class,0);
		}
		public ElifContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_elif; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof KotListener ) ((KotListener)listener).enterElif(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof KotListener ) ((KotListener)listener).exitElif(this);
		}
	}

	public final ElifContext elif() throws RecognitionException {
		ElifContext _localctx = new ElifContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_elif);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(196);
			match(T__9);
			setState(197);
			match(T__1);
			setState(198);
			((ElifContext)_localctx).o = exp(0);
			setState(199);
			match(T__2);
			setState(200);
			match(T__3);
			setState(201);
			((ElifContext)_localctx).b = seqExp();
			setState(202);
			match(T__4);
			 ((ElifContext)_localctx).node =  new IfExp(((ElifContext)_localctx).o.node, ((ElifContext)_localctx).b.node, new ArrayList<>(), null, new Position(_localctx.start.getLine(), _localctx.start.getCharPositionInLine())); 
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ElseContext extends ParserRuleContext {
		public SeqExp node;
		public SeqExpContext b;
		public SeqExpContext seqExp() {
			return getRuleContext(SeqExpContext.class,0);
		}
		public ElseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_else; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof KotListener ) ((KotListener)listener).enterElse(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof KotListener ) ((KotListener)listener).exitElse(this);
		}
	}

	public final ElseContext else_() throws RecognitionException {
		ElseContext _localctx = new ElseContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_else);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(205);
			match(T__10);
			setState(206);
			match(T__3);
			setState(207);
			((ElseContext)_localctx).b = seqExp();
			setState(208);
			match(T__4);
			 ((ElseContext)_localctx).node =  ((ElseContext)_localctx).b.node; 
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class WhileContext extends ParserRuleContext {
		public WhileExp node;
		public ExpContext o;
		public SeqExpContext b;
		public ExpContext exp() {
			return getRuleContext(ExpContext.class,0);
		}
		public SeqExpContext seqExp() {
			return getRuleContext(SeqExpContext.class,0);
		}
		public WhileContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_while; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof KotListener ) ((KotListener)listener).enterWhile(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof KotListener ) ((KotListener)listener).exitWhile(this);
		}
	}

	public final WhileContext while_() throws RecognitionException {
		WhileContext _localctx = new WhileContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_while);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(211);
			match(T__11);
			setState(212);
			match(T__1);
			setState(213);
			((WhileContext)_localctx).o = exp(0);
			setState(214);
			match(T__2);
			setState(215);
			match(T__3);
			setState(216);
			((WhileContext)_localctx).b = seqExp();
			setState(217);
			match(T__4);
			 ((WhileContext)_localctx).node =  new WhileExp(((WhileContext)_localctx).o.node, ((WhileContext)_localctx).b.node, new Position(_localctx.start.getLine(), _localctx.start.getCharPositionInLine())); 
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ReturnContext extends ParserRuleContext {
		public ReturnExp node;
		public ExpContext e;
		public TerminalNode RETURN() { return getToken(KotParser.RETURN, 0); }
		public ExpContext exp() {
			return getRuleContext(ExpContext.class,0);
		}
		public ReturnContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_return; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof KotListener ) ((KotListener)listener).enterReturn(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof KotListener ) ((KotListener)listener).exitReturn(this);
		}
	}

	public final ReturnContext return_() throws RecognitionException {
		ReturnContext _localctx = new ReturnContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_return);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(220);
			match(RETURN);
			setState(221);
			((ReturnContext)_localctx).e = exp(0);
			setState(222);
			match(T__0);
			 ((ReturnContext)_localctx).node =  new ReturnExp(((ReturnContext)_localctx).e.node, new Position(_localctx.start.getLine(), _localctx.start.getCharPositionInLine())); 
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpContext extends ParserRuleContext {
		public Exp node;
		public ExpContext left;
		public VarDecContext v;
		public Token ID;
		public ExpContext e;
		public CallExpContext c;
		public Token INT;
		public Token STRING;
		public Token op;
		public ExpContext right;
		public VarDecContext varDec() {
			return getRuleContext(VarDecContext.class,0);
		}
		public TerminalNode ID() { return getToken(KotParser.ID, 0); }
		public List<ExpContext> exp() {
			return getRuleContexts(ExpContext.class);
		}
		public ExpContext exp(int i) {
			return getRuleContext(ExpContext.class,i);
		}
		public CallExpContext callExp() {
			return getRuleContext(CallExpContext.class,0);
		}
		public TerminalNode INT() { return getToken(KotParser.INT, 0); }
		public TerminalNode STRING() { return getToken(KotParser.STRING, 0); }
		public ExpContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_exp; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof KotListener ) ((KotListener)listener).enterExp(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof KotListener ) ((KotListener)listener).exitExp(this);
		}
	}

	public final ExpContext exp() throws RecognitionException {
		return exp(0);
	}

	private ExpContext exp(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExpContext _localctx = new ExpContext(_ctx, _parentState);
		ExpContext _prevctx = _localctx;
		int _startState = 32;
		enterRecursionRule(_localctx, 32, RULE_exp, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(256);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,10,_ctx) ) {
			case 1:
				{
				setState(226);
				((ExpContext)_localctx).v = varDec();
				 ((ExpContext)_localctx).node =  ((ExpContext)_localctx).v.node; 
				}
				break;
			case 2:
				{
				setState(229);
				match(T__12);
				 ((ExpContext)_localctx).node =  new BreakExp(new Position(_localctx.start.getLine(), _localctx.start.getCharPositionInLine())); 
				}
				break;
			case 3:
				{
				setState(231);
				((ExpContext)_localctx).ID = match(ID);
				setState(232);
				match(T__17);
				 ((ExpContext)_localctx).node =  new AssignExp(new VarExp((((ExpContext)_localctx).ID!=null?((ExpContext)_localctx).ID.getText():null), new Position(_localctx.start.getLine(), _localctx.start.getCharPositionInLine())), new OpExp(new VarExp((((ExpContext)_localctx).ID!=null?((ExpContext)_localctx).ID.getText():null), new Position(_localctx.start.getLine(), _localctx.start.getCharPositionInLine())), Op.add, new IntExp("1", new Position(_localctx.start.getLine(), _localctx.start.getCharPositionInLine())), new Position(_localctx.start.getLine(), _localctx.start.getCharPositionInLine())), new Position(_localctx.start.getLine(), _localctx.start.getCharPositionInLine())); 
				}
				break;
			case 4:
				{
				setState(234);
				((ExpContext)_localctx).ID = match(ID);
				setState(235);
				match(T__18);
				 ((ExpContext)_localctx).node =  new AssignExp(new VarExp((((ExpContext)_localctx).ID!=null?((ExpContext)_localctx).ID.getText():null), new Position(_localctx.start.getLine(), _localctx.start.getCharPositionInLine())), new OpExp(new VarExp((((ExpContext)_localctx).ID!=null?((ExpContext)_localctx).ID.getText():null), new Position(_localctx.start.getLine(), _localctx.start.getCharPositionInLine())), Op.sub, new IntExp("1", new Position(_localctx.start.getLine(), _localctx.start.getCharPositionInLine())), new Position(_localctx.start.getLine(), _localctx.start.getCharPositionInLine())), new Position(_localctx.start.getLine(), _localctx.start.getCharPositionInLine())); 
				}
				break;
			case 5:
				{
				setState(237);
				((ExpContext)_localctx).ID = match(ID);
				setState(238);
				match(T__6);
				setState(239);
				((ExpContext)_localctx).e = exp(6);
				 ((ExpContext)_localctx).node =  new AssignExp(new VarExp((((ExpContext)_localctx).ID!=null?((ExpContext)_localctx).ID.getText():null), new Position(_localctx.start.getLine(), _localctx.start.getCharPositionInLine())), ((ExpContext)_localctx).e.node, new Position(_localctx.start.getLine(), _localctx.start.getCharPositionInLine())); 
				}
				break;
			case 6:
				{
				setState(242);
				((ExpContext)_localctx).c = callExp();
				 ((ExpContext)_localctx).node =  ((ExpContext)_localctx).c.node; 
				}
				break;
			case 7:
				{
				setState(245);
				((ExpContext)_localctx).ID = match(ID);
				 ((ExpContext)_localctx).node =  new VarExp((((ExpContext)_localctx).ID!=null?((ExpContext)_localctx).ID.getText():null), new Position(_localctx.start.getLine(), _localctx.start.getCharPositionInLine())); 
				}
				break;
			case 8:
				{
				setState(247);
				((ExpContext)_localctx).INT = match(INT);
				 ((ExpContext)_localctx).node =  new IntExp((((ExpContext)_localctx).INT!=null?((ExpContext)_localctx).INT.getText():null), new Position(_localctx.start.getLine(), _localctx.start.getCharPositionInLine())); 
				}
				break;
			case 9:
				{
				setState(249);
				((ExpContext)_localctx).STRING = match(STRING);
				 ((ExpContext)_localctx).node =  new StringExp(Utils.unescape((((ExpContext)_localctx).STRING!=null?((ExpContext)_localctx).STRING.getText():null)), new Position(_localctx.start.getLine(), _localctx.start.getCharPositionInLine())); 
				}
				break;
			case 10:
				{
				setState(251);
				match(T__1);
				setState(252);
				((ExpContext)_localctx).e = exp(0);
				setState(253);
				match(T__2);
				 ((ExpContext)_localctx).node =  ((ExpContext)_localctx).e.node; 
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(280);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,12,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(278);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,11,_ctx) ) {
					case 1:
						{
						_localctx = new ExpContext(_parentctx, _parentState);
						_localctx.left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_exp);
						setState(258);
						if (!(precpred(_ctx, 12))) throw new FailedPredicateException(this, "precpred(_ctx, 12)");
						setState(259);
						((ExpContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==T__13 || _la==T__14) ) {
							((ExpContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(260);
						((ExpContext)_localctx).right = exp(13);
						 
						                    Op o = (((ExpContext)_localctx).op!=null?((ExpContext)_localctx).op.getText():null).equals("*") ? Op.mul : Op.div;
						                    ((ExpContext)_localctx).node =  new OpExp(((ExpContext)_localctx).left.node, o, ((ExpContext)_localctx).right.node, new Position(_localctx.start.getLine(), _localctx.start.getCharPositionInLine())); 
						                  
						}
						break;
					case 2:
						{
						_localctx = new ExpContext(_parentctx, _parentState);
						_localctx.left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_exp);
						setState(263);
						if (!(precpred(_ctx, 11))) throw new FailedPredicateException(this, "precpred(_ctx, 11)");
						setState(264);
						((ExpContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==T__15 || _la==T__16) ) {
							((ExpContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(265);
						((ExpContext)_localctx).right = exp(12);
						 
						                    Op o = (((ExpContext)_localctx).op!=null?((ExpContext)_localctx).op.getText():null).equals("+") ? Op.add : Op.sub;
						                    ((ExpContext)_localctx).node =  new OpExp(((ExpContext)_localctx).left.node, o, ((ExpContext)_localctx).right.node, new Position(_localctx.start.getLine(), _localctx.start.getCharPositionInLine())); 
						                  
						}
						break;
					case 3:
						{
						_localctx = new ExpContext(_parentctx, _parentState);
						_localctx.left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_exp);
						setState(268);
						if (!(precpred(_ctx, 8))) throw new FailedPredicateException(this, "precpred(_ctx, 8)");
						setState(269);
						((ExpContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 15728640L) != 0)) ) {
							((ExpContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(270);
						((ExpContext)_localctx).right = exp(9);
						 
						                    Op o = switch ((((ExpContext)_localctx).op!=null?((ExpContext)_localctx).op.getText():null)) {
						                        case "<"  -> Op.lt;
						                        case "<=" -> Op.le;
						                        case ">"  -> Op.gt;
						                        default   -> Op.ge;
						                    };
						                    ((ExpContext)_localctx).node =  new OpExp(((ExpContext)_localctx).left.node, o, ((ExpContext)_localctx).right.node, new Position(_localctx.start.getLine(), _localctx.start.getCharPositionInLine())); 
						                  
						}
						break;
					case 4:
						{
						_localctx = new ExpContext(_parentctx, _parentState);
						_localctx.left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_exp);
						setState(273);
						if (!(precpred(_ctx, 7))) throw new FailedPredicateException(this, "precpred(_ctx, 7)");
						setState(274);
						((ExpContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==T__23 || _la==T__24) ) {
							((ExpContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(275);
						((ExpContext)_localctx).right = exp(8);
						 
						                    Op o = (((ExpContext)_localctx).op!=null?((ExpContext)_localctx).op.getText():null).equals("==") ? Op.eq : Op.ne;
						                    ((ExpContext)_localctx).node =  new OpExp(((ExpContext)_localctx).left.node, o, ((ExpContext)_localctx).right.node, new Position(_localctx.start.getLine(), _localctx.start.getCharPositionInLine())); 
						                  
						}
						break;
					}
					} 
				}
				setState(282);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,12,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 16:
			return exp_sempred((ExpContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean exp_sempred(ExpContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 12);
		case 1:
			return precpred(_ctx, 11);
		case 2:
			return precpred(_ctx, 8);
		case 3:
			return precpred(_ctx, 7);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001&\u011c\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0001\u0000\u0001\u0000\u0001\u0000\u0005\u0000"+
		"&\b\u0000\n\u0000\f\u0000)\t\u0000\u0001\u0000\u0001\u0000\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0004\u00010\b\u0001\u000b\u0001\f\u00011\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0003\u0002N\b\u0002\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0003\u0003Z\b\u0003\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0005\u0005f\b\u0005\n\u0005\f\u0005i\t\u0005\u0001"+
		"\u0005\u0003\u0005l\b\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0005\u0006t\b\u0006\n\u0006\f\u0006w\t"+
		"\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0003\u0007|\b\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b"+
		"\u0001\b\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0003\n\u00bc\b\n\u0001\u000b\u0001\u000b\u0001\u000b\u0004\u000b\u00c1"+
		"\b\u000b\u000b\u000b\f\u000b\u00c2\u0001\f\u0001\f\u0001\f\u0001\f\u0001"+
		"\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\r\u0001\r\u0001\r\u0001\r\u0001"+
		"\r\u0001\r\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e"+
		"\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000f\u0001\u000f"+
		"\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0003\u0010\u0101\b\u0010"+
		"\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0005\u0010\u0117\b\u0010\n\u0010\f\u0010\u011a"+
		"\t\u0010\u0001\u0010\u0000\u0001 \u0011\u0000\u0002\u0004\u0006\b\n\f"+
		"\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e \u0000\u0004\u0001"+
		"\u0000\u000e\u000f\u0001\u0000\u0010\u0011\u0001\u0000\u0014\u0017\u0001"+
		"\u0000\u0018\u0019\u012a\u0000\'\u0001\u0000\u0000\u0000\u0002/\u0001"+
		"\u0000\u0000\u0000\u0004M\u0001\u0000\u0000\u0000\u0006Y\u0001\u0000\u0000"+
		"\u0000\b[\u0001\u0000\u0000\u0000\nk\u0001\u0000\u0000\u0000\fm\u0001"+
		"\u0000\u0000\u0000\u000ex\u0001\u0000\u0000\u0000\u0010\u0080\u0001\u0000"+
		"\u0000\u0000\u0012\u0086\u0001\u0000\u0000\u0000\u0014\u00bb\u0001\u0000"+
		"\u0000\u0000\u0016\u00c0\u0001\u0000\u0000\u0000\u0018\u00c4\u0001\u0000"+
		"\u0000\u0000\u001a\u00cd\u0001\u0000\u0000\u0000\u001c\u00d3\u0001\u0000"+
		"\u0000\u0000\u001e\u00dc\u0001\u0000\u0000\u0000 \u0100\u0001\u0000\u0000"+
		"\u0000\"#\u0003\u0002\u0001\u0000#$\u0006\u0000\uffff\uffff\u0000$&\u0001"+
		"\u0000\u0000\u0000%\"\u0001\u0000\u0000\u0000&)\u0001\u0000\u0000\u0000"+
		"\'%\u0001\u0000\u0000\u0000\'(\u0001\u0000\u0000\u0000(*\u0001\u0000\u0000"+
		"\u0000)\'\u0001\u0000\u0000\u0000*+\u0005\u0000\u0000\u0001+\u0001\u0001"+
		"\u0000\u0000\u0000,-\u0003\u0004\u0002\u0000-.\u0006\u0001\uffff\uffff"+
		"\u0000.0\u0001\u0000\u0000\u0000/,\u0001\u0000\u0000\u000001\u0001\u0000"+
		"\u0000\u00001/\u0001\u0000\u0000\u000012\u0001\u0000\u0000\u00002\u0003"+
		"\u0001\u0000\u0000\u000034\u0003 \u0010\u000045\u0005\u0001\u0000\u0000"+
		"56\u0006\u0002\uffff\uffff\u00006N\u0001\u0000\u0000\u000078\u0003\u0006"+
		"\u0003\u000089\u0005#\u0000\u00009:\u0005\u0002\u0000\u0000:;\u0003\n"+
		"\u0005\u0000;<\u0005\u0003\u0000\u0000<=\u0005\u0004\u0000\u0000=>\u0003"+
		"\u0002\u0001\u0000>?\u0005\u0005\u0000\u0000?@\u0006\u0002\uffff\uffff"+
		"\u0000@N\u0001\u0000\u0000\u0000AB\u0003\u0014\n\u0000BC\u0006\u0002\uffff"+
		"\uffff\u0000CN\u0001\u0000\u0000\u0000DE\u0003\u0012\t\u0000EF\u0006\u0002"+
		"\uffff\uffff\u0000FN\u0001\u0000\u0000\u0000GH\u0003\u001c\u000e\u0000"+
		"HI\u0006\u0002\uffff\uffff\u0000IN\u0001\u0000\u0000\u0000JK\u0003\u001e"+
		"\u000f\u0000KL\u0006\u0002\uffff\uffff\u0000LN\u0001\u0000\u0000\u0000"+
		"M3\u0001\u0000\u0000\u0000M7\u0001\u0000\u0000\u0000MA\u0001\u0000\u0000"+
		"\u0000MD\u0001\u0000\u0000\u0000MG\u0001\u0000\u0000\u0000MJ\u0001\u0000"+
		"\u0000\u0000N\u0005\u0001\u0000\u0000\u0000OP\u0005\u001a\u0000\u0000"+
		"PZ\u0006\u0003\uffff\uffff\u0000QR\u0005\u001b\u0000\u0000RZ\u0006\u0003"+
		"\uffff\uffff\u0000ST\u0005\u001c\u0000\u0000TZ\u0006\u0003\uffff\uffff"+
		"\u0000UV\u0005\u001d\u0000\u0000VZ\u0006\u0003\uffff\uffff\u0000WX\u0005"+
		"\u001e\u0000\u0000XZ\u0006\u0003\uffff\uffff\u0000YO\u0001\u0000\u0000"+
		"\u0000YQ\u0001\u0000\u0000\u0000YS\u0001\u0000\u0000\u0000YU\u0001\u0000"+
		"\u0000\u0000YW\u0001\u0000\u0000\u0000Z\u0007\u0001\u0000\u0000\u0000"+
		"[\\\u0003\u0006\u0003\u0000\\]\u0005#\u0000\u0000]^\u0006\u0004\uffff"+
		"\uffff\u0000^\t\u0001\u0000\u0000\u0000_`\u0003\b\u0004\u0000`g\u0006"+
		"\u0005\uffff\uffff\u0000ab\u0005\u0006\u0000\u0000bc\u0003\b\u0004\u0000"+
		"cd\u0006\u0005\uffff\uffff\u0000df\u0001\u0000\u0000\u0000ea\u0001\u0000"+
		"\u0000\u0000fi\u0001\u0000\u0000\u0000ge\u0001\u0000\u0000\u0000gh\u0001"+
		"\u0000\u0000\u0000hl\u0001\u0000\u0000\u0000ig\u0001\u0000\u0000\u0000"+
		"jl\u0001\u0000\u0000\u0000k_\u0001\u0000\u0000\u0000kj\u0001\u0000\u0000"+
		"\u0000l\u000b\u0001\u0000\u0000\u0000mn\u0003 \u0010\u0000nu\u0006\u0006"+
		"\uffff\uffff\u0000op\u0005\u0006\u0000\u0000pq\u0003 \u0010\u0000qr\u0006"+
		"\u0006\uffff\uffff\u0000rt\u0001\u0000\u0000\u0000so\u0001\u0000\u0000"+
		"\u0000tw\u0001\u0000\u0000\u0000us\u0001\u0000\u0000\u0000uv\u0001\u0000"+
		"\u0000\u0000v\r\u0001\u0000\u0000\u0000wu\u0001\u0000\u0000\u0000xy\u0005"+
		"#\u0000\u0000y{\u0005\u0002\u0000\u0000z|\u0003\f\u0006\u0000{z\u0001"+
		"\u0000\u0000\u0000{|\u0001\u0000\u0000\u0000|}\u0001\u0000\u0000\u0000"+
		"}~\u0005\u0003\u0000\u0000~\u007f\u0006\u0007\uffff\uffff\u0000\u007f"+
		"\u000f\u0001\u0000\u0000\u0000\u0080\u0081\u0003\u0006\u0003\u0000\u0081"+
		"\u0082\u0005#\u0000\u0000\u0082\u0083\u0005\u0007\u0000\u0000\u0083\u0084"+
		"\u0003 \u0010\u0000\u0084\u0085\u0006\b\uffff\uffff\u0000\u0085\u0011"+
		"\u0001\u0000\u0000\u0000\u0086\u0087\u0005\b\u0000\u0000\u0087\u0088\u0005"+
		"\u0002\u0000\u0000\u0088\u0089\u0003\u0010\b\u0000\u0089\u008a\u0005\u0001"+
		"\u0000\u0000\u008a\u008b\u0003 \u0010\u0000\u008b\u008c\u0005\u0001\u0000"+
		"\u0000\u008c\u008d\u0003 \u0010\u0000\u008d\u008e\u0005\u0003\u0000\u0000"+
		"\u008e\u008f\u0005\u0004\u0000\u0000\u008f\u0090\u0003\u0002\u0001\u0000"+
		"\u0090\u0091\u0005\u0005\u0000\u0000\u0091\u0092\u0006\t\uffff\uffff\u0000"+
		"\u0092\u0013\u0001\u0000\u0000\u0000\u0093\u0094\u0005\t\u0000\u0000\u0094"+
		"\u0095\u0005\u0002\u0000\u0000\u0095\u0096\u0003 \u0010\u0000\u0096\u0097"+
		"\u0005\u0003\u0000\u0000\u0097\u0098\u0005\u0004\u0000\u0000\u0098\u0099"+
		"\u0003\u0002\u0001\u0000\u0099\u009a\u0005\u0005\u0000\u0000\u009a\u009b"+
		"\u0006\n\uffff\uffff\u0000\u009b\u00bc\u0001\u0000\u0000\u0000\u009c\u009d"+
		"\u0005\t\u0000\u0000\u009d\u009e\u0005\u0002\u0000\u0000\u009e\u009f\u0003"+
		" \u0010\u0000\u009f\u00a0\u0005\u0003\u0000\u0000\u00a0\u00a1\u0005\u0004"+
		"\u0000\u0000\u00a1\u00a2\u0003\u0002\u0001\u0000\u00a2\u00a3\u0005\u0005"+
		"\u0000\u0000\u00a3\u00a4\u0003\u0016\u000b\u0000\u00a4\u00a5\u0006\n\uffff"+
		"\uffff\u0000\u00a5\u00bc\u0001\u0000\u0000\u0000\u00a6\u00a7\u0005\t\u0000"+
		"\u0000\u00a7\u00a8\u0005\u0002\u0000\u0000\u00a8\u00a9\u0003 \u0010\u0000"+
		"\u00a9\u00aa\u0005\u0003\u0000\u0000\u00aa\u00ab\u0005\u0004\u0000\u0000"+
		"\u00ab\u00ac\u0003\u0002\u0001\u0000\u00ac\u00ad\u0005\u0005\u0000\u0000"+
		"\u00ad\u00ae\u0003\u001a\r\u0000\u00ae\u00af\u0006\n\uffff\uffff\u0000"+
		"\u00af\u00bc\u0001\u0000\u0000\u0000\u00b0\u00b1\u0005\t\u0000\u0000\u00b1"+
		"\u00b2\u0005\u0002\u0000\u0000\u00b2\u00b3\u0003 \u0010\u0000\u00b3\u00b4"+
		"\u0005\u0003\u0000\u0000\u00b4\u00b5\u0005\u0004\u0000\u0000\u00b5\u00b6"+
		"\u0003\u0002\u0001\u0000\u00b6\u00b7\u0005\u0005\u0000\u0000\u00b7\u00b8"+
		"\u0003\u0016\u000b\u0000\u00b8\u00b9\u0003\u001a\r\u0000\u00b9\u00ba\u0006"+
		"\n\uffff\uffff\u0000\u00ba\u00bc\u0001\u0000\u0000\u0000\u00bb\u0093\u0001"+
		"\u0000\u0000\u0000\u00bb\u009c\u0001\u0000\u0000\u0000\u00bb\u00a6\u0001"+
		"\u0000\u0000\u0000\u00bb\u00b0\u0001\u0000\u0000\u0000\u00bc\u0015\u0001"+
		"\u0000\u0000\u0000\u00bd\u00be\u0003\u0018\f\u0000\u00be\u00bf\u0006\u000b"+
		"\uffff\uffff\u0000\u00bf\u00c1\u0001\u0000\u0000\u0000\u00c0\u00bd\u0001"+
		"\u0000\u0000\u0000\u00c1\u00c2\u0001\u0000\u0000\u0000\u00c2\u00c0\u0001"+
		"\u0000\u0000\u0000\u00c2\u00c3\u0001\u0000\u0000\u0000\u00c3\u0017\u0001"+
		"\u0000\u0000\u0000\u00c4\u00c5\u0005\n\u0000\u0000\u00c5\u00c6\u0005\u0002"+
		"\u0000\u0000\u00c6\u00c7\u0003 \u0010\u0000\u00c7\u00c8\u0005\u0003\u0000"+
		"\u0000\u00c8\u00c9\u0005\u0004\u0000\u0000\u00c9\u00ca\u0003\u0002\u0001"+
		"\u0000\u00ca\u00cb\u0005\u0005\u0000\u0000\u00cb\u00cc\u0006\f\uffff\uffff"+
		"\u0000\u00cc\u0019\u0001\u0000\u0000\u0000\u00cd\u00ce\u0005\u000b\u0000"+
		"\u0000\u00ce\u00cf\u0005\u0004\u0000\u0000\u00cf\u00d0\u0003\u0002\u0001"+
		"\u0000\u00d0\u00d1\u0005\u0005\u0000\u0000\u00d1\u00d2\u0006\r\uffff\uffff"+
		"\u0000\u00d2\u001b\u0001\u0000\u0000\u0000\u00d3\u00d4\u0005\f\u0000\u0000"+
		"\u00d4\u00d5\u0005\u0002\u0000\u0000\u00d5\u00d6\u0003 \u0010\u0000\u00d6"+
		"\u00d7\u0005\u0003\u0000\u0000\u00d7\u00d8\u0005\u0004\u0000\u0000\u00d8"+
		"\u00d9\u0003\u0002\u0001\u0000\u00d9\u00da\u0005\u0005\u0000\u0000\u00da"+
		"\u00db\u0006\u000e\uffff\uffff\u0000\u00db\u001d\u0001\u0000\u0000\u0000"+
		"\u00dc\u00dd\u0005\u001f\u0000\u0000\u00dd\u00de\u0003 \u0010\u0000\u00de"+
		"\u00df\u0005\u0001\u0000\u0000\u00df\u00e0\u0006\u000f\uffff\uffff\u0000"+
		"\u00e0\u001f\u0001\u0000\u0000\u0000\u00e1\u00e2\u0006\u0010\uffff\uffff"+
		"\u0000\u00e2\u00e3\u0003\u0010\b\u0000\u00e3\u00e4\u0006\u0010\uffff\uffff"+
		"\u0000\u00e4\u0101\u0001\u0000\u0000\u0000\u00e5\u00e6\u0005\r\u0000\u0000"+
		"\u00e6\u0101\u0006\u0010\uffff\uffff\u0000\u00e7\u00e8\u0005#\u0000\u0000"+
		"\u00e8\u00e9\u0005\u0012\u0000\u0000\u00e9\u0101\u0006\u0010\uffff\uffff"+
		"\u0000\u00ea\u00eb\u0005#\u0000\u0000\u00eb\u00ec\u0005\u0013\u0000\u0000"+
		"\u00ec\u0101\u0006\u0010\uffff\uffff\u0000\u00ed\u00ee\u0005#\u0000\u0000"+
		"\u00ee\u00ef\u0005\u0007\u0000\u0000\u00ef\u00f0\u0003 \u0010\u0006\u00f0"+
		"\u00f1\u0006\u0010\uffff\uffff\u0000\u00f1\u0101\u0001\u0000\u0000\u0000"+
		"\u00f2\u00f3\u0003\u000e\u0007\u0000\u00f3\u00f4\u0006\u0010\uffff\uffff"+
		"\u0000\u00f4\u0101\u0001\u0000\u0000\u0000\u00f5\u00f6\u0005#\u0000\u0000"+
		"\u00f6\u0101\u0006\u0010\uffff\uffff\u0000\u00f7\u00f8\u0005 \u0000\u0000"+
		"\u00f8\u0101\u0006\u0010\uffff\uffff\u0000\u00f9\u00fa\u0005\"\u0000\u0000"+
		"\u00fa\u0101\u0006\u0010\uffff\uffff\u0000\u00fb\u00fc\u0005\u0002\u0000"+
		"\u0000\u00fc\u00fd\u0003 \u0010\u0000\u00fd\u00fe\u0005\u0003\u0000\u0000"+
		"\u00fe\u00ff\u0006\u0010\uffff\uffff\u0000\u00ff\u0101\u0001\u0000\u0000"+
		"\u0000\u0100\u00e1\u0001\u0000\u0000\u0000\u0100\u00e5\u0001\u0000\u0000"+
		"\u0000\u0100\u00e7\u0001\u0000\u0000\u0000\u0100\u00ea\u0001\u0000\u0000"+
		"\u0000\u0100\u00ed\u0001\u0000\u0000\u0000\u0100\u00f2\u0001\u0000\u0000"+
		"\u0000\u0100\u00f5\u0001\u0000\u0000\u0000\u0100\u00f7\u0001\u0000\u0000"+
		"\u0000\u0100\u00f9\u0001\u0000\u0000\u0000\u0100\u00fb\u0001\u0000\u0000"+
		"\u0000\u0101\u0118\u0001\u0000\u0000\u0000\u0102\u0103\n\f\u0000\u0000"+
		"\u0103\u0104\u0007\u0000\u0000\u0000\u0104\u0105\u0003 \u0010\r\u0105"+
		"\u0106\u0006\u0010\uffff\uffff\u0000\u0106\u0117\u0001\u0000\u0000\u0000"+
		"\u0107\u0108\n\u000b\u0000\u0000\u0108\u0109\u0007\u0001\u0000\u0000\u0109"+
		"\u010a\u0003 \u0010\f\u010a\u010b\u0006\u0010\uffff\uffff\u0000\u010b"+
		"\u0117\u0001\u0000\u0000\u0000\u010c\u010d\n\b\u0000\u0000\u010d\u010e"+
		"\u0007\u0002\u0000\u0000\u010e\u010f\u0003 \u0010\t\u010f\u0110\u0006"+
		"\u0010\uffff\uffff\u0000\u0110\u0117\u0001\u0000\u0000\u0000\u0111\u0112"+
		"\n\u0007\u0000\u0000\u0112\u0113\u0007\u0003\u0000\u0000\u0113\u0114\u0003"+
		" \u0010\b\u0114\u0115\u0006\u0010\uffff\uffff\u0000\u0115\u0117\u0001"+
		"\u0000\u0000\u0000\u0116\u0102\u0001\u0000\u0000\u0000\u0116\u0107\u0001"+
		"\u0000\u0000\u0000\u0116\u010c\u0001\u0000\u0000\u0000\u0116\u0111\u0001"+
		"\u0000\u0000\u0000\u0117\u011a\u0001\u0000\u0000\u0000\u0118\u0116\u0001"+
		"\u0000\u0000\u0000\u0118\u0119\u0001\u0000\u0000\u0000\u0119!\u0001\u0000"+
		"\u0000\u0000\u011a\u0118\u0001\u0000\u0000\u0000\r\'1MYgku{\u00bb\u00c2"+
		"\u0100\u0116\u0118";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}