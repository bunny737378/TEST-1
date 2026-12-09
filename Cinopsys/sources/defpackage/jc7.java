package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class jc7 extends c2 {
    public final pb7 f;
    public final i9e g;
    public final Iterator h;
    public final ya7 i;
    public String j;
    public wa7 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jc7(ha7 ha7Var, pb7 pb7Var, i9e i9eVar, String str, i9e i9eVar2) {
        super(ha7Var, str);
        ha7Var.getClass();
        i9eVar.getClass();
        this.f = pb7Var;
        this.g = i9eVar2;
        this.h = pb7Var.q.entrySet().iterator();
        this.i = this.e.c ? null : new ya7(i9eVar);
    }

    @Override // defpackage.c2
    public wa7 G(String str) {
        str.getClass();
        wa7 wa7Var = this.k;
        return wa7Var == null ? (wa7) jk8.R(str, this.f) : wa7Var;
    }

    @Override // defpackage.c2
    public String S(i9e i9eVar, int i) {
        i9eVar.getClass();
        String str = this.j;
        return str == null ? i9eVar.g(i) : str;
    }

    @Override // defpackage.c2
    public final wa7 U() {
        return this.f;
    }

    @Override // defpackage.c2, defpackage.jv3
    public final h13 c(i9e i9eVar) {
        i9eVar.getClass();
        i9e i9eVar2 = this.g;
        if (i9eVar != i9eVar2) {
            return super.c(i9eVar);
        }
        wa7 wa7VarH = H();
        String strA = i9eVar2.a();
        if (wa7VarH instanceof pb7) {
            return new jc7(this.c, (pb7) wa7VarH, i9eVar, this.d, this.g);
        }
        throw new ua7(zsk.G("Expected " + r1d.a(pb7.class).d() + ", but had " + r1d.a(wa7VarH.getClass()).d() + " as the serialized body of " + strA, -1, W(), null, this.c.a.h ? zsk.N(wa7VarH.toString(), -1).toString() : null));
    }

    @Override // defpackage.h13
    public int k(i9e i9eVar) {
        i9eVar.getClass();
        while (true) {
            Iterator it = this.h;
            boolean zHasNext = it.hasNext();
            ya7 ya7Var = this.i;
            if (!zHasNext) {
                int iB = ya7Var != null ? ya7Var.b() : -1;
                if (iB != -1) {
                    this.j = i9eVar.g(iB);
                    this.k = null;
                }
                return iB;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            ha7 ha7Var = this.c;
            int I = ual.I(i9eVar, ha7Var, str);
            if (I != -3) {
                if (ya7Var != null) {
                    ya7Var.a(I);
                }
                this.j = str;
                this.k = (wa7) entry.getValue();
                return I;
            }
            if (!str.equals(this.d) && !ual.L(ha7Var, i9eVar)) {
                throw new ua7(zsk.G(bjb.h('\'', "Encountered an unknown key '", str), -1, W(), "Use 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.", ha7Var.a.h ? zsk.N(this.f.toString(), -1).toString() : null));
            }
        }
    }

    @Override // defpackage.c2, defpackage.jv3
    public final boolean x() {
        ya7 ya7Var = this.i;
        return !(ya7Var != null ? ya7Var.b : false) && super.x();
    }

    public /* synthetic */ jc7(ha7 ha7Var, pb7 pb7Var, i9e i9eVar, String str, int i) {
        this(ha7Var, pb7Var, i9eVar, (i & 8) != 0 ? null : str, (i9e) null);
    }
}
