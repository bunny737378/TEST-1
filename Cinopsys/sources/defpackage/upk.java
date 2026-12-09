package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class upk implements dsk, frk {
    public final String q;
    public final HashMap t = new HashMap();

    public upk(String str) {
        this.q = str;
    }

    public abstract dsk a(gi giVar, List list);

    @Override // defpackage.dsk
    public final Boolean b() {
        return Boolean.TRUE;
    }

    @Override // defpackage.dsk
    public final Iterator d() {
        return new nqk(this.t.keySet().iterator());
    }

    @Override // defpackage.dsk
    public final Double e() {
        return Double.valueOf(Double.NaN);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof upk)) {
            return false;
        }
        upk upkVar = (upk) obj;
        String str = this.q;
        if (str != null) {
            return str.equals(upkVar.q);
        }
        return false;
    }

    @Override // defpackage.dsk
    public final String f() {
        return this.q;
    }

    public final int hashCode() {
        String str = this.q;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // defpackage.frk
    public final dsk i(String str) {
        HashMap map = this.t;
        return map.containsKey(str) ? (dsk) map.get(str) : dsk.i;
    }

    @Override // defpackage.frk
    public final void k(String str, dsk dskVar) {
        HashMap map = this.t;
        if (dskVar == null) {
            map.remove(str);
        } else {
            map.put(str, dskVar);
        }
    }

    @Override // defpackage.frk
    public final boolean m(String str) {
        return this.t.containsKey(str);
    }

    @Override // defpackage.dsk
    public final dsk o(String str, gi giVar, ArrayList arrayList) {
        return "toString".equals(str) ? new lsk(this.q) : frk.l(this, new lsk(str), giVar, arrayList);
    }

    @Override // defpackage.dsk
    public dsk p() {
        return this;
    }
}
