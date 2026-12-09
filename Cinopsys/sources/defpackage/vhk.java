package defpackage;

import android.app.PendingIntent;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class vhk extends Binder implements IInterface {
    public final /* synthetic */ byte f;

    public vhk(String str, byte b) {
        this.f = b;
        switch (b) {
            case 2:
                attachInterface(this, str);
                break;
            case 5:
                attachInterface(this, str);
                break;
            default:
                attachInterface(this, str);
                break;
        }
    }

    public static void J(Parcel parcel) {
        int i = ssk.a;
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(bjb.C(iDataAvail, "Parcel data not fully consumed, unread size: "));
        }
    }

    public static void K(Parcel parcel) {
        int i = kuk.a;
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(bjb.C(iDataAvail, "Parcel data not fully consumed, unread size: "));
        }
    }

    public abstract boolean H(int i, Parcel parcel, Parcel parcel2);

    public abstract boolean I(Parcel parcel, int i);

    public abstract boolean L(int i, Parcel parcel, Parcel parcel2);

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        byte b = this.f;
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        boolean zOnTransact = false;
        boolean zOnTransact2 = false;
        switch (this.f) {
            case 0:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                jik jikVar = (jik) this;
                switch (i) {
                    case 3:
                        cik.b(parcel);
                        break;
                    case 4:
                        cik.b(parcel);
                        break;
                    case 5:
                    default:
                        return false;
                    case 6:
                        cik.b(parcel);
                        break;
                    case 7:
                        cik.b(parcel);
                        break;
                    case 8:
                        vik vikVar = (vik) cik.a(parcel, vik.CREATOR);
                        cik.b(parcel);
                        jikVar.h.post(new zwk(jikVar, vikVar, zOnTransact, (byte) 10));
                        break;
                    case 9:
                        cik.b(parcel);
                        break;
                }
                parcel2.writeNoException();
                return true;
            case 1:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return L(i, parcel, parcel2);
            case 2:
                if (i > 16777215) {
                    zOnTransact = super.onTransact(i, parcel, parcel2, i2);
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                if (zOnTransact) {
                    return true;
                }
                return H(i, parcel, parcel2);
            case 3:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                jbl jblVar = (jbl) this;
                if (i == 2) {
                    Parcelable.Creator creator = Bundle.CREATOR;
                    int i3 = fuk.a;
                    Bundle bundle = (Bundle) (parcel.readInt() != 0 ? (Parcelable) creator.createFromParcel(parcel) : null);
                    int iDataAvail = parcel.dataAvail();
                    if (iDataAvail > 0) {
                        throw new BadParcelableException(bjb.C(iDataAvail, "Parcel data not fully consumed, unread size: "));
                    }
                    jblVar.M(bundle);
                    return true;
                }
                if (i != 3) {
                    return false;
                }
                Parcelable.Creator creator2 = Bundle.CREATOR;
                int i4 = fuk.a;
                Bundle bundle2 = (Bundle) (parcel.readInt() != 0 ? (Parcelable) creator2.createFromParcel(parcel) : null);
                int iDataAvail2 = parcel.dataAvail();
                if (iDataAvail2 > 0) {
                    throw new BadParcelableException(bjb.C(iDataAvail2, "Parcel data not fully consumed, unread size: "));
                }
                jblVar.y(bundle2);
                return true;
            case 4:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                y1l y1lVar = (y1l) this;
                if (i != 2) {
                    return false;
                }
                Parcelable.Creator creator3 = Bundle.CREATOR;
                int i5 = guk.a;
                Bundle bundle3 = (Bundle) (parcel.readInt() != 0 ? (Parcelable) creator3.createFromParcel(parcel) : null);
                int iDataAvail3 = parcel.dataAvail();
                if (iDataAvail3 > 0) {
                    throw new BadParcelableException(bjb.C(iDataAvail3, "Parcel data not fully consumed, unread size: "));
                }
                yel yelVar = y1lVar.i.a;
                if (yelVar != null) {
                    jyg jygVar = y1lVar.h;
                    synchronized (yelVar.f) {
                        yelVar.e.remove(jygVar);
                        break;
                    }
                    yelVar.a().post(new kal(yelVar, zOnTransact ? (byte) 1 : (byte) 0));
                }
                y1lVar.g.a("onGetLaunchReviewFlowInfo", new Object[0]);
                y1lVar.h.b(new bkk((PendingIntent) bundle3.get("confirmation_intent"), bundle3.getBoolean("is_review_no_op")));
                return true;
            default:
                if (i > 16777215) {
                    zOnTransact2 = super.onTransact(i, parcel, parcel2, i2);
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                if (zOnTransact2) {
                    return true;
                }
                return I(parcel, i);
        }
    }

    public /* synthetic */ vhk(byte b) {
        this.f = b;
    }
}
