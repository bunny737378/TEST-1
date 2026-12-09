package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class q02 implements Iterator, zc7 {
    public final /* synthetic */ byte q;
    public int t;
    public Object u;
    public final /* synthetic */ Object v;

    public q02(v02 v02Var, byte b) {
        this.q = b;
        switch (b) {
            case 1:
                this.v = v02Var;
                while (true) {
                    int i = this.t;
                    v02 v02Var2 = (v02) this.v;
                    if (i < v02Var2.w) {
                        int i2 = v02Var2.v[i];
                        if (i2 < 0 || v02Var2.q[i2] == null) {
                            this.t = i + 1;
                        }
                    }
                    break;
                }
                break;
            default:
                this.v = v02Var;
                while (true) {
                    int i3 = this.t;
                    v02 v02Var3 = (v02) this.v;
                    if (i3 < v02Var3.w) {
                        int i4 = v02Var3.v[i3];
                        if (i4 < 0 || v02Var3.q[i4] == null) {
                            this.t = i3 + 1;
                        }
                    }
                    break;
                }
                break;
        }
    }

    public final void a() {
        Object objJ;
        int i = this.t;
        uv5 uv5Var = (uv5) this.v;
        if (i == -2) {
            objJ = uv5Var.a.b();
        } else {
            gt5 gt5Var = uv5Var.b;
            Object obj = this.u;
            obj.getClass();
            objJ = gt5Var.j(obj);
        }
        this.u = objJ;
        this.t = objJ == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.q;
        Object obj = this.v;
        switch (b) {
            case 0:
                return this.t < ((v02) obj).w;
            case 1:
                return this.t < ((v02) obj).w;
            default:
                if (this.t < 0) {
                    a();
                }
                return this.t == 1;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i;
        int i2;
        byte b = this.q;
        Object obj = this.v;
        switch (b) {
            case 0:
                v02 v02Var = (v02) obj;
                if (!hasNext()) {
                    w46.b();
                    return null;
                }
                int i3 = v02Var.v[this.t];
                String str = v02Var.q[i3];
                str.getClass();
                this.u = str;
                Object obj2 = v02Var.t[i3];
                obj2.getClass();
                s02 s02Var = new s02(v02Var, str, obj2);
                this.t++;
                while (true) {
                    int i4 = this.t;
                    if (i4 < v02Var.w && ((i = v02Var.v[i4]) < 0 || v02Var.q[i] == null)) {
                        this.t = i4 + 1;
                    }
                }
                return s02Var;
            case 1:
                v02 v02Var2 = (v02) obj;
                if (!hasNext()) {
                    w46.b();
                    return null;
                }
                String str2 = v02Var2.q[v02Var2.v[this.t]];
                str2.getClass();
                this.u = str2;
                this.t++;
                while (true) {
                    int i5 = this.t;
                    if (i5 < v02Var2.w && ((i2 = v02Var2.v[i5]) < 0 || v02Var2.q[i2] == null)) {
                        this.t = i5 + 1;
                    }
                }
                String str3 = (String) this.u;
                str3.getClass();
                return str3;
            default:
                if (this.t < 0) {
                    a();
                }
                if (this.t == 0) {
                    w46.b();
                    return null;
                }
                Object obj3 = this.u;
                obj3.getClass();
                this.t = -1;
                return obj3;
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
                String str2 = (String) this.u;
                if (str2 == null) {
                    ds.r("next() must be called before remove()");
                    return;
                } else {
                    ((v02) obj).remove(str2);
                    this.u = null;
                    return;
                }
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public q02(uv5 uv5Var) {
        this.q = (byte) 2;
        this.v = uv5Var;
        this.t = -2;
    }
}
