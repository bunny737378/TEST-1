package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class wsk extends k3 implements Iterable {
    public static final Parcelable.Creator<wsk> CREATOR = new in3((byte) 13);
    public final Bundle q;

    public wsk(Bundle bundle) {
        this.q = bundle;
    }

    public final Object d(String str) {
        return this.q.get(str);
    }

    public final Double e() {
        return Double.valueOf(this.q.getDouble("value"));
    }

    public final String f() {
        return this.q.getString("currency");
    }

    public final Bundle i() {
        return new Bundle(this.q);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new usk(this);
    }

    public final String toString() {
        return this.q.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.e0(parcel, 2, i());
        bn1.s0(parcel, iR0);
    }
}
