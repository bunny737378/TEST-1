package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class wr4 {
    public static final wr4 b = new wr4(new lr4((d35) null, (fuf) null, (p32) null, (wnd) null, (nxi) null, (LinkedHashMap) null, 127));
    public final lr4 a;

    public wr4(lr4 lr4Var) {
        this.a = lr4Var;
    }

    public final wr4 a(wr4 wr4Var) {
        wr4 wr4Var2 = b;
        if (equals(wr4Var2)) {
            return wr4Var;
        }
        if (e77.i(wr4Var, wr4Var2)) {
            return this;
        }
        d35 d35VarC = wr4Var.a.c();
        if (d35VarC == null) {
            d35VarC = this.a.c();
        }
        lr4 lr4Var = wr4Var.a;
        fuf fufVarF = lr4Var.f();
        if (fufVarF == null) {
            fufVarF = this.a.f();
        }
        p32 p32VarA = lr4Var.a();
        if (p32VarA == null) {
            p32VarA = this.a.a();
        }
        wnd wndVarE = lr4Var.e();
        if (wndVarE == null) {
            wndVarE = this.a.e();
        }
        nxi nxiVarG = lr4Var.g();
        if (nxiVarG == null) {
            nxiVarG = this.a.g();
        }
        return new wr4(new lr4(d35VarC, fufVarF, p32VarA, wndVarE, nxiVarG, jk8.W(this.a.b(), lr4Var.b()), 32));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof wr4) && ((wr4) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        if (equals(b)) {
            return "EnterTransition.None";
        }
        lr4 lr4Var = this.a;
        d35 d35VarC = lr4Var.c();
        String string = d35VarC != null ? d35VarC.toString() : null;
        fuf fufVarF = lr4Var.f();
        String string2 = fufVarF != null ? fufVarF.toString() : null;
        p32 p32VarA = lr4Var.a();
        String string3 = p32VarA != null ? p32VarA.toString() : null;
        wnd wndVarE = lr4Var.e();
        String string4 = wndVarE != null ? wndVarE.toString() : null;
        nxi nxiVarG = lr4Var.g();
        String string5 = nxiVarG != null ? nxiVarG.toString() : null;
        StringBuilder sbT = tb2.t("EnterTransition: Fade - ", string, ", Slide - ", string2, ", Shrink - ");
        tb2.A(sbT, string3, ", Scale - ", string4, ", Veil - ");
        sbT.append(string5);
        return sbT.toString();
    }
}
