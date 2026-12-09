package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public final class c7l implements Runnable {
    public final /* synthetic */ u8l A;
    public final /* synthetic */ String q;
    public final /* synthetic */ String t;
    public final /* synthetic */ long u;
    public final /* synthetic */ long v;
    public final /* synthetic */ Bundle w;
    public final /* synthetic */ boolean x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ boolean z;

    public c7l(u8l u8lVar, String str, String str2, long j, long j2, Bundle bundle, boolean z, boolean z2, boolean z3) {
        this.q = str;
        this.t = str2;
        this.u = j;
        this.v = j2;
        this.w = bundle;
        this.x = z;
        this.y = z2;
        this.z = z3;
        this.A = u8lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A.m0(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z);
    }
}
