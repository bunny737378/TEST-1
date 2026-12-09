package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class wi8 extends yi8 implements Iterator, zc7 {
    public final /* synthetic */ byte w;

    public wi8(zi8 zi8Var, byte b) {
        this.w = b;
        zi8Var.getClass();
        this.v = zi8Var;
        this.t = -1;
        this.u = zi8Var.z;
        c();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.w) {
            case 0:
                b();
                int i = this.q;
                zi8 zi8Var = (zi8) this.v;
                if (i >= zi8Var.x) {
                    w46.b();
                    return null;
                }
                this.q = i + 1;
                this.t = i;
                xi8 xi8Var = new xi8(zi8Var, i);
                c();
                return xi8Var;
            case 1:
                b();
                int i2 = this.q;
                zi8 zi8Var2 = (zi8) this.v;
                if (i2 >= zi8Var2.x) {
                    w46.b();
                    return null;
                }
                this.q = i2 + 1;
                this.t = i2;
                Object obj = zi8Var2.q[i2];
                c();
                return obj;
            default:
                b();
                int i3 = this.q;
                zi8 zi8Var3 = (zi8) this.v;
                if (i3 >= zi8Var3.x) {
                    w46.b();
                    return null;
                }
                this.q = i3 + 1;
                this.t = i3;
                Object[] objArr = zi8Var3.t;
                objArr.getClass();
                Object obj2 = objArr[this.t];
                c();
                return obj2;
        }
    }
}
