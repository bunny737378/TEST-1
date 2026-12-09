package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class eel implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ eel(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        String strE = null;
        switch (this.a) {
            case 0:
                int iV0 = s06.v0(parcel);
                String strE2 = null;
                boolean zE0 = false;
                int iG0 = 0;
                int iG1 = 0;
                long jH0 = -1;
                while (parcel.dataPosition() < iV0) {
                    int i = parcel.readInt();
                    char c = (char) i;
                    if (c == 1) {
                        zE0 = s06.e0(parcel, i);
                    } else if (c == 2) {
                        strE2 = s06.E(parcel, i);
                    } else if (c == 3) {
                        iG0 = s06.g0(parcel, i);
                    } else if (c == 4) {
                        iG1 = s06.g0(parcel, i);
                    } else if (c != 5) {
                        s06.q0(parcel, i);
                    } else {
                        jH0 = s06.h0(parcel, i);
                    }
                }
                s06.M(parcel, iV0);
                return new udl(zE0, strE2, iG0, iG1, jH0);
            default:
                int iV1 = s06.v0(parcel);
                boolean zE1 = false;
                boolean zE2 = false;
                IBinder iBinderF0 = null;
                while (parcel.dataPosition() < iV1) {
                    int i2 = parcel.readInt();
                    char c2 = (char) i2;
                    if (c2 == 1) {
                        strE = s06.E(parcel, i2);
                    } else if (c2 == 2) {
                        iBinderF0 = s06.f0(parcel, i2);
                    } else if (c2 == 3) {
                        zE1 = s06.e0(parcel, i2);
                    } else if (c2 != 4) {
                        s06.q0(parcel, i2);
                    } else {
                        zE2 = s06.e0(parcel, i2);
                    }
                }
                s06.M(parcel, iV1);
                return new zel(strE, iBinderF0, zE1, zE2);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new udl[i];
            default:
                return new zel[i];
        }
    }
}
