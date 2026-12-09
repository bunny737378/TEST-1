package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes2.dex */
public final class scd extends k3 {
    public static final Parcelable.Creator<scd> CREATOR = new wik((byte) 14);
    public final ArrayList q;
    public final boolean t;

    public scd(ArrayList arrayList, boolean z) {
        int i = 0;
        if (z) {
            boolean z2 = true;
            if (arrayList != null && !arrayList.isEmpty()) {
                z2 = false;
            }
            ual.r("retrieveAll was set to true but other constraint(s) was also provided: keys", z2);
        }
        this.t = z;
        this.q = new ArrayList();
        if (arrayList != null) {
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                String str = (String) obj;
                ual.n(str, "Element in keys cannot be null or empty");
                this.q.add(str);
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.l0(parcel, 1, Collections.unmodifiableList(this.q));
        bn1.q0(parcel, 2, 4);
        parcel.writeInt(this.t ? 1 : 0);
        bn1.s0(parcel, iR0);
    }
}
