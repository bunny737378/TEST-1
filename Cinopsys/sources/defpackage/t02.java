package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class t02 implements Iterator, zc7 {
    public final /* synthetic */ byte q;
    public int t;
    public Object u;
    public final /* synthetic */ Object v;

    public t02(v02 v02Var) {
        this.q = (byte) 0;
        this.v = v02Var;
        while (true) {
            int i = this.t;
            v02 v02Var2 = (v02) this.v;
            if (i >= v02Var2.w) {
                return;
            }
            int i2 = v02Var2.v[i];
            if (i2 >= 0 && v02Var2.q[i2] != null) {
                return;
            } else {
                this.t = i + 1;
            }
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.q;
        Object obj = this.v;
        switch (b) {
            case 0:
                return this.t < ((v02) obj).w;
            case 1:
                return ((c9e) this.u).hasNext();
            case 2:
                return ((c9e) this.u).hasNext();
            default:
                rdg rdgVar = (rdg) obj;
                Iterator it = (Iterator) this.u;
                while (this.t < rdgVar.b && it.hasNext()) {
                    it.next();
                    this.t++;
                }
                return this.t < rdgVar.c && it.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i;
        byte b = this.q;
        Object obj = null;
        Object obj2 = this.v;
        switch (b) {
            case 0:
                v02 v02Var = (v02) obj2;
                if (hasNext()) {
                    int i2 = v02Var.v[this.t];
                    String str = v02Var.q[i2];
                    str.getClass();
                    this.u = str;
                    obj = v02Var.t[i2];
                    obj.getClass();
                    this.t++;
                    while (true) {
                        int i3 = this.t;
                        if (i3 < v02Var.w && ((i = v02Var.v[i3]) < 0 || v02Var.q[i] == null)) {
                            this.t = i3 + 1;
                        }
                    }
                } else {
                    w46.b();
                }
                return obj;
            case 1:
                return ((c9e) this.u).next();
            case 2:
                return ((c9e) this.u).next();
            default:
                rdg rdgVar = (rdg) obj2;
                Iterator it = (Iterator) this.u;
                while (this.t < rdgVar.b && it.hasNext()) {
                    it.next();
                    this.t++;
                }
                int i4 = this.t;
                if (i4 < rdgVar.c) {
                    this.t = i4 + 1;
                    return it.next();
                }
                w46.b();
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        byte b = this.q;
        Object obj = this.v;
        switch (b) {
            case 0:
                String str = (String) this.u;
                if (str == null) {
                    ds.r("next() must be called before remove()");
                    return;
                } else {
                    ((v02) obj).remove(str);
                    this.u = null;
                    return;
                }
            case 1:
                int i = this.t;
                if (i != -1) {
                    ((s3a) obj).t.i(i);
                    this.t = -1;
                    return;
                }
                return;
            case 2:
                int i2 = this.t;
                if (i2 != -1) {
                    ((b4a) obj).t.m(i2);
                    this.t = -1;
                    return;
                }
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public t02(rdg rdgVar) {
        this.q = (byte) 3;
        this.v = rdgVar;
        this.u = rdgVar.a.iterator();
    }

    public t02(b4a b4aVar) {
        this.q = (byte) 2;
        this.v = b4aVar;
        this.t = -1;
        this.u = e9e.v(new a4a(b4aVar, this, null));
    }

    public t02(s3a s3aVar) {
        this.q = (byte) 1;
        this.v = s3aVar;
        this.t = -1;
        this.u = e9e.v(new r3a(s3aVar, this, null));
    }
}
