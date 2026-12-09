package defpackage;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class y00 implements iv3 {
    public final boolean a;

    public y00() {
        this.a = Build.VERSION.SDK_INT < 34;
    }

    @Override // defpackage.iv3
    public final kv3 a(o1g o1gVar, yra yraVar) {
        wp1 wp1VarY = o1gVar.a.Y();
        if (!wp1VarY.n(0L, hv3.b) && !wp1VarY.n(0L, hv3.a) && (!wp1VarY.n(0L, hv3.c) || !wp1VarY.n(8L, hv3.d) || !wp1VarY.n(12L, hv3.e) || !wp1VarY.request(21L) || ((byte) (wp1VarY.b().m(20L) & 2)) <= 0)) {
            if (Build.VERSION.SDK_INT < 30 || !wp1VarY.n(4L, hv3.f)) {
                return null;
            }
            if (!wp1VarY.n(8L, hv3.g) && !wp1VarY.n(8L, hv3.h) && !wp1VarY.n(8L, hv3.i)) {
                return null;
            }
        }
        return new d10(o1gVar.a, yraVar, this.a);
    }
}
