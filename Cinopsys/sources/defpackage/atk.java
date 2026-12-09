package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class atk implements Parcelable.Creator {
    public static final j60 a(Parcel parcel) {
        int iV0 = s06.v0(parcel);
        boolean zE0 = false;
        aw2 aw2Var = null;
        while (parcel.dataPosition() < iV0) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                aw2Var = (aw2) s06.C(parcel, i, aw2.CREATOR);
            } else if (c != 2) {
                s06.q0(parcel, i);
            } else {
                zE0 = s06.e0(parcel, i);
            }
        }
        s06.M(parcel, iV0);
        return new j60(aw2Var, zE0);
    }
}
