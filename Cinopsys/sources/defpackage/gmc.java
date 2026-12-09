package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gmc {
    public static final gmc c = new gmc(0, 0);
    public final int a;
    public final int b;

    public gmc(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(gmc.class.getSimpleName());
        sb.append("[position = ");
        sb.append(this.a);
        sb.append(", length = ");
        return bjb.r(sb, this.b, "]");
    }
}
