package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class mw7 extends u {
    public final kw7 a;
    public boolean b;
    public int c;

    public mw7(kw7 kw7Var) {
        this.a = kw7Var;
    }

    @Override // defpackage.u
    public final boolean c(aj1 aj1Var) {
        if (!(aj1Var instanceof t38)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.b = false;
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
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return bj1.a(de4Var.c);
    }
}
