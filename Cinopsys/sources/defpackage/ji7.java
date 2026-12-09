package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ji7 implements xa9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ p60 d;
    public final /* synthetic */ ki7 e;
    public final /* synthetic */ pi7 f;
    public final /* synthetic */ gt5 g;

    public ji7(int i, int i2, Map map, p60 p60Var, ki7 ki7Var, pi7 pi7Var, gt5 gt5Var) {
        this.a = i;
        this.b = i2;
        this.c = map;
        this.d = p60Var;
        this.e = ki7Var;
        this.f = pi7Var;
        this.g = gt5Var;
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
        return this.c;
    }

    @Override // defpackage.xa9
    public final void d() {
        a27 a27Var;
        ci7 ci7Var = this.f.q;
        boolean zU0 = this.e.u0();
        gt5 gt5Var = this.g;
        if (!zU0 || (a27Var = ((b27) ci7Var.Y.d).x0) == null) {
            gt5Var.j(((b27) ci7Var.Y.d).H);
        } else {
            gt5Var.j(a27Var.H);
        }
    }

    @Override // defpackage.xa9
    public final gt5 g() {
        return this.d;
    }
}
