package defpackage;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public final class nna extends ojg implements ut5 {
    public wp1 A;
    public m1d B;
    public boolean C;
    public /* synthetic */ Object D;
    public final /* synthetic */ wp1 E;
    public final /* synthetic */ yb3 F;
    public final /* synthetic */ ps1 G;
    public final /* synthetic */ ty2 H;
    public Closeable w;
    public yb3 x;
    public ps1 y;
    public ty2 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nna(wp1 wp1Var, yb3 yb3Var, ps1 ps1Var, ty2 ty2Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.E = wp1Var;
        this.F = yb3Var;
        this.G = ps1Var;
        this.H = ty2Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((nna) v((ja3) obj2, (wfk) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        nna nnaVar = new nna(this.E, this.F, this.G, this.H, ja3Var);
        nnaVar.D = obj;
        return nnaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v8 */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        Throwable th;
        ?? r6;
        ty2 ty2Var;
        wp1 wp1Var;
        Closeable closeable;
        m1d m1dVar;
        yb3 yb3Var;
        ps1 ps1Var;
        wfk wfkVar = (wfk) this.D;
        boolean z = this.C;
        Throwable th2 = null;
        try {
            if (!z) {
                d26.N(obj);
                wp1 wp1Var2 = this.E;
                m1d m1dVar2 = new m1d();
                yb3 yb3Var2 = this.F;
                ps1 ps1Var2 = this.G;
                ty2Var = this.H;
                wp1Var = wp1Var2;
                closeable = wp1Var;
                m1dVar = m1dVar2;
                yb3Var = yb3Var2;
                ps1Var = ps1Var2;
            } else {
                if (!z) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                m1d m1dVar3 = this.B;
                wp1 wp1Var3 = this.A;
                ty2 ty2Var2 = this.z;
                ps1 ps1Var3 = this.y;
                yb3 yb3Var3 = this.x;
                Closeable closeable2 = this.w;
                d26.N(obj);
                ps1Var = ps1Var3;
                closeable = closeable2;
                wp1Var = wp1Var3;
                yb3Var = yb3Var3;
                ty2Var = ty2Var2;
                m1dVar = m1dVar3;
            }
            while (wp1Var.isOpen() && ick.f0(yb3Var) && m1dVar.q >= 0) {
                try {
                    int iH0 = ul8.h0(ps1Var, new sz(m1dVar, wp1Var, wfkVar, ty2Var, yb3Var));
                    Throwable thB = ps1Var.b();
                    if (thB != null) {
                        throw thB;
                    }
                    if (iH0 == -1) {
                        break;
                    }
                    ps1Var.l();
                    if (!ps1Var.m()) {
                        this.D = wfkVar;
                        this.w = closeable;
                        this.x = yb3Var;
                        this.y = ps1Var;
                        this.z = ty2Var;
                        this.A = wp1Var;
                        this.B = m1dVar;
                        this.C = true;
                        Object objE = ps1Var.e(this);
                        jc3 jc3Var = jc3.q;
                        if (objE == jc3Var) {
                            return jc3Var;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    r6 = closeable;
                    if (r6 != 0) {
                        try {
                            r6.close();
                        } catch (Throwable th4) {
                            gq4.G(th, th4);
                        }
                    }
                    th2 = th;
                }
            }
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (Throwable th5) {
                    th2 = th5;
                }
            }
        } catch (Throwable th6) {
            th = th6;
            r6 = yb3Var;
        }
        if (th2 == null) {
            return woi.a;
        }
        throw th2;
    }
}
