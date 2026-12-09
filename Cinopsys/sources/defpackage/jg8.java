package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class jg8 implements Cloneable {
    public /* synthetic */ boolean q;
    public /* synthetic */ long[] t;
    public /* synthetic */ Object[] u;
    public /* synthetic */ int v;

    public jg8(int i) {
        if (i == 0) {
            this.t = qt.c;
            this.u = qt.d;
            return;
        }
        int i2 = i << 3;
        for (int i3 = 4; i3 < 32; i3++) {
            int i4 = (1 << i3) - 12;
            if (i2 <= i4) {
                i2 = i4;
                break;
            }
        }
        int i5 = i2 / 8;
        this.t = new long[i5];
        this.u = new Object[i5];
    }

    public final void a() {
        int i = this.v;
        Object[] objArr = this.u;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.v = 0;
        this.q = false;
    }

    public final Object b(long j) {
        Object obj;
        int iD = qt.d(this.t, this.v, j);
        if (iD < 0 || (obj = this.u[iD]) == wpa.D0) {
            return null;
        }
        return obj;
    }

    public final long c(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.v)) {
            p7b.n0("Expected index to be within 0..size()-1, but was " + i);
            throw null;
        }
        if (this.q) {
            long[] jArr = this.t;
            Object[] objArr = this.u;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != wpa.D0) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.q = false;
            this.v = i3;
        }
        return this.t[i];
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        objClone.getClass();
        jg8 jg8Var = (jg8) objClone;
        jg8Var.t = (long[]) this.t.clone();
        jg8Var.u = (Object[]) this.u.clone();
        return jg8Var;
    }

    public final void d(long j, Object obj) {
        Object obj2 = wpa.D0;
        int iD = qt.d(this.t, this.v, j);
        if (iD >= 0) {
            this.u[iD] = obj;
            return;
        }
        int i = ~iD;
        int i2 = this.v;
        if (i < i2) {
            Object[] objArr = this.u;
            if (objArr[i] == obj2) {
                this.t[i] = j;
                objArr[i] = obj;
                return;
            }
        }
        if (this.q) {
            long[] jArr = this.t;
            if (i2 >= jArr.length) {
                Object[] objArr2 = this.u;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    Object obj3 = objArr2[i4];
                    if (obj3 != obj2) {
                        if (i4 != i3) {
                            jArr[i3] = jArr[i4];
                            objArr2[i3] = obj3;
                            objArr2[i4] = null;
                        }
                        i3++;
                    }
                }
                this.q = false;
                this.v = i3;
                i = ~qt.d(this.t, i3, j);
            }
        }
        int i5 = this.v;
        if (i5 >= this.t.length) {
            int i6 = (i5 + 1) << 3;
            for (int i7 = 4; i7 < 32; i7++) {
                int i8 = (1 << i7) - 12;
                if (i6 <= i8) {
                    i6 = i8;
                    break;
                }
            }
            int i9 = i6 / 8;
            this.t = Arrays.copyOf(this.t, i9);
            this.u = Arrays.copyOf(this.u, i9);
        }
        int i10 = this.v;
        if (i10 - i != 0) {
            long[] jArr2 = this.t;
            int i11 = i + 1;
            ze0.B0(jArr2, jArr2, i11, i, i10);
            Object[] objArr3 = this.u;
            ze0.z0(i11, i, this.v, objArr3, objArr3);
        }
        this.t[i] = j;
        this.u[i] = obj;
        this.v++;
    }

    public final void e(long j) {
        int iD = qt.d(this.t, this.v, j);
        if (iD >= 0) {
            Object[] objArr = this.u;
            Object obj = objArr[iD];
            Object obj2 = wpa.D0;
            if (obj != obj2) {
                objArr[iD] = obj2;
                this.q = true;
            }
        }
    }

    public final int f() {
        if (this.q) {
            int i = this.v;
            long[] jArr = this.t;
            Object[] objArr = this.u;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != wpa.D0) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.q = false;
            this.v = i2;
        }
        return this.v;
    }

    public final Object g(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.v)) {
            p7b.n0("Expected index to be within 0..size()-1, but was " + i);
            throw null;
        }
        if (this.q) {
            long[] jArr = this.t;
            Object[] objArr = this.u;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != wpa.D0) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.q = false;
            this.v = i3;
        }
        return this.u[i];
    }

    public final String toString() {
        if (f() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.v * 28);
        sb.append('{');
        int i = this.v;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(c(i2));
            sb.append('=');
            Object objG = g(i2);
            if (objG != sb) {
                sb.append(objG);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public /* synthetic */ jg8() {
        this(10);
    }
}
