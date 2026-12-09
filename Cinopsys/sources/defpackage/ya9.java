package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class ya9 implements xa9 {
    public final int a;
    public final int b;
    public final Map c;
    public final p60 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ab9 f;
    public final /* synthetic */ gt5 g;

    public ya9(int i, int i2, Map map, p60 p60Var, ab9 ab9Var, gt5 gt5Var) {
        this.e = i;
        this.f = ab9Var;
        this.g = gt5Var;
        this.a = i;
        this.b = i2;
        this.c = map;
        this.d = p60Var;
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
        ab9 ab9Var = this.f;
        boolean z = ab9Var instanceof og8;
        gt5 gt5Var = this.g;
        if (z) {
            gt5Var.j(((og8) ab9Var).H);
        } else {
            gt5Var.j(new trf(ab9Var.b(), ab9Var.r0(), this.e, ab9Var.getLayoutDirection()));
        }
    }

    @Override // defpackage.xa9
    public final gt5 g() {
        return this.d;
    }
}
