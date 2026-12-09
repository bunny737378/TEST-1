package defpackage;

import android.os.Build;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class vs3 {
    public final u47 a;
    public final Locale b;
    public final vv1 c;
    public final f4b d;
    public final f4b e;
    public final f4b f;
    public final f4b g;

    public vs3(Long l, Long l2, u47 u47Var, int i, er3 er3Var, Locale locale) {
        zv1 zv1VarG;
        this.a = u47Var;
        this.b = locale;
        vv1 xv1Var = Build.VERSION.SDK_INT >= 26 ? new xv1(locale) : new xp7(locale);
        this.c = xv1Var;
        this.d = tl8.B(er3Var);
        if (l2 != null) {
            zv1VarG = xv1Var.f(l2.longValue());
            if (!u47Var.b(zv1VarG.a)) {
                zv1VarG = xv1Var.g(xv1Var.h());
            }
        } else {
            zv1VarG = xv1Var.g(xv1Var.h());
        }
        this.e = tl8.B(zv1VarG);
        dv1 dv1Var = null;
        if (l != null) {
            dv1 dv1VarB = this.c.b(l.longValue());
            if (u47Var.b(dv1VarB.q)) {
                dv1Var = dv1VarB;
            }
        }
        this.f = tl8.B(dv1Var);
        this.g = tl8.B(new cd4(i));
    }

    public final int a() {
        return ((cd4) this.g.getValue()).a;
    }

    public final Long b() {
        dv1 dv1Var = (dv1) this.f.getValue();
        if (dv1Var != null) {
            return Long.valueOf(dv1Var.v);
        }
        return null;
    }
}
