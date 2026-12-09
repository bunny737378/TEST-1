package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
public final class jfl extends vhk {
    public final /* synthetic */ byte g;
    public final /* synthetic */ jyg h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jfl(jyg jygVar, byte b) {
        super("com.google.android.gms.auth.blockstore.internal.IStoreBytesCallback", (byte) 5);
        this.g = b;
        switch (b) {
            case 1:
                this.h = jygVar;
                super("com.google.android.gms.auth.blockstore.internal.IRetrieveBytesCallback", (byte) 5);
                break;
            default:
                this.h = jygVar;
                break;
        }
    }

    @Override // defpackage.vhk
    public final boolean I(Parcel parcel, int i) {
        switch (this.g) {
            case 0:
                if (i != 1) {
                    return false;
                }
                Status status = (Status) kuk.a(parcel, Status.CREATOR);
                int i2 = parcel.readInt();
                vhk.K(parcel);
                Integer numValueOf = Integer.valueOf(i2);
                nfl nflVar = this.h.a;
                if (status.d()) {
                    nflVar.l(numValueOf);
                    return true;
                }
                nflVar.n(e9e.n(status));
                return true;
            default:
                if (i == 1) {
                    parcel.createByteArray();
                    vhk.K(parcel);
                    vbd.i();
                } else if (i == 2) {
                    Status status2 = (Status) kuk.a(parcel, Status.CREATOR);
                    ucd ucdVar = (ucd) kuk.a(parcel, ucd.CREATOR);
                    vhk.K(parcel);
                    nfl nflVar2 = this.h.a;
                    if (status2.d()) {
                        nflVar2.l(ucdVar);
                        return true;
                    }
                    nflVar2.n(e9e.n(status2));
                    return true;
                }
                return false;
        }
    }
}
