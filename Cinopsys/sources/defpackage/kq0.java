package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class kq0 extends o15 {
    public final byte[] a;
    public final ArrayList b;

    public kq0(byte[] bArr, ArrayList arrayList) {
        this.a = bArr;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o15)) {
            return false;
        }
        o15 o15Var = (o15) obj;
        boolean z = o15Var instanceof kq0;
        if (!Arrays.equals(this.a, ((kq0) o15Var).a)) {
            return false;
        }
        ArrayList arrayList = this.b;
        kq0 kq0Var = (kq0) o15Var;
        if (arrayList == null) {
            return kq0Var.b == null;
        }
        return arrayList.equals(kq0Var.b);
    }

    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.a) ^ 1000003) * 1000003;
        ArrayList arrayList = this.b;
        return iHashCode ^ (arrayList == null ? 0 : arrayList.hashCode());
    }

    public final String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.a) + ", encryptedBlob=" + this.b + "}";
    }
}
