package defpackage;

import java.io.Serializable;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class ws4 extends j2 implements vs4, RandomAccess, Serializable {
    public final Enum[] q;

    public ws4(Enum[] enumArr) {
        enumArr.getClass();
        this.q = enumArr;
    }

    @Override // defpackage.k0
    public final int b() {
        return this.q.length;
    }

    @Override // defpackage.k0, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r3 = (Enum) obj;
        return ((Enum) ze0.R0(r3.ordinal(), this.q)) == r3;
    }

    @Override // java.util.List
    public final Object get(int i) {
        Enum[] enumArr = this.q;
        int length = enumArr.length;
        if (i >= 0 && i < length) {
            return enumArr[i];
        }
        ds.l(bjb.i(i, length, "index: ", ", size: "));
        return null;
    }

    @Override // defpackage.j2, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r3 = (Enum) obj;
        int iOrdinal = r3.ordinal();
        if (((Enum) ze0.R0(iOrdinal, this.q)) == r3) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // defpackage.j2, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r3 = (Enum) obj;
        int iOrdinal = r3.ordinal();
        if (((Enum) ze0.R0(iOrdinal, this.q)) == r3) {
            return iOrdinal;
        }
        return -1;
    }
}
