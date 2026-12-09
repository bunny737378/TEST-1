package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class za9 implements xa9 {
    public final int a;
    public final int b;
    public final xs c;
    public final m0 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ab9 f;
    public final /* synthetic */ p0 g;

    public za9(int i, int i2, xs xsVar, m0 m0Var, ab9 ab9Var, p0 p0Var) {
        this.e = i;
        this.f = ab9Var;
        this.g = p0Var;
        this.a = i;
        this.b = i2;
        this.c = xsVar;
        this.d = m0Var;
    }

    @Override // defpackage.xa9
    public final int a() {
        return this.b;
    }

    @Override // defpackage.xa9
    public final int b() {
        return this.a;
    }

    @Override // defpackage.xa9
    public final Map c() {
        return np4.q;
    }

    @Override // defpackage.xa9
    public final void d() {
        ab9 ab9Var = this.f;
        boolean z = ab9Var instanceof og8;
        p0 p0Var = this.g;
        if (z) {
            p0Var.j(((og8) ab9Var).H);
        } else {
            p0Var.j(new trf(ab9Var.b(), ab9Var.r0(), this.e, ab9Var.getLayoutDirection()));
        }
    }

    @Override // defpackage.xa9
    public final gt5 e() {
        return this.c;
    }

    @Override // defpackage.xa9
    public final ut5 f() {
        return this.d;
    }
}
