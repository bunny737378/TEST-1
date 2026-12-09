package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import androidx.room3.MultiInstanceInvalidationService;

/* JADX INFO: loaded from: classes2.dex */
public final class m1a extends Binder implements qr6 {
    public final /* synthetic */ MultiInstanceInvalidationService f;

    public m1a(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f = multiInstanceInvalidationService;
        attachInterface(this, qr6.c);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str = qr6.c;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        if (i == 16777215) {
            parcel2.writeNoException();
            parcel2.writeInt(1);
            return true;
        }
        int i3 = 0;
        or6 or6Var = null;
        or6 or6Var2 = null;
        if (i == 1) {
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(or6.a);
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof or6)) {
                    mr6 mr6Var = new mr6();
                    mr6Var.f = strongBinder;
                    or6Var = mr6Var;
                } else {
                    or6Var = (or6) iInterfaceQueryLocalInterface;
                }
            }
            String string = parcel.readString();
            or6Var.getClass();
            if (string != null) {
                MultiInstanceInvalidationService multiInstanceInvalidationService = this.f;
                synchronized (multiInstanceInvalidationService.u) {
                    int i4 = multiInstanceInvalidationService.q + 1;
                    multiInstanceInvalidationService.q = i4;
                    if (multiInstanceInvalidationService.u.register(or6Var, Integer.valueOf(i4))) {
                        multiInstanceInvalidationService.t.put(Integer.valueOf(i4), string);
                        i3 = i4;
                    } else {
                        multiInstanceInvalidationService.q--;
                    }
                }
            }
            parcel2.writeNoException();
            parcel2.writeInt(i3);
            return true;
        }
        if (i == 2) {
            IBinder strongBinder2 = parcel.readStrongBinder();
            if (strongBinder2 != null) {
                IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface(or6.a);
                if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof or6)) {
                    mr6 mr6Var2 = new mr6();
                    mr6Var2.f = strongBinder2;
                    or6Var2 = mr6Var2;
                } else {
                    or6Var2 = (or6) iInterfaceQueryLocalInterface2;
                }
            }
            int i5 = parcel.readInt();
            or6Var2.getClass();
            MultiInstanceInvalidationService multiInstanceInvalidationService2 = this.f;
            synchronized (multiInstanceInvalidationService2.u) {
                multiInstanceInvalidationService2.u.unregister(or6Var2);
            }
            parcel2.writeNoException();
            return true;
        }
        if (i != 3) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        int i6 = parcel.readInt();
        String[] strArrCreateStringArray = parcel.createStringArray();
        strArrCreateStringArray.getClass();
        MultiInstanceInvalidationService multiInstanceInvalidationService3 = this.f;
        synchronized (multiInstanceInvalidationService3.u) {
            String str2 = (String) multiInstanceInvalidationService3.t.get(Integer.valueOf(i6));
            if (str2 == null) {
                Log.w("ROOM", "Remote invalidation client ID not registered");
            } else {
                int iBeginBroadcast = multiInstanceInvalidationService3.u.beginBroadcast();
                while (i3 < iBeginBroadcast) {
                    try {
                        Object broadcastCookie = multiInstanceInvalidationService3.u.getBroadcastCookie(i3);
                        broadcastCookie.getClass();
                        Integer num = (Integer) broadcastCookie;
                        int iIntValue = num.intValue();
                        String str3 = (String) multiInstanceInvalidationService3.t.get(num);
                        if (i6 != iIntValue && str2.equals(str3)) {
                            try {
                                ((or6) multiInstanceInvalidationService3.u.getBroadcastItem(i3)).c(strArrCreateStringArray);
                            } catch (RemoteException e) {
                                Log.w("ROOM", "Error invoking a remote callback", e);
                            }
                        }
                        i3++;
                    } catch (Throwable th) {
                        multiInstanceInvalidationService3.u.finishBroadcast();
                        throw th;
                    }
                }
                multiInstanceInvalidationService3.u.finishBroadcast();
            }
        }
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
