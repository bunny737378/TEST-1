package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class w38 extends u {
    public final t38 a = new t38();
    public final int b;
    public boolean c;

    public w38(int i) {
        this.b = i;
    }

    @Override // defpackage.u
    public final boolean c(aj1 aj1Var) {
        if (!this.c) {
            return true;
        }
        return true;
    }

    @Override // defpackage.u
    public final aj1 f() {
        return this.a;
    }

    @Override // defpackage.u
    public final boolean h() {
        return true;
    }

    @Override // defpackage.u
    public final bj1 j(de4 de4Var) {
        if (de4Var.i) {
            if (this.a.b == null) {
                return null;
            }
            aj1 aj1VarF = de4Var.g().f();
            this.c = (aj1VarF instanceof n3b) || (aj1VarF instanceof t38);
            return bj1.a(de4Var.f);
        }
        int i = de4Var.h;
        int i2 = this.b;
        if (i >= i2) {
            return new bj1(-1, de4Var.d + i2, false);
        }
        return null;
    }
}
