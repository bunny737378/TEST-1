package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class j2g implements Cloneable {
    public /* synthetic */ int[] q;
    public /* synthetic */ Object[] t;
    public /* synthetic */ int u;

    public j2g(int i) {
        int i2;
        int i3 = 4;
        while (true) {
            i2 = 40;
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (40 <= i4) {
                i2 = i4;
                break;
            }
            i3++;
        }
        int i5 = i2 / 4;
        this.q = new int[i5];
        this.t = new Object[i5];
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final j2g clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        objClone.getClass();
        j2g j2gVar = (j2g) objClone;
        j2gVar.q = (int[]) this.q.clone();
        j2gVar.t = (Object[]) this.t.clone();
        return j2gVar;
    }

    public final int b(int i) {
        if (i >= this.u || i < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return this.q[i];
    }

    public final void c(int i, Object obj) {
        int iC = qt.c(this.u, i, this.q);
        if (iC >= 0) {
            this.t[iC] = obj;
            return;
        }
        int i2 = ~iC;
        int i3 = this.u;
        if (i2 < i3) {
            Object[] objArr = this.t;
            if (objArr[i2] == k2g.a) {
                this.q[i2] = i;
                objArr[i2] = obj;
                return;
            }
        }
        if (i3 >= this.q.length) {
            int i4 = (i3 + 1) << 2;
            for (int i5 = 4; i5 < 32; i5++) {
                int i6 = (1 << i5) - 12;
                if (i4 <= i6) {
                    i4 = i6;
                    break;
                }
            }
            int i7 = i4 / 4;
            this.q = Arrays.copyOf(this.q, i7);
            this.t = Arrays.copyOf(this.t, i7);
        }
        int i8 = this.u;
        if (i8 - i2 != 0) {
            int[] iArr = this.q;
            int i9 = i2 + 1;
            ze0.y0(i9, i2, i8, iArr, iArr);
            Object[] objArr2 = this.t;
            ze0.z0(i9, i2, this.u, objArr2, objArr2);
        }
        this.q[i2] = i;
        this.t[i2] = obj;
        this.u++;
    }

    public final Object d(int i) {
        if (i >= this.u || i < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return this.t[i];
    }

    public final String toString() {
        int i = this.u;
        if (i <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i * 28);
        sb.append('{');
        int i2 = this.u;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            sb.append(b(i3));
            sb.append('=');
            Object objD = d(i3);
            if (objD != this) {
                sb.append(objD);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
