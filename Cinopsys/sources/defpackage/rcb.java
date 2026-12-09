package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class rcb extends cdb {
    public scb y;

    @Override // defpackage.cdb, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof egc) {
            return super.containsKey((egc) obj);
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof nwi) {
            return super.containsValue((nwi) obj);
        }
        return false;
    }

    @Override // defpackage.cdb, java.util.AbstractMap, java.util.Map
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

    @Override // defpackage.cdb
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final scb g() {
        fii fiiVar = this.u;
        scb scbVar = this.y;
        if (fiiVar != scbVar.q) {
            this.t = new xw2((byte) 19);
            scbVar = new scb(this.u, c());
        }
        this.y = scbVar;
        return scbVar;
    }

    @Override // defpackage.cdb, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof egc) {
            return (nwi) super.remove((egc) obj);
        }
        return null;
    }
}
