package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class h3a extends cj8 implements cd7 {
    public final hdb v;
    public Object w;

    public h3a(hdb hdbVar, Object obj, Object obj2) {
        super(obj, obj2, (byte) 1);
        this.v = hdbVar;
        this.w = obj2;
    }

    @Override // defpackage.cj8, java.util.Map.Entry
    public final Object getValue() {
        return this.w;
    }

    @Override // defpackage.cj8, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.w;
        this.w = obj;
        ddb ddbVar = (ddb) this.v.t;
        bdb bdbVar = ddbVar.v;
        Object obj3 = this.t;
        if (!bdbVar.containsKey(obj3)) {
            return obj2;
        }
        boolean z = ddbVar.u;
        if (!z) {
            bdbVar.put(obj3, obj);
        } else {
            if (!z) {
                w46.b();
                return null;
            }
            gii giiVar = ddbVar.q[ddbVar.t];
            Object obj4 = giiVar.q[giiVar.u];
            bdbVar.put(obj3, obj);
            ddbVar.c(obj4 != null ? obj4.hashCode() : 0, bdbVar.u, obj4, 0, 0, false);
        }
        ddbVar.y = bdbVar.w;
        return obj2;
    }
}
