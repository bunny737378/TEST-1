package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class h15 {
    public static final h15 b;
    public static final h15 c;
    public final lr4 a;

    static {
        LinkedHashMap linkedHashMap = null;
        d35 d35Var = null;
        fuf fufVar = null;
        p32 p32Var = null;
        wnd wndVar = null;
        nxi nxiVar = null;
        b = new h15(new lr4(d35Var, fufVar, p32Var, wndVar, nxiVar, linkedHashMap, 127));
        c = new h15(new lr4(d35Var, fufVar, p32Var, wndVar, nxiVar, linkedHashMap, 95));
    }

    public h15(lr4 lr4Var) {
        this.a = lr4Var;
    }

    public final h15 a(h15 h15Var) {
        h15 h15Var2 = b;
        if (equals(h15Var2)) {
            return h15Var;
        }
        if (e77.i(h15Var, h15Var2)) {
            return this;
        }
        d35 d35VarC = h15Var.a.c();
        if (d35VarC == null) {
            d35VarC = this.a.c();
        }
        lr4 lr4Var = h15Var.a;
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
        return new h15(new lr4(d35VarC, fufVarF, p32VarA, wndVarE, nxiVarG, lr4Var.d() || this.a.d(), jk8.W(this.a.b(), lr4Var.b())));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof h15) && ((h15) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        if (equals(b)) {
            return "ExitTransition.None";
        }
        if (equals(c)) {
            return "ExitTransition.KeepUntilTransitionsFinished";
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
        boolean zD = lr4Var.d();
        StringBuilder sbT = tb2.t("ExitTransition:  Fade - ", string, ",  Slide - ", string2, ",  Shrink - ");
        tb2.A(sbT, string3, ",  Scale - ", string4, ",  Veil - ");
        sbT.append(string5);
        sbT.append(",  KeepUntilTransitionsFinished - ");
        sbT.append(zD);
        return sbT.toString();
    }
}
