package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class ucd extends k3 {
    public static final Parcelable.Creator<ucd> CREATOR = new wik((byte) 15);
    public final Bundle q;
    public final ArrayList t;
    public final HashMap u;

    public ucd(Bundle bundle, ArrayList arrayList) {
        this.q = bundle;
        this.t = arrayList;
        HashMap map = new HashMap();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            tcd tcdVar = (tcd) obj;
            map.put(tcdVar.t, tcdVar);
        }
        this.u = map;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.e0(parcel, 1, this.q);
        bn1.n0(parcel, 2, this.t);
        bn1.s0(parcel, iR0);
    }
}
