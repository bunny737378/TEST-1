package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class bp0 {
    public String a;
    public String b;
    public String c;
    public long d;
    public Long e;
    public boolean f;
    public dp0 g;
    public dq0 h;
    public cq0 i;
    public gp0 j;
    public List k;
    public int l;
    public byte m;

    public final cp0 a() {
        String str;
        String str2;
        dp0 dp0Var;
        if (this.m == 7 && (str = this.a) != null && (str2 = this.b) != null && (dp0Var = this.g) != null) {
            return new cp0(str, str2, this.c, this.d, this.e, this.f, dp0Var, this.h, this.i, this.j, this.k, this.l);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" generator");
        }
        if (this.b == null) {
            sb.append(" identifier");
        }
        if ((this.m & 1) == 0) {
            sb.append(" startedAt");
        }
        if ((this.m & 2) == 0) {
            sb.append(" crashed");
        }
        if (this.g == null) {
            sb.append(" app");
        }
        if ((this.m & 4) == 0) {
            sb.append(" generatorType");
        }
        ds.r(tb2.o("Missing required properties:", sb));
        return null;
    }
}
