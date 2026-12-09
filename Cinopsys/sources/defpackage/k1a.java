package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class k1a implements wa9 {
    public final j1a a;

    public k1a(j1a j1aVar) {
        this.a = j1aVar;
    }

    @Override // defpackage.wa9
    public final int a(w67 w67Var, List list, int i) {
        return this.a.a(w67Var, xg7.p0(w67Var), i);
    }

    @Override // defpackage.wa9
    public final xa9 b(ab9 ab9Var, List list, long j) {
        return this.a.b(ab9Var, xg7.p0(ab9Var), j);
    }

    @Override // defpackage.wa9
    public final int c(w67 w67Var, List list, int i) {
        return this.a.c(w67Var, xg7.p0(w67Var), i);
    }

    @Override // defpackage.wa9
    public final int d(w67 w67Var, List list, int i) {
        return this.a.d(w67Var, xg7.p0(w67Var), i);
    }

    @Override // defpackage.wa9
    public final int e(w67 w67Var, List list, int i) {
        return this.a.e(w67Var, xg7.p0(w67Var), i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k1a) && e77.i(this.a, ((k1a) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "MultiContentMeasurePolicyImpl(measurePolicy=" + this.a + ")";
    }
}
