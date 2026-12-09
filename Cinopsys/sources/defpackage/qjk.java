package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
public final class qjk extends vhk implements IInterface {
    public final /* synthetic */ byte g;
    public final /* synthetic */ sjk h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qjk(sjk sjkVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 1);
        this.g = b;
        this.h = sjkVar;
    }

    @Override // defpackage.vhk
    public final boolean L(int i, Parcel parcel, Parcel parcel2) {
        sjk sjkVar = this.h;
        byte b = this.g;
        switch (i) {
            case 101:
                ljk.c(parcel);
                vbd.i();
                return false;
            case 102:
                Status status = (Status) ljk.a(parcel, Status.CREATOR);
                ljk.c(parcel);
                switch (b) {
                    case 0:
                        sjkVar.e(status);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
                break;
            case 103:
                Status status2 = (Status) ljk.a(parcel, Status.CREATOR);
                ljk.c(parcel);
                switch (b) {
                    case 1:
                        sjkVar.e(status2);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
