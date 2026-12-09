package defpackage;

import android.net.NetworkRequest;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class f63 {
    public static final f63 j = new f63();
    public final taa a;
    public final eaa b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final long g;
    public final long h;
    public final Set i;

    public f63(f63 f63Var) {
        f63Var.getClass();
        this.c = f63Var.c;
        this.d = f63Var.d;
        this.b = f63Var.b;
        this.a = f63Var.a;
        this.e = f63Var.e;
        this.f = f63Var.f;
        this.i = f63Var.i;
        this.g = f63Var.g;
        this.h = f63Var.h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !f63.class.equals(obj.getClass())) {
            return false;
        }
        f63 f63Var = (f63) obj;
        if (this.c == f63Var.c && this.d == f63Var.d && this.e == f63Var.e && this.f == f63Var.f && this.g == f63Var.g && this.h == f63Var.h && e77.i(this.b.a, f63Var.b.a) && this.a == f63Var.a) {
            return this.i.equals(f63Var.i);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.a.hashCode() * 31) + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31;
        long j2 = this.g;
        int i = (iHashCode + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.h;
        int iHashCode2 = (this.i.hashCode() + ((i + ((int) (j3 ^ (j3 >>> 32)))) * 31)) * 31;
        NetworkRequest networkRequest = this.b.a;
        return iHashCode2 + (networkRequest != null ? networkRequest.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Constraints{requiredNetworkType=");
        sb.append(this.a);
        sb.append(", requiresCharging=");
        sb.append(this.c);
        sb.append(", requiresDeviceIdle=");
        ee6.t(sb, this.d, ", requiresBatteryNotLow=", this.e, ", requiresStorageNotLow=");
        sb.append(this.f);
        sb.append(", contentTriggerUpdateDelayMillis=");
        sb.append(this.g);
        bjb.B(sb, ", contentTriggerMaxDelayMillis=", this.h, ", contentUriTriggers=");
        sb.append(this.i);
        sb.append(", }");
        return sb.toString();
    }

    public f63(eaa eaaVar, taa taaVar, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, Set set) {
        this.b = eaaVar;
        this.a = taaVar;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = z4;
        this.g = j2;
        this.h = j3;
        this.i = set;
    }

    public f63() {
        this.b = new eaa(null);
        this.a = taa.q;
        this.c = false;
        this.d = false;
        this.e = false;
        this.f = false;
        this.g = -1L;
        this.h = -1L;
        this.i = tp4.q;
    }
}
