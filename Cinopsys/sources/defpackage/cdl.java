package defpackage;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class cdl extends gkk {
    public final vr6 J(uka ukaVar, String str, int i, uka ukaVar2) {
        Parcel parcelG = g();
        luk.b(parcelG, ukaVar);
        parcelG.writeString(str);
        parcelG.writeInt(i);
        luk.b(parcelG, ukaVar2);
        Parcel parcelA = a(parcelG, 2);
        vr6 vr6VarF = uka.f(parcelA.readStrongBinder());
        parcelA.recycle();
        return vr6VarF;
    }

    public final vr6 K(uka ukaVar, String str, int i, uka ukaVar2) {
        Parcel parcelG = g();
        luk.b(parcelG, ukaVar);
        parcelG.writeString(str);
        parcelG.writeInt(i);
        luk.b(parcelG, ukaVar2);
        Parcel parcelA = a(parcelG, 3);
        vr6 vr6VarF = uka.f(parcelA.readStrongBinder());
        parcelA.recycle();
        return vr6VarF;
    }
}
