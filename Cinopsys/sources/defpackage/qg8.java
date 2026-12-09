package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class qg8 extends og8 implements sa9 {
    public final gca M;
    public LinkedHashMap O;
    public xa9 Q;
    public final l3a R;
    public long N = 0;
    public final rg8 P = new rg8(this);

    public qg8(gca gcaVar) {
        this.M = gcaVar;
        l3a l3aVar = qka.a;
        this.R = new l3a();
    }

    @Override // defpackage.og8
    public final og8 G0() {
        gca gcaVar = this.M.P;
        if (gcaVar != null) {
            return gcaVar.o1();
        }
        return null;
    }

    @Override // defpackage.og8
    public final dh7 I0() {
        return this.P;
    }

    @Override // defpackage.og8
    public final boolean J0() {
        return this.Q != null;
    }

    @Override // defpackage.og8
    public final ci7 K0() {
        return this.M.M;
    }

    @Override // defpackage.og8
    public final xa9 L0() {
        xa9 xa9Var = this.Q;
        if (xa9Var != null) {
            return xa9Var;
        }
        throw lra.g("LookaheadDelegate has not been measured yet when measureResult is requested.");
    }

    @Override // defpackage.og8
    public final og8 M0() {
        gca gcaVar = this.M.Q;
        if (gcaVar != null) {
            return gcaVar.o1();
        }
        return null;
    }

    @Override // defpackage.lib, defpackage.sa9
    public final Object O() {
        return this.M.O();
    }

    @Override // defpackage.og8
    public final long O0() {
        return this.N;
    }

    @Override // defpackage.og8
    public final void Y0() {
        p0(this.N, 0.0f, null);
    }

    @Override // defpackage.w04
    public final float b() {
        return this.M.b();
    }

    public final long c1() {
        return (((long) this.q) << 32) | (((long) this.t) & 4294967295L);
    }

    public void e1() {
        L0().d();
    }

    @Override // defpackage.w67
    public final eh7 getLayoutDirection() {
        return this.M.M.S;
    }

    public final void h1(long j) {
        if (!r47.b(this.N, j)) {
            this.N = j;
            gca gcaVar = this.M;
            ug8 ug8Var = gcaVar.M.Z.q;
            if (ug8Var != null) {
                ug8Var.F0();
            }
            og8.R0(gcaVar);
        }
        if (this.G) {
            return;
        }
        F0(L0());
    }

    public final long i1(qg8 qg8Var, boolean z) {
        long jD = 0;
        while (!this.equals(qg8Var)) {
            if (!this.D || !z) {
                jD = r47.d(jD, this.N);
            }
            gca gcaVar = this.M.Q;
            gcaVar.getClass();
            this = gcaVar.o1();
            this.getClass();
        }
        return jD;
    }

    public final void j1(xa9 xa9Var) {
        LinkedHashMap linkedHashMap;
        if (xa9Var != null) {
            s0((((long) xa9Var.b()) << 32) | (((long) xa9Var.a()) & 4294967295L));
        } else {
            s0(0L);
        }
        if (!e77.i(this.Q, xa9Var) && xa9Var != null && ((((linkedHashMap = this.O) != null && !linkedHashMap.isEmpty()) || !xa9Var.c().isEmpty()) && !e77.i(xa9Var.c(), this.O))) {
            ug8 ug8Var = this.M.M.Z.q;
            ug8Var.getClass();
            ug8Var.K.f();
            LinkedHashMap linkedHashMap2 = this.O;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                this.O = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(xa9Var.c());
        }
        this.Q = xa9Var;
    }

    @Override // defpackage.lib
    public final void p0(long j, float f, gt5 gt5Var) {
        h1(j);
        if (this.F) {
            return;
        }
        e1();
    }

    @Override // defpackage.w04
    public final float r0() {
        return this.M.r0();
    }

    @Override // defpackage.og8, defpackage.w67
    public final boolean u0() {
        return true;
    }
}
