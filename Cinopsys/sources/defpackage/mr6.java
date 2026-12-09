package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public final class mr6 implements or6 {
    public IBinder f;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f;
    }

    @Override // defpackage.or6
    public final void c(String[] strArr) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(or6.a);
            parcelObtain.writeStringArray(strArr);
            if (!this.f.transact(1, parcelObtain, null, 1)) {
                throw new RemoteException("Method onInvalidation is unimplemented.");
            }
            parcelObtain.recycle();
        } catch (Throwable th) {
            parcelObtain.recycle();
            throw th;
        }
    }
}
