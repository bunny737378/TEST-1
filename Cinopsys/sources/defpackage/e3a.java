package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class e3a {
    public long[] a;
    public int b;

    public e3a(int i) {
        this.a = i == 0 ? ig8.a : new long[i];
    }

    public final void a(long j) {
        d(this.b + 1);
        long[] jArr = this.a;
        int i = this.b;
        jArr[i] = j;
        this.b = i + 1;
    }

    public final void b(int i, e3a e3aVar) {
        int i2;
        e3aVar.getClass();
        if (i < 0 || i > (i2 = this.b)) {
            p7b.p0("");
            throw null;
        }
        int i3 = e3aVar.b;
        if (i3 == 0) {
            return;
        }
        d(i2 + i3);
        long[] jArr = this.a;
        int i4 = this.b;
        if (i != i4) {
            ze0.B0(jArr, jArr, e3aVar.b + i, i, i4);
        }
        ze0.B0(e3aVar.a, jArr, i, 0, e3aVar.b);
        this.b += e3aVar.b;
    }

    public final void c(int i, long[] jArr) {
        int i2;
        if (i < 0 || i > (i2 = this.b)) {
            p7b.p0("");
            throw null;
        }
        if (jArr.length == 0) {
            return;
        }
        d(i2 + jArr.length);
        long[] jArr2 = this.a;
        int i3 = this.b;
        if (i != i3) {
            ze0.B0(jArr2, jArr2, jArr.length + i, i, i3);
        }
        ze0.B0(jArr, jArr2, i, 0, jArr.length);
        this.b += jArr.length;
    }

    public final void d(int i) {
        long[] jArr = this.a;
        if (jArr.length < i) {
            this.a = Arrays.copyOf(jArr, Math.max(i, (jArr.length * 3) / 2));
        }
    }

    public final long e(int i) {
        if (i >= 0 && i < this.b) {
            return this.a[i];
        }
        p7b.p0("Index must be between 0 and size");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e3a) {
            e3a e3aVar = (e3a) obj;
            int i = e3aVar.b;
            int i2 = this.b;
            if (i == i2) {
                long[] jArr = this.a;
                long[] jArr2 = e3aVar.a;
                u47 u47VarB0 = zsk.b0(0, i2);
                int i3 = u47VarB0.q;
                int i4 = u47VarB0.t;
                if (i3 > i4) {
                    return true;
                }
                while (jArr[i3] == jArr2[i3]) {
                    if (i3 == i4) {
                        return true;
                    }
                    i3++;
                }
                return false;
            }
        }
        return false;
    }

    public final void f(int i, int i2) {
        int i3;
        if (i < 0 || i > (i3 = this.b) || i2 < 0 || i2 > i3) {
            p7b.p0("Index must be between 0 and size");
            throw null;
        }
        if (i2 < i) {
            p7b.n0("The end index must be < start index");
            throw null;
        }
        if (i2 != i) {
            if (i2 < i3) {
                long[] jArr = this.a;
                ze0.B0(jArr, jArr, i, i2, i3);
            }
            this.b -= i2 - i;
        }
    }

    public final void g(int i, long j) {
        if (i < 0 || i >= this.b) {
            p7b.p0("Index must be between 0 and size");
            throw null;
        }
        long[] jArr = this.a;
        long j2 = jArr[i];
        jArr[i] = j;
    }

    public final int hashCode() {
        long[] jArr = this.a;
        int i = this.b;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode += Long.hashCode(jArr[i2]) * 31;
        }
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        long[] jArr = this.a;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            long j = jArr[i2];
            if (i2 != 0) {
                sb.append((CharSequence) ", ");
            }
            if (i2 == -1) {
                sb.append((CharSequence) "...");
                break;
            }
            sb.append(j);
        }
        sb.append((CharSequence) "]");
        return sb.toString();
    }

    public /* synthetic */ e3a() {
        this(16);
    }
}
