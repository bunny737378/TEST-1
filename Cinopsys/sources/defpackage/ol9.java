package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class ol9 {
    public final wv0 a;
    public final cng b;
    public final int c;
    public final int d;
    public final AtomicInteger e;
    public final AtomicInteger f;
    public final /* synthetic */ ql9 g;

    public ol9(ql9 ql9Var, wv0 wv0Var, cng cngVar, int i, int i2) {
        wv0Var.getClass();
        cngVar.getClass();
        this.g = ql9Var;
        this.a = wv0Var;
        this.b = cngVar;
        this.c = i;
        this.d = i2;
        this.e = new AtomicInteger(0);
        this.f = new AtomicInteger(0);
    }

    public final Object a(ja3 ja3Var) {
        int iAddAndGet = this.f.addAndGet(1);
        if (iAddAndGet % 5 == 0) {
            Object objM0 = this.g.a.m0(this.a, this.b.name(), this.c, this.d + iAddAndGet, ja3Var);
            if (objM0 == jc3.q) {
                return objM0;
            }
        }
        return woi.a;
    }

    public final int b() {
        return this.e.addAndGet(1) + this.d;
    }
}
