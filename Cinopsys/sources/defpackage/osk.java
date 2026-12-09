package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class osk implements dsk {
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
        return Double.valueOf(Double.NaN);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj instanceof osk;
    }

    @Override // defpackage.dsk
    public final String f() {
        return "undefined";
    }

    @Override // defpackage.dsk
    public final dsk o(String str, gi giVar, ArrayList arrayList) {
        throw new IllegalStateException("Undefined has no function ".concat(str));
    }

    @Override // defpackage.dsk
    public final dsk p() {
        return dsk.i;
    }
}
