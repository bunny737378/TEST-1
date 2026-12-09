package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class l9l extends k3 {
    public static final Parcelable.Creator<l9l> CREATOR = new wik((byte) 24);
    public final ArrayList q;

    public l9l(ArrayList arrayList) {
        this.q = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l9l) {
            return this.q.equals(((l9l) obj).q);
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FlagOverrides(");
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        boolean z = true;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            i9l i9lVar = (i9l) obj;
            if (!z) {
                sb.append(", ");
            }
            i9lVar.d(sb);
            z = false;
        }
        sb.append(')');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.n0(parcel, 2, this.q);
        bn1.s0(parcel, iR0);
    }
}
