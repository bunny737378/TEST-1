package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zo6 {
    public static final zo6 d = new zo6(3, 0, "HTTP");
    public static final zo6 e = new zo6(2, 0, "HTTP");
    public static final zo6 f = new zo6(1, 1, "HTTP");
    public static final zo6 g = new zo6(1, 0, "HTTP");
    public static final zo6 h = new zo6(3, 0, "SPDY");
    public static final zo6 i = new zo6(1, 0, "QUIC");
    public final String a;
    public final byte b;
    public final boolean c;

    /* JADX WARN: Multi-variable type inference failed */
    public zo6(int i2, int i3, String str) {
        this.a = str;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zo6)) {
            return false;
        }
        zo6 zo6Var = (zo6) obj;
        return this.a.equals(zo6Var.a) && this.b == zo6Var.b && this.c == zo6Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c ? 1 : 0) + bjb.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return this.a + '/' + ((int) this.b) + '.' + (this.c ? 1 : 0);
    }
}
