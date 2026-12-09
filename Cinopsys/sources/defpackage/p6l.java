package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class p6l implements Runnable {
    public final /* synthetic */ boolean q;
    public final /* synthetic */ u8l t;

    public p6l(u8l u8lVar, boolean z) {
        this.q = z;
        Objects.requireNonNull(u8lVar);
        this.t = u8lVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004e  */
    @Override // java.lang.Runnable
    public final void run() {
        u8l u8lVar = this.t;
        f4l f4lVar = (f4l) u8lVar.q;
        boolean zB = f4lVar.b();
        boolean z = false;
        boolean z2 = f4lVar.R != null && f4lVar.R.booleanValue();
        boolean z3 = this.q;
        f4lVar.R = Boolean.valueOf(z3);
        if (z2 == z3) {
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.F.b("Default data collection state already set to", Boolean.valueOf(z3));
        }
        if (f4lVar.b() != zB) {
            boolean zB2 = f4lVar.b();
            if (f4lVar.R != null && f4lVar.R.booleanValue()) {
                z = true;
            }
            if (zB2 != z) {
                k2l k2lVar2 = f4lVar.x;
                f4l.m(k2lVar2);
                k2lVar2.C.c(Boolean.valueOf(z3), Boolean.valueOf(zB), "Default data collection is different than actual status");
            }
        } else {
            k2l k2lVar3 = f4lVar.x;
            f4l.m(k2lVar3);
            k2lVar3.C.c(Boolean.valueOf(z3), Boolean.valueOf(zB), "Default data collection is different than actual status");
        }
        u8lVar.w0();
    }
}
