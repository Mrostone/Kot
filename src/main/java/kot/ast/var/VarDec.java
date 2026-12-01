package kot.ast.var;

import kot.assembly.Assembly;
import kot.ast.Exp;
import kot.ast.OpExp;
import kot.ast.type.IntType;
import kot.ast.type.StringType;
import kot.ast.type.Type;
import kot.binder.Binder;
import kot.utils.ErrorHandler;
import kot.utils.Position;
import kot.assembly.*;

public class VarDec extends Exp{
    public String name;
    public Exp init;
    public boolean isUsed;

    public VarDec(String name, Type type, Exp init, Position pos) {
        this.name = name;
        this.type = type;
        this.init = init;
        this.pos = pos;
        this.isUsed = false;
    }

    @Override
    public Binder bind(Binder bind) {
        try {
            bind.addVar(name, this);
        } catch (Exception e) {
            ErrorHandler.error(this, 3, e.getMessage());
        }
        if (init != null) {
            return init.bind(bind);
        }
        return bind;
    }

    @Override
    public void typeCheck() {
        if (init != null) {
            init.typeCheck();
            Type t = init.getType();
            if (t != this.type) {
                ErrorHandler.error(this, 4, "error type var got : " + this.type + " excpected : " + t);
            }
        }
    }

    @Override
    public Assembly assemble(Assembly asm) {
        String out = "";
        if (this.type == IntType.getInstance())
        {
            String var = "";
            if (init instanceof IntExp)
            {
                IntExp value = (IntExp) init;
                var = String.format("%s:\n\t.quad %d\n", name, value.value);
            }
            else if (init instanceof OpExp)
            {
                OpExp value = (OpExp) init;
                value.assemble(asm);
                var = String.format("%s:\n\t.quad %d\n", name, 0);
                out = asm.lastExp;
                out = out.concat("\tmov %r12, " + name + "\n");
            }
            asm.varMap.put(this, var);
        }
        if (this.type == StringType.getInstance())
        {
            init.assemble(asm);
            this.nameAssembly = init.nameAssembly;
        }
        asm.lastExp = out;
        //Todo other types
        return asm;
    }
}
