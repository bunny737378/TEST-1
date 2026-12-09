package defpackage;

import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class dwk extends vhk {
    public final ocl g;

    public dwk(ocl oclVar) {
        super("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideServiceCallback", (byte) 2);
        this.g = oclVar;
    }

    @Override // defpackage.vhk
    public final boolean H(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            return false;
        }
        int i2 = parcel.readInt();
        vhk.J(parcel);
        this.g.a(Integer.valueOf(i2));
        return true;
    }
}
