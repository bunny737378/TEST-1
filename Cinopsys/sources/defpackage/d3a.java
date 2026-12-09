package defpackage;

import android.os.Looper;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class d3a {
    public static final Object k = new Object();
    public final Object a;
    public final tjd b;
    public int c;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final dt j;

    public d3a(int i) {
        dra draVar = ehd.w;
        this.a = new Object();
        this.b = new tjd();
        this.c = 0;
        this.f = k;
        this.j = new dt(this, (byte) 4);
        this.e = draVar;
        this.g = 0;
    }

    public static void a(String str) {
        zd0.k0().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        ds.r(lra.p("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(c88 c88Var) {
        if (c88Var.t) {
            if (!c88Var.e()) {
                c88Var.a(false);
                return;
            }
            int i = c88Var.u;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            c88Var.u = i2;
            c88Var.q.m(this.e);
        }
    }

    public final void c(c88 c88Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (c88Var != null) {
                b(c88Var);
                c88Var = null;
            } else {
                tjd tjdVar = this.b;
                tjdVar.getClass();
                rjd rjdVar = new rjd(tjdVar);
                tjdVar.u.put(rjdVar, Boolean.FALSE);
                while (rjdVar.hasNext()) {
                    b((c88) ((Map.Entry) rjdVar.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(ns7 ns7Var, cla claVar) {
        a("observe");
        if (ns7Var.h().i != ds7.q) {
            b88 b88Var = new b88(this, ns7Var, claVar);
            c88 c88Var = (c88) this.b.b(claVar, b88Var);
            if (c88Var == null) {
                ns7Var.h().a(b88Var);
            } else {
                if (c88Var.d(ns7Var)) {
                    return;
                }
                ds.i("Cannot add the same observer with different lifecycles");
            }
        }
    }

    public final void g(Object obj) {
        boolean z;
        synchronized (this.a) {
            z = this.f == k;
            this.f = obj;
        }
        if (z) {
            zd0 zd0VarK0 = zd0.k0();
            dt dtVar = this.j;
            my3 my3Var = zd0VarK0.f;
            if (my3Var.h == null) {
                synchronized (my3Var.f) {
                    if (my3Var.h == null) {
                        my3Var.h = my3.k0(Looper.getMainLooper());
                    }
                }
            }
            my3Var.h.post(dtVar);
        }
    }

    public void h(cla claVar) {
        c88 c88Var;
        a("removeObserver");
        tjd tjdVar = this.b;
        WeakHashMap weakHashMap = tjdVar.u;
        qjd qjdVar = tjdVar.q;
        while (true) {
            c88Var = null;
            if (qjdVar == null) {
                break;
            }
            if (qjdVar.q.equals(claVar)) {
                tjdVar.v--;
                if (!weakHashMap.isEmpty()) {
                    Iterator it = weakHashMap.keySet().iterator();
                    while (it.hasNext()) {
                        ((sjd) it.next()).a(qjdVar);
                    }
                }
                qjd qjdVar2 = qjdVar.v;
                qjd qjdVar3 = qjdVar.u;
                if (qjdVar2 != null) {
                    qjdVar2.u = qjdVar3;
                } else {
                    tjdVar.q = qjdVar3;
                }
                qjd qjdVar4 = qjdVar.u;
                if (qjdVar4 != null) {
                    qjdVar4.v = qjdVar2;
                } else {
                    tjdVar.t = qjdVar2;
                }
                qjdVar.u = null;
                qjdVar.v = null;
                c88Var = qjdVar.t;
                break;
            }
            qjdVar = qjdVar.u;
        }
        if (c88Var == null) {
            return;
        }
        c88Var.b();
        c88Var.a(false);
    }

    public final void i(Object obj) {
        a("setValue");
        this.g++;
        this.e = obj;
        c(null);
    }

    public void e() {
    }

    public void f() {
    }

    public d3a() {
        this.a = new Object();
        this.b = new tjd();
        this.c = 0;
        Object obj = k;
        this.f = obj;
        this.j = new dt(this, (byte) 4);
        this.e = obj;
        this.g = -1;
    }
}
