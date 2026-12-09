package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class r9d implements et5 {
    public final bt5 q;
    public final et5 t;
    public final pzf u;
    public final b0 v;

    public r9d(bt5 bt5Var, et5 et5Var) {
        boolean z;
        boolean z2;
        this.q = bt5Var;
        this.t = et5Var;
        pzf pzfVar = new pzf(new u3d((byte) 1));
        pzfVar.e();
        this.u = pzfVar;
        b0 b0Var = new b0(1, this, r9d.class, "observeReporter", "observeReporter(Lkotlin/jvm/functions/Function0;)V", 0, (byte) 12);
        this.v = b0Var;
        synchronized (bt5Var.c) {
            if (bt5Var.f) {
                z = true;
            } else {
                bt5Var.g.add(this);
                z = false;
            }
        }
        if (z) {
            b();
        }
        synchronized (bt5Var.c) {
            z2 = bt5Var.f;
        }
        if (z2) {
            return;
        }
        synchronized (bt5Var.c) {
            if (!bt5Var.f) {
                bt5Var.d++;
            }
        }
        j1d j1dVar = new j1d();
        pzfVar.d(et5Var, b0Var, new f6a((Object) j1dVar, (Object) et5Var, (byte) 7));
        if (j1dVar.q) {
            c();
        }
    }

    public final void a() {
        pzf pzfVar = this.u;
        pzfVar.a();
        pzfVar.f();
    }

    @Override // defpackage.et5
    public final /* bridge */ /* synthetic */ Object b() {
        a();
        return woi.a;
    }

    public final void c() {
        boolean z;
        int i;
        this.u.b(this.t);
        bt5 bt5Var = this.q;
        synchronized (bt5Var.c) {
            z = bt5Var.f;
        }
        if (!z) {
            bt5 bt5Var2 = this.q;
            synchronized (bt5Var2.c) {
                if (!bt5Var2.f && (i = bt5Var2.d) > 0) {
                    int i2 = i - 1;
                    bt5Var2.d = i2;
                    if (!bt5Var2.e && i2 == 0) {
                        bt5Var2.e = true;
                        bt5Var2.a.execute(bt5Var2.h);
                    }
                }
            }
        }
        a();
    }
}
