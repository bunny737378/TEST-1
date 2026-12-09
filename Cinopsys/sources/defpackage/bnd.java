package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class bnd {
    public final cnd a;
    public final qs7 b;
    public final evg c = new evg((byte) 0);
    public final y3a d;
    public boolean e;
    public Bundle f;
    public boolean g;
    public boolean h;

    public bnd(cnd cndVar, qs7 qs7Var) {
        this.a = cndVar;
        this.b = qs7Var;
        long[] jArr = cod.a;
        this.d = new y3a();
        this.h = true;
    }

    public final void a() {
        cnd cndVar = this.a;
        if (cndVar.h().i != ds7.t) {
            ds.r("Restarter must be created only during owner's initialization stage");
        } else {
            if (this.e) {
                ds.r("SavedStateRegistry was already attached.");
                return;
            }
            this.b.b();
            cndVar.h().a(new v2d(this, (byte) 1));
            this.e = true;
        }
    }
}
