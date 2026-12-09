package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zq0 {
    public String a;
    public int b;
    public String c;
    public String d;
    public long e;
    public long f;
    public String g;
    public byte h;

    public final ar0 a() {
        if (this.h == 3 && this.b != 0) {
            String str = this.a;
            return new ar0(this.b, this.e, this.f, str, this.c, this.d, this.g);
        }
        StringBuilder sb = new StringBuilder();
        if (this.b == 0) {
            sb.append(" registrationStatus");
        }
        if ((this.h & 1) == 0) {
            sb.append(" expiresInSecs");
        }
        if ((this.h & 2) == 0) {
            sb.append(" tokenCreationEpochInSecs");
        }
        ds.r(tb2.o("Missing required properties:", sb));
        return null;
    }
}
