package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class or5 {
    public final int a;
    public final int b;
    public final int c;

    public or5(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final or5 a(or5 or5Var) {
        return new or5(this.a - or5Var.a, this.b - or5Var.b, this.c - or5Var.c);
    }
}
