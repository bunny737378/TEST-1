package defpackage;

import java.util.HashSet;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class adk {
    public final String a;
    public final dck b;
    public final ln3 c;
    public final long d;
    public final long e;
    public final long f;
    public final f63 g;
    public final int h;
    public final k31 i;
    public final long j;
    public final long k;
    public final int l;
    public final int m;
    public final long n;
    public final int o;
    public final List p;
    public final String q;
    public final List r;

    public adk(String str, dck dckVar, ln3 ln3Var, long j, long j2, long j3, f63 f63Var, int i, k31 k31Var, long j4, long j5, int i2, int i3, long j6, int i4, List list, String str2, List list2) {
        str.getClass();
        ln3Var.getClass();
        str2.getClass();
        this.a = str;
        this.b = dckVar;
        this.c = ln3Var;
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = f63Var;
        this.h = i;
        this.i = k31Var;
        this.j = j4;
        this.k = j5;
        this.l = i2;
        this.m = i3;
        this.n = j6;
        this.o = i4;
        this.p = list;
        this.q = str2;
        this.r = list2;
    }

    public final eck a() {
        long j;
        long jE;
        List list = this.r;
        ln3 ln3Var = !list.isEmpty() ? (ln3) list.get(0) : ln3.b;
        UUID uuidFromString = UUID.fromString(this.a);
        uuidFromString.getClass();
        HashSet hashSet = new HashSet(this.p);
        long j2 = this.e;
        cck cckVar = j2 != 0 ? new cck(j2, this.f) : null;
        dck dckVar = this.b;
        int i = this.h;
        long j3 = this.d;
        dck dckVar2 = dck.q;
        if (dckVar == dckVar2) {
            String str = bdk.z;
            j = j3;
            jE = nal.e(dckVar == dckVar2 && i > 0, i, this.i, this.j, this.k, this.l, j2 != 0, j, this.f, j2, this.n);
        } else {
            j = j3;
            jE = Long.MAX_VALUE;
        }
        return new eck(uuidFromString, dckVar, hashSet, this.c, ln3Var, i, this.m, this.g, j, cckVar, jE, this.o, this.q);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof adk)) {
            return false;
        }
        adk adkVar = (adk) obj;
        return e77.i(this.a, adkVar.a) && this.b == adkVar.b && e77.i(this.c, adkVar.c) && this.d == adkVar.d && this.e == adkVar.e && this.f == adkVar.f && this.g.equals(adkVar.g) && this.h == adkVar.h && this.i == adkVar.i && this.j == adkVar.j && this.k == adkVar.k && this.l == adkVar.l && this.m == adkVar.m && this.n == adkVar.n && this.o == adkVar.o && this.p.equals(adkVar.p) && e77.i(this.q, adkVar.q) && this.r.equals(adkVar.r);
    }

    public final int hashCode() {
        return this.r.hashCode() + bjb.e(bjb.f(bjb.b(this.o, bjb.d(bjb.b(this.m, bjb.b(this.l, bjb.d(bjb.d((this.i.hashCode() + bjb.b(this.h, (this.g.hashCode() + bjb.d(bjb.d(bjb.d((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31, this.d), 31, this.e), 31, this.f)) * 31, 31)) * 31, 31, this.j), 31, this.k), 31), 31), 31, this.n), 31), 31, this.p), 31, this.q);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WorkInfoPojo(id=");
        sb.append(this.a);
        sb.append(", state=");
        sb.append(this.b);
        sb.append(", output=");
        sb.append(this.c);
        sb.append(", initialDelay=");
        sb.append(this.d);
        bjb.B(sb, ", intervalDuration=", this.e, ", flexDuration=");
        sb.append(this.f);
        sb.append(", constraints=");
        sb.append(this.g);
        sb.append(", runAttemptCount=");
        sb.append(this.h);
        sb.append(", backoffPolicy=");
        sb.append(this.i);
        bjb.B(sb, ", backoffDelayDuration=", this.j, ", lastEnqueueTime=");
        sb.append(this.k);
        sb.append(", periodCount=");
        sb.append(this.l);
        sb.append(", generation=");
        sb.append(this.m);
        sb.append(", nextScheduleTimeOverride=");
        sb.append(this.n);
        sb.append(", stopReason=");
        sb.append(this.o);
        sb.append(", tags=");
        sb.append(this.p);
        sb.append(", workerClassName=");
        sb.append(this.q);
        sb.append(", progress=");
        sb.append(this.r);
        sb.append(")");
        return sb.toString();
    }
}
