package defpackage;

import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class ifl extends gkk implements qfl {
    @Override // defpackage.qfl
    public final int b() {
        Parcel parcelA = a(g(), 2);
        int i = parcelA.readInt();
        parcelA.recycle();
        return i;
    }

    @Override // defpackage.qfl
    public final vr6 e() {
        Parcel parcelA = a(g(), 1);
        vr6 vr6VarF = uka.f(parcelA.readStrongBinder());
        parcelA.recycle();
        return vr6VarF;
    }
}
