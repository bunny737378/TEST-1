package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xp0 {
    public zp0 a;
    public String b;
    public String c;
    public long d;
    public byte e;

    public final yp0 a() {
        zp0 zp0Var;
        String str;
        String str2;
        if (this.e == 1 && (zp0Var = this.a) != null && (str = this.b) != null && (str2 = this.c) != null) {
            return new yp0(zp0Var, str, str2, this.d);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" rolloutVariant");
        }
        if (this.b == null) {
            sb.append(" parameterKey");
        }
        if (this.c == null) {
            sb.append(" parameterValue");
        }
        if ((this.e & 1) == 0) {
            sb.append(" templateVersion");
        }
        ds.r(tb2.o("Missing required properties:", sb));
        return null;
    }

    public final void b(String str) {
        if (str != null) {
            this.b = str;
        } else {
            vbd.s("Null parameterKey");
        }
    }

    public final void c(String str) {
        if (str != null) {
            this.c = str;
        } else {
            vbd.s("Null parameterValue");
        }
    }

    public final void d(long j) {
        this.d = j;
        this.e = (byte) (this.e | 1);
    }
}
