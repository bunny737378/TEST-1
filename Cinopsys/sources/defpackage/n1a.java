package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.MultiInstanceInvalidationService;

/* JADX INFO: loaded from: classes2.dex */
public final class n1a extends Binder implements rr6 {
    public final /* synthetic */ MultiInstanceInvalidationService f;

    public n1a(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f = multiInstanceInvalidationService;
        attachInterface(this, rr6.d);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str = rr6.d;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        int i3 = 0;
        pr6 pr6Var = null;
        pr6 pr6Var2 = null;
        if (i == 1) {
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(pr6.b);
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof pr6)) {
                    nr6 nr6Var = new nr6();
                    nr6Var.f = strongBinder;
                    pr6Var = nr6Var;
                } else {
                    pr6Var = (pr6) iInterfaceQueryLocalInterface;
                }
            }
            String string = parcel.readString();
            pr6Var.getClass();
            if (string != null) {
                MultiInstanceInvalidationService multiInstanceInvalidationService = this.f;
                synchronized (multiInstanceInvalidationService.u) {
                    int i4 = multiInstanceInvalidationService.q + 1;
                    multiInstanceInvalidationService.q = i4;
                    if (multiInstanceInvalidationService.u.register(pr6Var, Integer.valueOf(i4))) {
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
                IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface(pr6.b);
                if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof pr6)) {
                    nr6 nr6Var2 = new nr6();
                    nr6Var2.f = strongBinder2;
                    pr6Var2 = nr6Var2;
                } else {
                    pr6Var2 = (pr6) iInterfaceQueryLocalInterface2;
                }
            }
            int i5 = parcel.readInt();
            pr6Var2.getClass();
            MultiInstanceInvalidationService multiInstanceInvalidationService2 = this.f;
            synchronized (multiInstanceInvalidationService2.u) {
                multiInstanceInvalidationService2.u.unregister(pr6Var2);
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
            try {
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
                                    ((pr6) multiInstanceInvalidationService3.u.getBroadcastItem(i3)).c(strArrCreateStringArray);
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
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
