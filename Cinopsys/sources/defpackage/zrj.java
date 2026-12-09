package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class zrj {
    public final ol9 a;
    public final vt5 b;
    public final gt5 c;
    public final ut5 d;
    public final ut5 e;
    public final gt5 f;
    public final z25 g;
    public final AtomicInteger h;
    public final AtomicInteger i;
    public final AtomicInteger j;

    public zrj(ol9 ol9Var, vt5 vt5Var, gt5 gt5Var, ut5 ut5Var, ut5 ut5Var2, gt5 gt5Var2, z25 z25Var) {
        ol9Var.getClass();
        gt5Var.getClass();
        ut5Var.getClass();
        ut5Var2.getClass();
        gt5Var2.getClass();
        z25Var.getClass();
        this.a = ol9Var;
        this.b = vt5Var;
        this.c = gt5Var;
        this.d = ut5Var;
        this.e = ut5Var2;
        this.f = gt5Var2;
        this.g = z25Var;
        this.h = new AtomicInteger(0);
        this.i = new AtomicInteger(0);
        this.j = new AtomicInteger(0);
    }

    public final smg a() {
        return new smg(this.h.get(), this.i.get(), this.j.get());
    }

    public final z25 b() {
        return this.g;
    }

    public final AtomicInteger c() {
        return this.j;
    }

    public final gt5 d() {
        return this.f;
    }

    public final vt5 e() {
        return this.b;
    }

    public final ut5 f() {
        return this.e;
    }

    public final AtomicInteger g() {
        return this.h;
    }

    public final ut5 h() {
        return this.d;
    }

    public final AtomicInteger i() {
        return this.i;
    }

    public final gt5 j() {
        return this.c;
    }

    public final ol9 k() {
        return this.a;
    }
}
