package defpackage;

import java.util.HashSet;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class eck {
    public final UUID a;
    public final dck b;
    public final HashSet c;
    public final ln3 d;
    public final ln3 e;
    public final int f;
    public final int g;
    public final f63 h;
    public final long i;
    public final cck j;
    public final long k;
    public final int l;
    public final String m;

    public eck(UUID uuid, dck dckVar, HashSet hashSet, ln3 ln3Var, ln3 ln3Var2, int i, int i2, f63 f63Var, long j, cck cckVar, long j2, int i3, String str) {
        ln3Var.getClass();
        ln3Var2.getClass();
        this.a = uuid;
        this.b = dckVar;
        this.c = hashSet;
        this.d = ln3Var;
        this.e = ln3Var2;
        this.f = i;
        this.g = i2;
        this.h = f63Var;
        this.i = j;
        this.j = cckVar;
        this.k = j2;
        this.l = i3;
        this.m = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !eck.class.equals(obj.getClass())) {
            return false;
        }
        eck eckVar = (eck) obj;
        if (this.f == eckVar.f && this.g == eckVar.g && this.a.equals(eckVar.a) && this.b == eckVar.b && e77.i(this.d, eckVar.d) && this.h.equals(eckVar.h) && this.i == eckVar.i && e77.i(this.j, eckVar.j) && this.k == eckVar.k && this.l == eckVar.l && e77.i(this.m, eckVar.m) && this.c.equals(eckVar.c)) {
            return e77.i(this.e, eckVar.e);
        }
        return false;
    }

    public final int hashCode() {
        int iD = bjb.d((this.h.hashCode() + ((((((this.e.hashCode() + ((this.c.hashCode() + ((this.d.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31) + this.f) * 31) + this.g) * 31)) * 31, 31, this.i);
        cck cckVar = this.j;
        int iB = bjb.b(this.l, bjb.d((iD + (cckVar != null ? cckVar.hashCode() : 0)) * 31, 31, this.k), 31);
        String str = this.m;
        return iB + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WorkInfo{id='");
        sb.append(this.a);
        sb.append("', state=");
        sb.append(this.b);
        sb.append(", outputData=");
        sb.append(this.d);
        sb.append(", tags=");
        sb.append(this.c);
        sb.append(", progress=");
        sb.append(this.e);
        sb.append(", runAttemptCount=");
        sb.append(this.f);
        sb.append(", generation=");
        sb.append(this.g);
        sb.append(", constraints=");
        sb.append(this.h);
        sb.append(", initialDelayMillis=");
        sb.append(this.i);
        sb.append(", periodicityInfo=");
        sb.append(this.j);
        bjb.B(sb, ", nextScheduleTimeMillis=", this.k, "}, stopReason=");
        sb.append(this.l);
        sb.append(", workerClassName=");
        sb.append(this.m);
        return sb.toString();
    }
}
