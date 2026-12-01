package kot.ast.function;

import java.util.List;

import kot.ast.type.Type;
import kot.ast.type.VoidType;
import kot.ast.var.IntExp;
import kot.ast.var.VarDec;
import kot.binder.Binder;
import kot.utils.*;
import kot.assembly.*;
import kot.ast.*;

public class FunctionDec extends Exp{
    public String name;
    public List<VarDec> list;
    public SeqExp body;
    public boolean isUsed;
    public boolean isCompile;

    public FunctionDec(Type type, String name, List<VarDec> list, SeqExp body, Position pos){
        this.type = type;
        this.name = name;
        this.list = list;
        this.body = body;
        this.pos = pos;
        this.isUsed = false;
        this.isCompile = false;
    }

    @Override
    public Binder bind(Binder bind) {
        try {
            bind.addFunc(name, this);
        } catch (Exception e) {
            ErrorHandler.error(this, 3, e.getMessage());
        }

        bind.newVar();
        for (VarDec v : list) {
            bind = v.bind(bind);
        }
        if (body != null) {
            bind = body.bind(bind);
        }
        bind.popVar();

        if(this.name.equals("main"))
        {
            this.isUsed = true;
        }

        return bind;
    }

    @Override
    public void typeCheck() {
        for (VarDec v : list) {
            v.typeCheck();
        }
        if (body != null) {
            body.typeCheck();
            if (body.getType() == VoidType.getInstance() && name.equals("main"))
            {
                IntExp intExp = new IntExp("0", this.pos);
                ReturnExp returnExp = new ReturnExp(intExp, this.pos);
                body.list.addLast(returnExp);
            }
            else if (body.getType() != this.type) {
                ErrorHandler.error(this, 4, "type body different from type function " + this.type + " and " + body.getType());
            }
        }
    }

    @Override
    public void clean() {
        if (body != null) {
            body.clean();
        }
    }

    @Override 
    public Assembly assemble(Assembly asm) {
        if(this.isCompile)
        {
            return asm;
        }
        this.isCompile = true;
        if(name.equals("_main"))
        {
            SeqExp seqBody = (SeqExp) body;
            asm.main = seqBody;
        }
        else
        {
            int arg = 0;
            for (VarDec varDec : list)
            {
                varDec.nameAssembly = Regs.getReg(arg);
                arg++;
            }
        }
        if(body != null)
        {
            body.nameAssembly = this.name;
            asm = body.assemble(asm);
        }
        return asm;
    }
}
