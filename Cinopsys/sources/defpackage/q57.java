package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class q57 implements Parcelable {
    public static final Parcelable.Creator<q57> CREATOR = new ekk((byte) 13);
    public final IntentSender q;
    public final Intent t;
    public final int u;
    public final int v;

    public q57(IntentSender intentSender, Intent intent, int i, int i2) {
        intentSender.getClass();
        this.q = intentSender;
        this.t = intent;
        this.u = i;
        this.v = i2;
    }

    public final Intent a() {
        return this.t;
    }

    public final int b() {
        return this.u;
    }

    public final int c() {
        return this.v;
    }

    public final IntentSender d() {
        return this.q;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeParcelable(this.q, i);
        parcel.writeParcelable(this.t, i);
        parcel.writeInt(this.u);
        parcel.writeInt(this.v);
    }
}
