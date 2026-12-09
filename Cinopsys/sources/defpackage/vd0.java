package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class vd0 implements xa9 {
    public final int a;
    public final int b;
    public final Map c;
    public final p60 d;
    public final /* synthetic */ gt5 e;
    public final /* synthetic */ wd0 f;

    public vd0(int i, int i2, Map map, p60 p60Var, gt5 gt5Var, wd0 wd0Var) {
        this.e = gt5Var;
        this.f = wd0Var;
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
        this.e.j(this.f.q.H);
    }

    @Override // defpackage.xa9
    public final gt5 g() {
        return this.d;
    }
}
