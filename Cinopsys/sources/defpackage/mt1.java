package defpackage;

import java.lang.reflect.Array;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class mt1 implements Iterator {
    public final /* synthetic */ byte q;
    public int t;
    public int u;
    public final /* synthetic */ Iterable v;

    public mt1(uki ukiVar) {
        this.q = (byte) 3;
        this.v = ukiVar;
        this.t = Array.getLength(ukiVar.q);
        this.u = 0;
    }

    public final byte a() {
        byte b = this.q;
        Iterable iterable = this.v;
        switch (b) {
            case 1:
                int i = this.t;
                if (i < this.u) {
                    this.t = i + 1;
                    return ((rt1) iterable).f(i);
                }
                w46.b();
                return (byte) 0;
            default:
                int i2 = this.t;
                if (i2 < this.u) {
                    this.t = i2 + 1;
                    return ((st1) iterable).i(i2);
                }
                w46.b();
                return (byte) 0;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.q) {
            case 0:
                return this.t < this.u;
            case 1:
                return this.t < this.u;
            case 2:
                return this.t < this.u;
            case 3:
                return this.u < this.t;
            case 4:
                return this.t < this.u;
            default:
                return this.t < this.u;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.q;
        Iterable iterable = this.v;
        switch (b) {
            case 0:
                int i = this.t;
                if (i < this.u) {
                    this.t = i + 1;
                    return Byte.valueOf(((tt1) iterable).k(i));
                }
                w46.b();
                return null;
            case 1:
                return Byte.valueOf(a());
            case 2:
                return Byte.valueOf(a());
            case 3:
                if (!hasNext()) {
                    w46.b();
                    return null;
                }
                Object obj = ((uki) iterable).q;
                int i2 = this.u;
                this.u = i2 + 1;
                return Array.get(obj, i2);
            case 4:
                int i3 = this.t;
                if (i3 < this.u) {
                    this.t = i3 + 1;
                    return Byte.valueOf(((onk) iterable).b(i3));
                }
                w46.b();
                return null;
            default:
                int i4 = this.t;
                if (i4 < this.u) {
                    this.t = i4 + 1;
                    return Byte.valueOf(((rzk) iterable).b(i4));
                }
                w46.b();
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.q) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public mt1(rzk rzkVar) {
        this.q = (byte) 5;
        this.v = rzkVar;
        this.t = 0;
        this.u = rzkVar.e();
    }

    public mt1(rt1 rt1Var) {
        this.q = (byte) 1;
        this.v = rt1Var;
        this.t = 0;
        this.u = rt1Var.size();
    }

    public mt1(st1 st1Var) {
        this.q = (byte) 2;
        this.v = st1Var;
        this.t = 0;
        this.u = st1Var.size();
    }

    public mt1(tt1 tt1Var) {
        this.q = (byte) 0;
        this.v = tt1Var;
        this.t = 0;
        this.u = tt1Var.size();
    }

    public mt1(onk onkVar) {
        this.q = (byte) 4;
        this.v = onkVar;
        this.t = 0;
        this.u = onkVar.d();
    }
}
