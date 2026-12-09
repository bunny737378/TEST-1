package defpackage;

import android.accounts.Account;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public abstract class u5 extends etk implements gr6 {
    public static gr6 f(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
        return iInterfaceQueryLocalInterface instanceof gr6 ? (gr6) iInterfaceQueryLocalInterface : new tel(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 0);
    }

    public static Account g(gr6 gr6Var) {
        if (gr6Var == null) {
            return null;
        }
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            tel telVar = (tel) gr6Var;
            Parcel parcelA = telVar.a(telVar.g(), 2);
            Account account = (Account) luk.a(parcelA, Account.CREATOR);
            parcelA.recycle();
            return account;
        } catch (RemoteException unused) {
            Log.w("AccountAccessor", "Remote account accessor probably died");
            return null;
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }
}
