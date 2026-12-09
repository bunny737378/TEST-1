package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class xwk extends k3 {
    public static final Parcelable.Creator<xwk> CREATOR = new in3((byte) 18);
    public final int q;
    public final String t;
    public final Intent u;

    public xwk(int i, String str, Intent intent) {
        this.q = i;
        this.t = str;
        this.u = intent;
    }

    public static xwk d(Activity activity) {
        return new xwk(activity.hashCode(), activity.getClass().getCanonicalName(), activity.getIntent());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xwk)) {
            return false;
        }
        xwk xwkVar = (xwk) obj;
        return this.q == xwkVar.q && Objects.equals(this.t, xwkVar.t) && Objects.equals(this.u, xwkVar.u);
    }

    public final int hashCode() {
        return this.q;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.q0(parcel, 1, 4);
        parcel.writeInt(this.q);
        bn1.k0(parcel, 2, this.t);
        bn1.j0(parcel, 3, this.u, i);
        bn1.s0(parcel, iR0);
    }
}
