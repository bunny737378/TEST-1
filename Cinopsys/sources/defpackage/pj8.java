package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes2.dex */
public final class pj8 implements Iterator {
    public final /* synthetic */ byte A;
    public int q;
    public int t = -1;
    public sj8 u;
    public AtomicReferenceArray v;
    public rj8 w;
    public un3 x;
    public un3 y;
    public final /* synthetic */ dk8 z;

    public pj8(dk8 dk8Var, byte b) {
        this.A = b;
        this.z = dk8Var;
        this.q = dk8Var.u.length - 1;
        a();
    }

    public final void a() {
        this.x = null;
        if (e() || f()) {
            return;
        }
        while (true) {
            int i = this.q;
            if (i < 0) {
                return;
            }
            sj8[] sj8VarArr = this.z.u;
            this.q = i - 1;
            sj8 sj8Var = sj8VarArr[i];
            this.u = sj8Var;
            if (sj8Var.t != 0) {
                AtomicReferenceArray atomicReferenceArray = this.u.w;
                this.v = atomicReferenceArray;
                this.t = atomicReferenceArray.length() - 1;
                if (f()) {
                    return;
                }
            }
        }
    }

    public final boolean b(rj8 rj8Var) {
        sj8 sj8Var;
        dk8 dk8Var = this.z;
        try {
            Object key = rj8Var.getKey();
            nj8 nj8Var = rj8Var.getKey() == null ? null : nj8.q;
            if (nj8Var == null) {
                return false;
            }
            this.x = new un3(dk8Var, key, nj8Var);
            return true;
        } finally {
            this.u.e();
        }
    }

    public final Object c() {
        return d();
    }

    public final un3 d() {
        un3 un3Var = this.x;
        if (un3Var == null) {
            w46.b();
            return null;
        }
        this.y = un3Var;
        a();
        return this.y;
    }

    public final boolean e() {
        rj8 rj8Var = this.w;
        if (rj8Var == null) {
            return false;
        }
        while (true) {
            this.w = rj8Var.a();
            rj8 rj8Var2 = this.w;
            if (rj8Var2 == null) {
                return false;
            }
            if (b(rj8Var2)) {
                return true;
            }
            rj8Var = this.w;
        }
    }

    public final boolean f() {
        while (true) {
            int i = this.t;
            if (i < 0) {
                return false;
            }
            AtomicReferenceArray atomicReferenceArray = this.v;
            this.t = i - 1;
            rj8 rj8Var = (rj8) atomicReferenceArray.get(i);
            this.w = rj8Var;
            if (rj8Var != null && (b(rj8Var) || e())) {
                return true;
            }
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.x != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.A) {
            case 1:
                return d().t;
            case 2:
                return d().u;
            default:
                return c();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        qgl.B("no calls to next() since the last call to remove()", this.y != null);
        this.z.remove(this.y.t);
        this.y = null;
    }
}
