package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class enf {
    public final cze a;
    public final ArrayList b;
    public final ArrayList c;
    public final List d;
    public final Integer e;
    public final rb9 f;
    public final cea g;
    public final boolean h;
    public final String i;

    public enf(cze czeVar, ArrayList arrayList, ArrayList arrayList2, List list, Integer num, rb9 rb9Var, cea ceaVar, boolean z, String str) {
        this.a = czeVar;
        this.b = arrayList;
        this.c = arrayList2;
        this.d = list;
        this.e = num;
        this.f = rb9Var;
        this.g = ceaVar;
        this.h = z;
        this.i = str;
    }

    public final List a() {
        return this.c;
    }

    public final String b() {
        return this.i;
    }

    public final cze c() {
        return this.a;
    }

    public final Integer d() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof enf)) {
            return false;
        }
        enf enfVar = (enf) obj;
        return this.a.equals(enfVar.a) && this.b.equals(enfVar.b) && this.c.equals(enfVar.c) && this.d.equals(enfVar.d) && e77.i(this.e, enfVar.e) && this.f.equals(enfVar.f) && e77.i(this.g, enfVar.g) && this.h == enfVar.h && e77.i(this.i, enfVar.i);
    }

    public final int hashCode() {
        int iF = bjb.f(ee6.g(this.c, ee6.g(this.b, this.a.hashCode() * 31, 31), 31), 31, this.d);
        Integer num = this.e;
        int iHashCode = (this.f.hashCode() + ((iF + (num == null ? 0 : num.hashCode())) * 31)) * 31;
        cea ceaVar = this.g;
        int iD = tb2.d((iHashCode + (ceaVar == null ? 0 : ceaVar.hashCode())) * 31, 31, this.h);
        String str = this.i;
        return iD + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SimklShowIngestion(show=");
        sb.append(this.a);
        sb.append(", seasons=");
        sb.append(this.b);
        sb.append(", episodes=");
        sb.append(this.c);
        sb.append(", episodeWatches=");
        sb.append(this.d);
        sb.append(", watchedEpisodesCount=");
        sb.append(this.e);
        sb.append(", mediaCache=");
        sb.append(this.f);
        sb.append(", note=");
        sb.append(this.g);
        sb.append(", hasMemoResponse=");
        sb.append(this.h);
        sb.append(", rawLastWatchedAt=");
        return tb2.q(sb, this.i, ")");
    }
}
