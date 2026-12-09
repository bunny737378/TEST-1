package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class j3a extends cj8 implements cd7 {
    public final hdb v;
    public Object w;

    public j3a(hdb hdbVar, Object obj, Object obj2) {
        super(obj, obj2, (byte) 0);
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
        edb edbVar = (edb) this.v.t;
        cdb cdbVar = edbVar.v;
        Object obj3 = this.t;
        if (!cdbVar.containsKey(obj3)) {
            return obj2;
        }
        boolean z = edbVar.u;
        if (!z) {
            cdbVar.put(obj3, obj);
        } else {
            if (!z) {
                w46.b();
                return null;
            }
            hii hiiVar = edbVar.q[edbVar.t];
            Object obj4 = hiiVar.q[hiiVar.u];
            cdbVar.put(obj3, obj);
            edbVar.c(obj4 != null ? obj4.hashCode() : 0, cdbVar.u, obj4, 0);
        }
        edbVar.y = cdbVar.w;
        return obj2;
    }
}
