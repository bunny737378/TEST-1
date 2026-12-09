package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class dn implements pca {
    public final b23 a;
    public final ArrayList b;

    public dn(b23 b23Var, ArrayList arrayList) {
        this.a = b23Var;
        this.b = arrayList;
    }

    @Override // defpackage.np5
    public final c23 a() {
        return this.a.a();
    }

    @Override // defpackage.np5
    public final v4b b() {
        pw7 pw7VarW = bn1.w();
        pw7VarW.add(this.a.b());
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            pw7VarW.add(((np5) obj).b());
        }
        return new v4b(mp4.q, bn1.n(pw7VarW));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dn)) {
            return false;
        }
        dn dnVar = (dn) obj;
        return this.a.equals(dnVar.a) && this.b.equals(dnVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "AlternativesParsing(" + this.b + ')';
    }
}
