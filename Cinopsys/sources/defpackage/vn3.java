package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class vn3 implements Iterator {
    public int q = -1;
    public pa5 t;
    public Object u;
    public boolean v;
    public boolean w;
    public pa5 x;
    public final /* synthetic */ wn3 y;

    public vn3(wn3 wn3Var) {
        this.y = wn3Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        wn3 wn3Var = this.y;
        jg2 jg2Var = wn3Var.t;
        if (!this.w) {
            this.w = true;
            this.u = null;
            while (this.u == null) {
                int i = this.q + 1;
                this.q = i;
                if (i >= jg2Var.c.size()) {
                    break;
                }
                pa5 pa5VarA = jg2Var.a((String) jg2Var.c.get(this.q));
                this.t = pa5VarA;
                this.u = pa5.a(pa5VarA.b, wn3Var.q);
            }
        }
        return this.u != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            w46.b();
            return null;
        }
        pa5 pa5Var = this.t;
        this.x = pa5Var;
        Object obj = this.u;
        this.w = false;
        this.v = false;
        this.t = null;
        this.u = null;
        return new un3(this.y, pa5Var, obj);
    }

    @Override // java.util.Iterator
    public final void remove() {
        qgl.C((this.x == null || this.v) ? false : true);
        this.v = true;
        this.x.e(this.y.q, null);
    }
}
