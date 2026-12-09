package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class br0 {
    public String a;
    public String b;
    public String c;
    public String d;
    public long e;
    public byte f;

    public final cr0 a() {
        if (this.f == 1 && this.a != null && this.b != null && this.c != null && this.d != null) {
            return new cr0(this.e, this.a, this.b, this.c, this.d);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" rolloutId");
        }
        if (this.b == null) {
            sb.append(" variantId");
        }
        if (this.c == null) {
            sb.append(" parameterKey");
        }
        if (this.d == null) {
            sb.append(" parameterValue");
        }
        if ((this.f & 1) == 0) {
            sb.append(" templateVersion");
        }
        ds.r(tb2.o("Missing required properties:", sb));
        return null;
    }

    public final void b(String str) {
        if (str != null) {
            this.c = str;
        } else {
            vbd.s("Null parameterKey");
        }
    }

    public final void c(String str) {
        this.d = str;
    }

    public final void d(String str) {
        if (str != null) {
            this.a = str;
        } else {
            vbd.s("Null rolloutId");
        }
    }

    public final void e(long j) {
        this.e = j;
        this.f = (byte) (this.f | 1);
    }

    public final void f(String str) {
        if (str != null) {
            this.b = str;
        } else {
            vbd.s("Null variantId");
        }
    }
}
