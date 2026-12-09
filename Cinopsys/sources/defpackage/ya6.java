package defpackage;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class ya6 implements vh2, xb3, vw2, q86, fzf, jg5 {
    public final /* synthetic */ byte q;
    public static final ya6 t = new ya6(1);
    public static final ya6 u = new ya6(2);
    public static final ya6 v = new ya6(3);
    public static final /* synthetic */ ya6 w = new ya6(4);
    public static final ya6 x = new ya6(5);
    public static final ya6 y = new ya6(6);
    public static final ya6 z = new ya6(7);
    public static final ya6 A = new ya6(8);
    public static final /* synthetic */ ya6 B = new ya6(9);
    public static final ya6 C = new ya6(10);
    public static final /* synthetic */ ya6 D = new ya6(11);
    public static final ya6 E = new ya6(12);
    public static final ya6 F = new ya6(13);
    public static final ya6 G = new ya6(14);
    public static final ya6 H = new ya6(15);
    public static final ya6 I = new ya6(16);
    public static final ya6 J = new ya6(17);
    public static final ya6 K = new ya6(18);
    public static final ya6 L = new ya6(19);
    public static final ya6 M = new ya6(20);
    public static final ya6 N = new ya6(21);

    public ya6() {
        this.q = (byte) 28;
        new ef8("BuildSyncPlan");
    }

    public static i4 a(String str) {
        Object next;
        ws4 ws4Var = i4.F;
        g2 g2VarE = tb2.e(ws4Var, ws4Var);
        do {
            if (!g2VarE.hasNext()) {
                next = null;
                break;
            }
            next = g2VarE.next();
        } while (!((i4) next).q.equals(str));
        i4 i4Var = (i4) next;
        return i4Var == null ? i4.u : i4Var;
    }

    public static kb0 d(String str) {
        Object next;
        ws4 ws4Var = kb0.z;
        g2 g2VarE = tb2.e(ws4Var, ws4Var);
        do {
            if (!g2VarE.hasNext()) {
                next = null;
                break;
            }
            next = g2VarE.next();
        } while (!((kb0) next).q.equals(str));
        kb0 kb0Var = (kb0) next;
        return kb0Var == null ? kb0.ENGLISH : kb0Var;
    }

    @Override // defpackage.jg5
    public final float b() {
        return 0.0f;
    }

    @Override // defpackage.q86
    public final e96 c() {
        return new h16();
    }

    public final hna e(String str, boolean z2) {
        gna gnaVar = new gna();
        no6 no6Var = new no6(pp6.E);
        no6Var.c = z2 ? mo6.t : mo6.q;
        no6Var.c("Authorization");
        no6Var.c("wetrakr-api-key");
        gnaVar.c.add(no6Var);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        gnaVar.a(30L, timeUnit);
        gnaVar.y = ohk.b(60L, timeUnit);
        if (z2) {
            gnaVar.d.add(new skj(str));
        }
        return new hna(gnaVar);
    }

    @Override // defpackage.jg5
    public final float f(float f, long j) {
        return 0.0f;
    }

    @Override // defpackage.vw2
    public final Object g(v70 v70Var) {
        Object objG = v70Var.g(new plc(zj1.class, Executor.class));
        objG.getClass();
        return e77.w((Executor) objG);
    }

    @Override // defpackage.jg5
    public final float h(float f, float f2, long j) {
        return 0.0f;
    }

    public final boolean i(nmg nmgVar, String str, boolean z2) {
        skg skgVar;
        skg skgVar2;
        Object obj = "?";
        if (z2) {
            if (nmgVar != null && (skgVar2 = nmgVar.a) != null) {
                obj = skgVar2;
            }
            obj.toString();
            return true;
        }
        if (str == null) {
            return false;
        }
        String str2 = nmgVar != null ? nmgVar.b : null;
        if (str2 == null) {
            if (nmgVar != null && (skgVar = nmgVar.a) != null) {
                obj = skgVar;
            }
            obj.toString();
            return true;
        }
        gu3 gu3Var = gu3.a;
        boolean zQ = gu3.q(str, str2);
        if (zQ) {
            Objects.toString(nmgVar.a);
        }
        return zQ;
    }

    @Override // defpackage.fzf
    public final boolean k(Object obj, Object obj2) {
        return e77.i(obj, obj2);
    }

    @Override // defpackage.jg5
    public final long m(float f) {
        return 0L;
    }

    @Override // defpackage.jg5
    public final float o(float f, float f2) {
        return 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.vh2
    public final void p(jn6 jn6Var, ojg ojgVar) {
        ja3 ja3Var = null;
        switch (this.q) {
            case 1:
                jn6Var.y.f(ap6.h, new jl((ut5) ojgVar, ja3Var, (byte) 0));
                break;
            default:
                jn6Var.v.f(ap6.l, new kl((vt5) ojgVar, ja3Var, (byte) 1));
                break;
        }
    }

    public final String toString() {
        switch (this.q) {
            case 19:
                return "StructuralEqualityPolicy";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ ya6(byte b) {
        this.q = b;
    }
}
