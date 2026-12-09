package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class tt1 extends yt1 {
    public final byte[] v;

    public tt1(byte[] bArr) {
        this.q = 0;
        bArr.getClass();
        this.v = bArr;
    }

    @Override // defpackage.yt1
    public byte b(int i) {
        return this.v[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof yt1) || size() != ((yt1) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof tt1)) {
            return obj.equals(this);
        }
        tt1 tt1Var = (tt1) obj;
        int i = this.q;
        int i2 = tt1Var.q;
        if (i != 0 && i2 != 0 && i != i2) {
            return false;
        }
        int size = size();
        if (size > tt1Var.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > tt1Var.size()) {
            StringBuilder sbT = lra.t(size, "Ran off end of other: 0, ", ", ");
            sbT.append(tt1Var.size());
            throw new IllegalArgumentException(sbT.toString());
        }
        byte[] bArr = tt1Var.v;
        int i3 = i() + size;
        int i4 = i();
        int i5 = tt1Var.i();
        while (i4 < i3) {
            if (this.v[i4] != bArr[i5]) {
                return false;
            }
            i4++;
            i5++;
        }
        return true;
    }

    @Override // defpackage.yt1
    public void f(int i, byte[] bArr) {
        System.arraycopy(this.v, 0, bArr, 0, i);
    }

    public int i() {
        return 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new mt1(this);
    }

    public byte k(int i) {
        return this.v[i];
    }

    @Override // defpackage.yt1
    public int size() {
        return this.v.length;
    }
}
