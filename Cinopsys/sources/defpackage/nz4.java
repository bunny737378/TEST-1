package defpackage;

import java.io.Serializable;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes3.dex */
public final class nz4 implements ff8, Serializable {
    public hfg q;
    public LinkedBlockingQueue t;

    @Override // defpackage.ff8
    public final boolean a() {
        return true;
    }

    @Override // defpackage.ff8
    public final boolean b() {
        return true;
    }

    @Override // defpackage.ff8
    public final boolean c() {
        return true;
    }

    @Override // defpackage.ff8
    public final boolean d() {
        return true;
    }

    @Override // defpackage.ff8
    public final boolean e() {
        return true;
    }

    @Override // defpackage.ff8
    public final void f(String str, Throwable th) {
        k(5);
    }

    @Override // defpackage.ff8
    public final void g(String str, Throwable th) {
        k(4);
    }

    @Override // defpackage.ff8
    public final void h(String str) {
        k(2);
    }

    @Override // defpackage.ff8
    public final void i(String str) {
        k(5);
    }

    public final void k(int i) {
        jfg jfgVar = new jfg();
        System.currentTimeMillis();
        jfgVar.a = i;
        jfgVar.b = this.q;
        Thread.currentThread().getName();
        this.t.add(jfgVar);
    }
}
