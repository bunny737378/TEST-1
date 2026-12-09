package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class hcl {
    public final y9l a;

    public hcl(y9l y9lVar) {
        this.a = y9lVar;
    }

    public static v b(nfl nflVar) {
        pal palVar = new pal();
        palVar.z = nflVar;
        mxi mxiVar = new mxi((Object) palVar, (byte) 6);
        nflVar.getClass();
        x74 x74Var = x74.q;
        nflVar.b.c(new x1l(x74Var, mxiVar));
        nflVar.p();
        int i = x.D;
        v vVar = new v(palVar, h60.class, fcl.a);
        palVar.a(vVar, bv3.I(x74Var, vVar));
        return vVar;
    }

    public final v a(fjk fjkVar) throws Throwable {
        String string;
        String simpleName = cal.class.getSimpleName();
        y9l y9lVar = this.a;
        u78 u78VarK = uh7.K(y9lVar.f, simpleName, fjkVar);
        String strF = n50.f();
        if (strF == null) {
            string = "__PH_INTERNAL__NO_PROCESS__";
        } else {
            int length = strF.length() + 1;
            int iIdentityHashCode = System.identityHashCode(cal.class);
            StringBuilder sb = new StringBuilder(length + String.valueOf(iIdentityHashCode).length());
            sb.append(strF);
            sb.append('|');
            sb.append(iIdentityHashCode);
            string = sb.toString();
        }
        qzk qzkVar = new qzk((Object) y9lVar, (Serializable) string, (Object) u78VarK, (byte) 3);
        zn7 zn7VarQ = j27.q();
        zn7VarQ.n(u78VarK);
        zn7VarQ.g(qzkVar);
        zn7VarQ.l();
        zn7VarQ.i(v76.e);
        zn7VarQ.h();
        j27 j27VarA = zn7VarQ.a();
        dh1 dh1Var = (dh1) j27VarA.t;
        ual.q("Listener has already been released.", dh1Var.b());
        iik iikVar = (iik) j27VarA.u;
        ual.q("Listener has already been released.", iikVar.a());
        h36 h36Var = y9lVar.j;
        h36Var.getClass();
        jyg jygVar = new jyg();
        fik fikVar = new fik(new pik(new gik(dh1Var, iikVar), jygVar), h36Var.A.get(), y9lVar);
        cjk cjkVar = h36Var.E;
        cjkVar.sendMessage(cjkVar.obtainMessage(8, fikVar));
        return b(jygVar.a);
    }
}
