package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public final class hd3 implements Parcelable {
    public static final Parcelable.Creator<hd3> CREATOR = new ekk((byte) 5);
    public final String q;
    public final AtomicLong t;

    public hd3(Parcel parcel) {
        this.q = parcel.readString();
        this.t = new AtomicLong(parcel.readLong());
    }

    public final long a() {
        return this.t.get();
    }

    public final void b(long j) {
        this.t.addAndGet(j);
    }

    public final void c(long j) {
        this.t.set(j);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.q);
        parcel.writeLong(this.t.get());
    }

    public hd3(String str) {
        this.q = str;
        this.t = new AtomicLong(0L);
    }
}
