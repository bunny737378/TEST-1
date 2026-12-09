package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class qbh implements Parcelable {
    public static final Parcelable.Creator<qbh> CREATOR = new in3((byte) 7);
    public long q;
    public long t;

    public qbh() {
        this(e(), a());
    }

    public static long a() {
        return SystemClock.elapsedRealtimeNanos() / 1000;
    }

    public static long e() {
        return TimeUnit.MILLISECONDS.toMicros(System.currentTimeMillis());
    }

    public final long b() {
        return new qbh().t - this.t;
    }

    public final long c(qbh qbhVar) {
        return qbhVar.t - this.t;
    }

    public final void d() {
        this.q = e();
        this.t = a();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.q);
        parcel.writeLong(this.t);
    }

    public qbh(long j, long j2) {
        this.q = j;
        this.t = j2;
    }
}
