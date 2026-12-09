package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class lp7 implements c9k {
    public bf0 a;
    public f4b b;
    public final f4b c = tl8.B(Boolean.FALSE);
    public final ae0 d;

    public lp7(Context context) {
        this.d = new ae0(context);
    }

    public final long a() {
        f4b f4bVarB = this.b;
        if (f4bVarB == null) {
            bf0 bf0Var = this.a;
            f4bVarB = tl8.B(bf0Var != null ? (j14) bf0Var.b() : j14.c);
            this.b = f4bVarB;
            this.a = null;
        }
        return ((j14) f4bVarB.getValue()).a();
    }

    public final long b() {
        f4b f4bVarB = this.b;
        if (f4bVarB == null) {
            bf0 bf0Var = this.a;
            f4bVarB = tl8.B(bf0Var != null ? (j14) bf0Var.b() : j14.c);
            this.b = f4bVarB;
            this.a = null;
        }
        return ((j14) f4bVarB.getValue()).b();
    }

    public final boolean c() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }
}
