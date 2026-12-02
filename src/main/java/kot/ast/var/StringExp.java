package kot.ast.var;

import kot.assembly.Assembly;
import kot.ast.Exp;
import kot.ast.type.StringType;
import kot.utils.Position;

public class StringExp extends Exp{
    public String value;

    public StringExp(String value, Position pos)
    {
        this.value = value;
        this.pos = pos;
    }

    @Override
    public void typeCheck() {
        this.type = StringType.getInstance();
    }

    @Override
    public Assembly assemble(Assembly asm) {
        String name = "string_" + asm.nbString;
        this.nameAssembly = name;
        asm.nbString++;
        value = value.replaceAll("\n", "\\\\n");
        String var = String.format("%s: .asciz \"%s\"\n\t.equ len, . - %s\n", name, value, name);
        asm.stringMap.put(this, var);
        asm.accessExp = "$" + name;
        asm.requiredExp = "";
        return asm;
    }
}
