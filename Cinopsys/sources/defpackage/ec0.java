package defpackage;

import android.app.PendingIntent;

/* JADX INFO: loaded from: classes2.dex */
public final class ec0 {
    public final int a;
    public final int b;
    public final int c;
    public final Integer d;
    public final int e;
    public final PendingIntent f;
    public final PendingIntent g;
    public boolean h = false;

    public ec0(int i, int i2, int i3, Integer num, int i4, long j, long j2, PendingIntent pendingIntent, PendingIntent pendingIntent2, PendingIntent pendingIntent3, PendingIntent pendingIntent4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = num;
        this.e = i4;
        this.f = pendingIntent;
        this.g = pendingIntent2;
    }

    public final int a() {
        return this.a;
    }

    public final Integer b() {
        return this.d;
    }

    public final int c() {
        return this.c;
    }

    public final boolean d(rfl rflVar) {
        return g(rflVar) != null;
    }

    public final int e() {
        return this.b;
    }

    public final int f() {
        return this.e;
    }

    public final PendingIntent g(rfl rflVar) {
        PendingIntent pendingIntent;
        boolean z = rflVar.a;
        if (z) {
            if (!z || (pendingIntent = this.f) == null) {
                return null;
            }
            return pendingIntent;
        }
        PendingIntent pendingIntent2 = this.g;
        if (pendingIntent2 != null) {
            return pendingIntent2;
        }
        return null;
    }

    public final void h() {
        this.h = true;
    }

    public final boolean i() {
        return this.h;
    }
}
