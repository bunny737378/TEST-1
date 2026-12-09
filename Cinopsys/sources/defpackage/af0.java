package defpackage;

import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public final class af0 extends j2 implements RandomAccess {
    public final /* synthetic */ int[] q;

    public af0(int[] iArr) {
        this.q = iArr;
    }

    @Override // defpackage.k0
    public final int b() {
        return this.q.length;
    }

    @Override // defpackage.k0, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Integer)) {
            return false;
        }
        return ze0.u0(this.q, ((Number) obj).intValue());
    }

    @Override // java.util.List
    public final Object get(int i) {
        return Integer.valueOf(this.q[i]);
    }

    @Override // defpackage.j2, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        return ze0.S0(this.q, ((Number) obj).intValue());
    }

    @Override // defpackage.k0, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.q.length == 0;
    }

    @Override // defpackage.j2, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Number) obj).intValue();
        int[] iArr = this.q;
        iArr.getClass();
        int length = iArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (iIntValue == iArr[length]) {
                    return length;
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return -1;
    }
}
