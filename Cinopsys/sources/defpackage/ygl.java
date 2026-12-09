package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class ygl extends rn3 {
    public Object[] b = new Object[8];
    public int c = 0;

    public final void M0(rkk rkkVar, Object obj) {
        int iO0;
        if (!rkkVar.c && (iO0 = O0(rkkVar)) != -1) {
            this.b[(iO0 << 1) + 1] = obj;
            return;
        }
        int i = this.c + 1;
        Object[] objArrCopyOf = this.b;
        int length = objArrCopyOf.length;
        if ((i << 1) > length) {
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, length << 1);
            this.b = objArrCopyOf;
        }
        int i2 = this.c;
        int i3 = i2 << 1;
        objArrCopyOf[i3] = rkkVar;
        objArrCopyOf[i3 + 1] = obj;
        this.c = i2 + 1;
    }

    public final void N0(rkk rkkVar) {
        int i;
        int iO0 = O0(rkkVar);
        if (iO0 >= 0) {
            int i2 = iO0 << 1;
            int i3 = i2 + 2;
            while (true) {
                i = this.c;
                if (i3 >= (i << 1)) {
                    break;
                }
                Object obj = this.b[i3];
                if (!obj.equals(rkkVar)) {
                    Object[] objArr = this.b;
                    objArr[i2] = obj;
                    objArr[i2 + 1] = objArr[i3 + 1];
                    i2 += 2;
                }
                i3 += 2;
            }
            this.c = i - ((i3 - i2) >> 1);
            while (i2 < i3) {
                this.b[i2] = null;
                i2++;
            }
        }
    }

    public final int O0(rkk rkkVar) {
        for (int i = 0; i < this.c; i++) {
            if (this.b[i << 1].equals(rkkVar)) {
                return i;
            }
        }
        return -1;
    }

    @Override // defpackage.rn3
    public final int j0() {
        return this.c;
    }

    @Override // defpackage.rn3
    public final rkk l0(int i) {
        if (i < this.c) {
            return (rkk) this.b[i << 1];
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // defpackage.rn3
    public final Object n0(int i) {
        if (i < this.c) {
            return this.b[(i << 1) + 1];
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // defpackage.rn3
    public final Object p0(rkk rkkVar) {
        int iO0 = O0(rkkVar);
        if (iO0 == -1) {
            return null;
        }
        return rkkVar.b.cast(this.b[(iO0 << 1) + 1]);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Metadata{");
        for (int i = 0; i < this.c; i++) {
            sb.append(" '");
            sb.append(l0(i));
            sb.append("': ");
            sb.append(n0(i));
        }
        sb.append(" }");
        return sb.toString();
    }
}
