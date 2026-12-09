package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qp0 {
    public long a;
    public String b;
    public String c;
    public long d;
    public int e;
    public byte f;

    public final rp0 a() {
        String str;
        if (this.f == 7 && (str = this.b) != null) {
            return new rp0(this.e, this.a, this.d, str, this.c);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f & 1) == 0) {
            sb.append(" pc");
        }
        if (this.b == null) {
            sb.append(" symbol");
        }
        if ((this.f & 2) == 0) {
            sb.append(" offset");
        }
        if ((this.f & 4) == 0) {
            sb.append(" importance");
        }
        ds.r(tb2.o("Missing required properties:", sb));
        return null;
    }
}
