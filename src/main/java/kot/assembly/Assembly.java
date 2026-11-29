package kot.assembly;

import kot.ast.*;
import kot.ast.var.*;

import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import kot.ast.function.FunctionDec;

public class Assembly {
    Ast ast;
    String file;
    String out = ".globl _start\n\n";

    public HashMap<VarDec,String> varMap;
    public HashMap<StringExp,String> stringMap;
    public HashMap<Exp,String> funcMap;
    public SeqExp main = null;
    public int nbFunc;
    public int nbString;
    public int nbIf;
    public String lastExp;
    public boolean isIf;

    public Assembly(Ast ast, String file) {
        this.ast = ast;
        this.file = file;
        this.varMap = new HashMap<>();
        this.funcMap = new HashMap<>();
        this.stringMap = new HashMap<>();
        this.nbFunc = 0;
        this.nbString = 0;
        this.nbIf = 0;
        this.lastExp = null;
        this.isIf = false;
    }

    public void convert() {
        for (Exp exp : ast.exps)
        {
            if(exp instanceof SeqExp)
            {
                continue;
            }
            else
            {
                exp.assemble(this);
            }
        }
        for (Exp exp : funcMap.keySet())
        {
            out = out.concat(".globl " + exp.nameAssembly + "\n");
        }
        if(!varMap.isEmpty() || isIf)
        {
            out = out.concat("\n.section .data\n\n");
        }
        if(isIf)
        {
            out = out.concat("return_val:\n\t.byte 0\n");
        }
        for (VarDec varDec : varMap.keySet())
        {
            out = out.concat(varMap.get(varDec));
        }
        out = out.concat("\n");

        if(!stringMap.isEmpty())
        {
            out = out.concat("\n.section .rodata\n\n");
        }
        for (StringExp stringExp : stringMap.keySet())
        {
            out = out.concat(stringMap.get(stringExp));
        }
        out = out.concat("\n");
        out = out.concat(".text\n_start:\n");
        out = out.concat("\tcall " + main.nameAssembly + "\n");
        out = out.concat("\tmov %rax, %rdi\n\tcall my_exit\n\tret\n\n");
        for (Exp exp : funcMap.keySet())
        {
            out = out.concat(funcMap.get(exp));
        }
        //out = out.concat("\txor %rdi, %rdi\n\tcall my_exit\n\tret\n");
        try {
            FileWriter fWriter = new FileWriter(file);

            fWriter.write(out);

            fWriter.close();
        }
        catch (IOException e) {
            System.out.print(e.getMessage());
        }
    }
}