package defpackage;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class ncl extends gkk {
    public ncl(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader", (byte) 0);
    }

    public final vr6 J(uka ukaVar, String str, int i) {
        Parcel parcelG = g();
        luk.b(parcelG, ukaVar);
        parcelG.writeString(str);
        parcelG.writeInt(i);
        Parcel parcelA = a(parcelG, 2);
        vr6 vr6VarF = uka.f(parcelA.readStrongBinder());
        parcelA.recycle();
        return vr6VarF;
    }

    public final int K(uka ukaVar, String str, boolean z) {
        Parcel parcelG = g();
        luk.b(parcelG, ukaVar);
        parcelG.writeString(str);
        parcelG.writeInt(z ? 1 : 0);
        Parcel parcelA = a(parcelG, 3);
        int i = parcelA.readInt();
        parcelA.recycle();
        return i;
    }

    public final vr6 L(uka ukaVar, String str, int i) {
        Parcel parcelG = g();
        luk.b(parcelG, ukaVar);
        parcelG.writeString(str);
        parcelG.writeInt(i);
        Parcel parcelA = a(parcelG, 4);
        vr6 vr6VarF = uka.f(parcelA.readStrongBinder());
        parcelA.recycle();
        return vr6VarF;
    }

    public final int M(uka ukaVar, String str, boolean z) {
        Parcel parcelG = g();
        luk.b(parcelG, ukaVar);
        parcelG.writeString(str);
        parcelG.writeInt(z ? 1 : 0);
        Parcel parcelA = a(parcelG, 5);
        int i = parcelA.readInt();
        parcelA.recycle();
        return i;
    }

    public final int N() {
        Parcel parcelA = a(g(), 6);
        int i = parcelA.readInt();
        parcelA.recycle();
        return i;
    }

    public final vr6 O(uka ukaVar, String str, boolean z, long j) {
        Parcel parcelG = g();
        luk.b(parcelG, ukaVar);
        parcelG.writeString(str);
        parcelG.writeInt(z ? 1 : 0);
        parcelG.writeLong(j);
        Parcel parcelA = a(parcelG, 7);
        vr6 vr6VarF = uka.f(parcelA.readStrongBinder());
        parcelA.recycle();
        return vr6VarF;
    }

    public final vr6 P(uka ukaVar, String str, int i, uka ukaVar2) {
        Parcel parcelG = g();
        luk.b(parcelG, ukaVar);
        parcelG.writeString(str);
        parcelG.writeInt(i);
        luk.b(parcelG, ukaVar2);
        Parcel parcelA = a(parcelG, 8);
        vr6 vr6VarF = uka.f(parcelA.readStrongBinder());
        parcelA.recycle();
        return vr6VarF;
    }
}
