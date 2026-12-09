package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i6a {
    public final k6a a;
    public final List b;
    public final List c;
    public final int d;
    public pw7 e;

    public i6a(k6a k6aVar, List list, List list2, int i) {
        this.a = k6aVar;
        this.b = list;
        this.c = list2;
        this.d = i;
    }

    public final List a() {
        pw7 pw7VarN = this.e;
        if (pw7VarN == null) {
            pw7 pw7VarW = bn1.w();
            pw7VarW.addAll(this.b);
            k6a k6aVar = this.a;
            if (k6aVar != null) {
                pw7VarW.add(k6aVar);
            }
            pw7VarW.addAll(this.c);
            pw7VarN = bn1.n(pw7VarW);
            this.e = pw7VarN;
        }
        pw7VarN.getClass();
        return pw7VarN;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i6a.class != obj.getClass()) {
            return false;
        }
        i6a i6aVar = (i6a) obj;
        return this.d == i6aVar.d && a().equals(i6aVar.a());
    }

    public final int hashCode() {
        return a().hashCode() + (this.d * 31);
    }

    public final String toString() {
        return "NavigationEventHistory(currentIndex=" + this.d + ", mergedHistory=" + a() + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public i6a() {
        mp4 mp4Var = mp4.q;
        this(null, mp4Var, mp4Var, -1);
    }
}
