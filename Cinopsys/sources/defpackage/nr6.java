package defpackage;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class nr6 implements pr6 {
    public IBinder f;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f;
    }

    @Override // defpackage.pr6
    public final void c(String[] strArr) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(pr6.b);
            parcelObtain.writeStringArray(strArr);
            this.f.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
