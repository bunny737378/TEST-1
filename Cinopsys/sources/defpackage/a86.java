package defpackage;

import android.os.Build;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a86 {
    public static final zk4 a = new zk4(new rm5(2), 0);

    public static final mp7 a(gt5 gt5Var) {
        return new mp7(gt5Var);
    }

    public static final void b(y76 y76Var, z76 z76Var) {
        y76Var.getClass();
        if (y76Var.equals(x76.a)) {
            return;
        }
        if (y76Var instanceof mp7) {
            ((mp7) y76Var).a.j(z76Var);
        } else {
            qp3.c();
        }
    }

    public static final vad c(y76 y76Var, y76 y76Var2) {
        y76Var.getClass();
        y76Var2.getClass();
        z76 z76Var = new z76();
        mp7 mp7Var = w76.a;
        z76Var.a = Build.VERSION.SDK_INT >= 31;
        z76Var.b = 20.0f;
        z76Var.c = 0.15f;
        z76Var.d = 0L;
        z76Var.e = mp4.q;
        z76Var.f = 1.0f;
        z76Var.i = qt.e;
        b(w76.a, z76Var);
        b(y76Var, z76Var);
        b(y76Var2, z76Var);
        return new vad(z76Var.a, z76Var.b, z76Var.c, z76Var.d, ql2.y1(z76Var.e), z76Var.f, z76Var.g, z76Var.h, z76Var.i);
    }
}
