package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class sp0 {
    public String a;
    public int b;
    public int c;
    public boolean d;
    public byte e;

    public final tp0 a() {
        String str;
        if (this.e == 7 && (str = this.a) != null) {
            return new tp0(this.b, this.c, str, this.d);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" processName");
        }
        if ((this.e & 1) == 0) {
            sb.append(" pid");
        }
        if ((this.e & 2) == 0) {
            sb.append(" importance");
        }
        if ((this.e & 4) == 0) {
            sb.append(" defaultProcess");
        }
        ds.r(tb2.o("Missing required properties:", sb));
        return null;
    }
}
