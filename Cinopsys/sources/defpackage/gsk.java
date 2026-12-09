package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class gsk implements dsk {
    public final String q;
    public final ArrayList t;

    public gsk(String str, ArrayList arrayList) {
        this.q = str;
        ArrayList arrayList2 = new ArrayList();
        this.t = arrayList2;
        arrayList2.addAll(arrayList);
    }

    @Override // defpackage.dsk
    public final Boolean b() {
        throw new IllegalStateException("Statement cannot be cast as Boolean");
    }

    @Override // defpackage.dsk
    public final Iterator d() {
        return null;
    }

    @Override // defpackage.dsk
    public final Double e() {
        throw new IllegalStateException("Statement cannot be cast as Double");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gsk)) {
            return false;
        }
        gsk gskVar = (gsk) obj;
        String str = gskVar.q;
        String str2 = this.q;
        if (str2 != null) {
            if (!str2.equals(str)) {
                return false;
            }
        } else if (str != null) {
            return false;
        }
        return this.t.equals(gskVar.t);
    }

    @Override // defpackage.dsk
    public final String f() {
        throw new IllegalStateException("Statement cannot be cast as String");
    }

    public final int hashCode() {
        String str = this.q;
        return this.t.hashCode() + ((str != null ? str.hashCode() : 0) * 31);
    }

    @Override // defpackage.dsk
    public final dsk o(String str, gi giVar, ArrayList arrayList) {
        throw new IllegalStateException("Statement is not an evaluated entity");
    }

    @Override // defpackage.dsk
    public final dsk p() {
        return this;
    }
}
