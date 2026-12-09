package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class bsk implements dsk {
    @Override // defpackage.dsk
    public final Boolean b() {
        return Boolean.FALSE;
    }

    @Override // defpackage.dsk
    public final Iterator d() {
        return null;
    }

    @Override // defpackage.dsk
    public final Double e() {
        return Double.valueOf(0.0d);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj instanceof bsk;
    }

    @Override // defpackage.dsk
    public final String f() {
        return "null";
    }

    public final int hashCode() {
        return 1;
    }

    @Override // defpackage.dsk
    public final dsk o(String str, gi giVar, ArrayList arrayList) {
        throw new IllegalStateException("null has no function ".concat(str));
    }

    @Override // defpackage.dsk
    public final dsk p() {
        return dsk.j;
    }
}
