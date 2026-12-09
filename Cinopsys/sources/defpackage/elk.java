package defpackage;

import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class elk extends gkk implements nmk {
    public final boolean J(zel zelVar, uka ukaVar) {
        Parcel parcelG = g();
        int i = luk.a;
        parcelG.writeInt(1);
        zelVar.writeToParcel(parcelG, 0);
        luk.b(parcelG, ukaVar);
        Parcel parcelA = a(parcelG, 5);
        boolean z = parcelA.readInt() != 0;
        parcelA.recycle();
        return z;
    }

    public final udl K(qcl qclVar) {
        Parcel parcelG = g();
        int i = luk.a;
        parcelG.writeInt(1);
        qclVar.writeToParcel(parcelG, 0);
        Parcel parcelA = a(parcelG, 6);
        udl udlVar = (udl) luk.a(parcelA, udl.CREATOR);
        parcelA.recycle();
        return udlVar;
    }

    public final boolean L() {
        Parcel parcelA = a(g(), 7);
        int i = luk.a;
        boolean z = parcelA.readInt() != 0;
        parcelA.recycle();
        return z;
    }

    public final udl M(qcl qclVar) {
        Parcel parcelG = g();
        int i = luk.a;
        parcelG.writeInt(1);
        qclVar.writeToParcel(parcelG, 0);
        Parcel parcelA = a(parcelG, 8);
        udl udlVar = (udl) luk.a(parcelA, udl.CREATOR);
        parcelA.recycle();
        return udlVar;
    }
}
