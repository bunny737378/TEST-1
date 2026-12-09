package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class scb extends xcb implements udb, u13 {
    public static final scb v = new scb(fii.e, 0);

    @Override // defpackage.xcb, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof egc) {
            return super.containsKey((egc) obj);
        }
        return false;
    }

    @Override // defpackage.l2, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof nwi) {
            return super.containsValue((nwi) obj);
        }
        return false;
    }

    @Override // defpackage.xcb, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof egc) {
            return (nwi) super.get((egc) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof egc) ? obj2 : (nwi) super.getOrDefault((egc) obj, (nwi) obj2);
    }

    @Override // defpackage.xcb
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final rcb f() {
        rcb rcbVar = new rcb(this);
        rcbVar.y = this;
        return rcbVar;
    }

    public final scb j(egc egcVar, nwi nwiVar) {
        b13 b13VarU = this.q.u(egcVar.hashCode(), 0, egcVar, nwiVar);
        return b13VarU == null ? this : new scb((fii) b13VarU.b, this.t + (b13VarU.a ? 1 : 0));
    }
}
