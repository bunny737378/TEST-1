package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mgi implements lgi {
    public final Object a;
    public final Object b;

    public mgi(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    @Override // defpackage.lgi
    public final Object b() {
        return this.a;
    }

    @Override // defpackage.lgi
    public final Object d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lgi)) {
            return false;
        }
        lgi lgiVar = (lgi) obj;
        return e77.i(this.a, lgiVar.b()) && e77.i(this.b, lgiVar.d());
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }
}
