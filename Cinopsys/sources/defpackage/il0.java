package defpackage;

import android.util.Log;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class il0 implements l3d {
    public final g4d a;
    public final hc3 b;
    public final tv5 c;

    public il0(g4d g4dVar) {
        ufg ufgVarQ = jn4.q();
        ay3 ay3Var = xc4.a;
        da3 da3VarA = bv3.a(i53.G(ufgVarQ, gx3.u));
        this.a = g4dVar;
        this.b = da3VarA;
        this.c = new tv5();
    }

    @Override // defpackage.l3d
    public final void a(int i) {
        i53.A(this.b, null, null, new fl0(this, i, null, (byte) 0), 3);
    }

    @Override // defpackage.l3d
    public final void b(int i) {
        this.c.a(i);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0089  */
    /* JADX WARN: Code duplicated, block: B:36:0x0093  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x0093, please report this as an issue */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object c(int i, la3 la3Var) {
        gl0 gl0Var;
        int i2;
        Map map;
        se8 se8Var;
        if (la3Var instanceof gl0) {
            gl0Var = (gl0) la3Var;
            int i3 = gl0Var.y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                gl0Var.y = i3 - Integer.MIN_VALUE;
            } else {
                gl0Var = new gl0(this, la3Var);
            }
        } else {
            gl0Var = new gl0(this, la3Var);
        }
        Object objE = gl0Var.w;
        int i4 = gl0Var.y;
        g4d g4dVar = this.a;
        tv5 tv5Var = this.c;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (i4 == 0) {
            d26.N(objE);
            if (!tv5Var.b(i)) {
                l4d l4dVar = l4d.Audiences;
                gl0Var.v = i;
                gl0Var.y = 1;
                objE = g4dVar.e(l4dVar, gl0Var);
                if (objE != jc3Var) {
                }
                return jc3Var;
            }
            return woiVar;
        }
        if (i4 == 1) {
            i = gl0Var.v;
            d26.N(objE);
        } else {
            if (i4 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = gl0Var.v;
            d26.N(objE);
        }
        map = (Map) objE;
        if (map != null) {
            se8Var = se8.VERBOSE;
            if (m23.a.compareTo(se8Var) <= 0) {
                Log.v(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), "Warmed audiences cache: " + map.size() + " audience(s).");
            }
            tv5Var.c(i2, map);
        }
        return woiVar;
        j33 j33Var = (j33) objE;
        if (j33Var != null) {
            String str = "default";
            q4d q4dVar = (q4d) j33Var.get("default");
            if (q4dVar != null) {
                if ((q4dVar.b ? q4dVar : null) != null) {
                    gl0Var.v = i;
                    gl0Var.y = 2;
                    objE = i53.T(g4dVar.f, new ub2(g4dVar, l4d.Audiences, str, new un(this), null, (byte) 5), gl0Var);
                    if (objE != jc3Var) {
                        i2 = i;
                        map = (Map) objE;
                        if (map != null) {
                            se8Var = se8.VERBOSE;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.v(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), "Warmed audiences cache: " + map.size() + " audience(s).");
                            }
                            tv5Var.c(i2, map);
                        }
                    }
                    return jc3Var;
                }
            }
        }
        return woiVar;
    }

    public final void d(int i) {
        i53.A(this.b, null, null, new hl0(this, i, null, (byte) 0), 3);
    }
}
