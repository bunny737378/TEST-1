package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class rik extends k3 implements ecd {
    public static final Parcelable.Creator<rik> CREATOR = new ekk((byte) 29);
    public final ArrayList q;
    public final String t;

    public rik(String str, ArrayList arrayList) {
        this.q = arrayList;
        this.t = str;
    }

    @Override // defpackage.ecd
    public final Status b() {
        return this.t != null ? Status.w : Status.A;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.l0(parcel, 1, this.q);
        bn1.k0(parcel, 2, this.t);
        bn1.s0(parcel, iR0);
    }
}
