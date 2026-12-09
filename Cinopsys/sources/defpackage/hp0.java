package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hp0 {
    public long a;
    public String b;
    public kp0 c;
    public vp0 d;
    public wp0 e;
    public aq0 f;
    public byte g;

    public final ip0 a() {
        String str;
        kp0 kp0Var;
        vp0 vp0Var;
        if (this.g == 1 && (str = this.b) != null && (kp0Var = this.c) != null && (vp0Var = this.d) != null) {
            return new ip0(this.a, str, kp0Var, vp0Var, this.e, this.f);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.g & 1) == 0) {
            sb.append(" timestamp");
        }
        if (this.b == null) {
            sb.append(" type");
        }
        if (this.c == null) {
            sb.append(" app");
        }
        if (this.d == null) {
            sb.append(" device");
        }
        ds.r(tb2.o("Missing required properties:", sb));
        return null;
    }
}
