package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class e6a {
    public k6a a;
    public List b;
    public List c;
    public q6a d;
    public boolean e;
    public boolean f;
    public c6a g;

    public e6a(k6a k6aVar, boolean z, int i) {
        k6aVar.getClass();
        this.a = k6aVar;
        mp4 mp4Var = mp4.q;
        this.b = mp4Var;
        this.c = mp4Var;
        this.d = o6a.a;
        this.e = z;
        this.f = false;
    }

    public final boolean a() {
        c6a c6aVar = this.g;
        if (c6aVar == null || c6aVar.c) {
            return this.e;
        }
        return false;
    }

    public final boolean b() {
        c6a c6aVar = this.g;
        if (c6aVar == null || c6aVar.c) {
            return this.f;
        }
        return false;
    }

    public abstract void d();

    public void f(b6a b6aVar) {
        b6aVar.getClass();
    }

    public final void h() {
        c6a c6aVar = this.g;
        if (c6aVar == null || !c6aVar.f.h(this)) {
            return;
        }
        m6a m6aVar = c6aVar.d;
        m6aVar.getClass();
        if (equals(m6aVar.f)) {
            int i = m6aVar.g;
            o6a o6aVar = o6a.a;
            if (i == -1) {
                this.d = o6aVar;
                c();
            } else if (i == 1) {
                this.d = o6aVar;
                g();
            }
            m6aVar.f = null;
            m6aVar.g = 0;
            m6aVar.h = null;
        }
        m6aVar.d.remove(this);
        m6aVar.e.remove(this);
        this.g = null;
        m6aVar.b();
    }

    public final void i(boolean z) {
        m6a m6aVar;
        if (this.e != z) {
            this.e = z;
            c6a c6aVar = this.g;
            if (c6aVar == null || (m6aVar = c6aVar.d) == null) {
                return;
            }
            m6aVar.b();
        }
    }

    public void c() {
    }

    public void g() {
    }

    public void e(b6a b6aVar) {
    }
}
