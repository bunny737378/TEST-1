package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mr0 {
    public String a;
    public long b;
    public int c;
    public byte d;

    public final nr0 a() {
        if (this.d != 1) {
            ds.r("Missing required properties: tokenExpirationTimestamp");
            return null;
        }
        String str = this.a;
        return new nr0(this.c, this.b, str);
    }

    public final void b(int i) {
        this.c = i;
    }

    public final void c(String str) {
        this.a = str;
    }

    public final void d(long j) {
        this.b = j;
        this.d = (byte) (this.d | 1);
    }
}
