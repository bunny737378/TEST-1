package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class a4g {
    public final float a;
    public final float b;
    public final float c;

    public a4g(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final long a() {
        return (((long) ick.B(this.a)) << 16) | 4278190080L | (((long) ick.B(this.b)) << 8) | ((long) ick.B(this.c));
    }
}
