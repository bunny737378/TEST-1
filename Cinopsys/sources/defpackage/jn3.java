package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class jn3 implements Parcelable {
    public static final Parcelable.Creator<jn3> CREATOR = new in3((byte) 0);
    public final boolean q;
    public final boolean t;
    public final boolean u;
    public final boolean v;
    public final boolean w;

    public jn3(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.q = z;
        this.t = z2;
        this.u = z3;
        this.v = z4;
        this.w = z5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jn3)) {
            return false;
        }
        jn3 jn3Var = (jn3) obj;
        return this.q == jn3Var.q && this.t == jn3Var.t && this.u == jn3Var.u && this.v == jn3Var.v && this.w == jn3Var.w;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.w) + tb2.d(tb2.d(tb2.d(Boolean.hashCode(this.q) * 31, 31, this.t), 31, this.u), 31, this.v);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DangerousSettings(autoSyncPurchases=");
        sb.append(this.q);
        sb.append(", customEntitlementComputation=");
        sb.append(this.t);
        sb.append(", uiPreviewMode=");
        sb.append(this.u);
        sb.append(", applyObfuscatedAccountIdToSubscriptionChanges=");
        sb.append(this.v);
        sb.append(", allowTestStoreInReleaseBuild=");
        return bvc.l(sb, this.w, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.q ? 1 : 0);
        parcel.writeInt(this.t ? 1 : 0);
        parcel.writeInt(this.u ? 1 : 0);
        parcel.writeInt(this.v ? 1 : 0);
        parcel.writeInt(this.w ? 1 : 0);
    }

    public jn3(boolean z) {
        this(z, false, false, false, false);
    }
}
