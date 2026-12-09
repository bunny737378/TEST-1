package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class ygc {
    public static final xgc Companion = new xgc();
    public static final zj7[] j;
    public final String a;
    public final String b;
    public final String c;
    public final bfk d;
    public final Map e;
    public final Map f;
    public final Map g;
    public final String h;
    public final String i;

    static {
        g7c g7cVar = new g7c((byte) 13);
        ip7 ip7Var = ip7.t;
        j = new zj7[]{null, null, null, null, e77.H(ip7Var, g7cVar), e77.H(ip7Var, new g7c((byte) 14)), null, null, null};
    }

    public /* synthetic */ ygc(int i, String str, String str2, String str3, bfk bfkVar, Map map, Map map2, Map map3, String str4, String str5) {
        if (55 != (i & 55)) {
            n7b.c0(i, 55, wgc.a.e());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = bfkVar;
        }
        this.e = map;
        this.f = map2;
        if ((i & 64) == 0) {
            this.g = np4.q;
        } else {
            this.g = map3;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str4;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str5;
        }
    }

    public final String a() {
        return this.a;
    }

    public final Map b() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ygc)) {
            return false;
        }
        ygc ygcVar = (ygc) obj;
        return e77.i(this.a, ygcVar.a) && e77.i(this.b, ygcVar.b) && e77.i(this.c, ygcVar.c) && e77.i(this.d, ygcVar.d) && e77.i(this.e, ygcVar.e) && e77.i(this.f, ygcVar.f) && e77.i(this.g, ygcVar.g) && e77.i(this.h, ygcVar.h) && e77.i(this.i, ygcVar.i);
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        bfk bfkVar = this.d;
        int iF = bvc.f(bvc.f(bvc.f((iE + (bfkVar == null ? 0 : bfkVar.hashCode())) * 31, 31, this.e), 31, this.f), 31, this.g);
        String str = this.h;
        int iHashCode = (iF + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.i;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PublishedWorkflow(id=");
        sb.append(this.a);
        sb.append(", displayName=");
        sb.append(this.b);
        sb.append(", initialStepId=");
        sb.append(this.c);
        sb.append(", initialTrigger=");
        sb.append(this.d);
        sb.append(", steps=");
        sb.append(this.e);
        sb.append(", screens=");
        sb.append(this.f);
        sb.append(", metadata=");
        sb.append(this.g);
        sb.append(", hash=");
        sb.append(this.h);
        sb.append(", singleStepFallbackId=");
        return tb2.p(sb, this.i, ')');
    }
}
