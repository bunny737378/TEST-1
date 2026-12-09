package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class unk implements dsk {
    public final boolean q;

    public unk(Boolean bool) {
        this.q = bool == null ? false : bool.booleanValue();
    }

    @Override // defpackage.dsk
    public final Boolean b() {
        return Boolean.valueOf(this.q);
    }

    @Override // defpackage.dsk
    public final Iterator d() {
        return null;
    }

    @Override // defpackage.dsk
    public final Double e() {
        return Double.valueOf(true != this.q ? 0.0d : 1.0d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof unk) && this.q == ((unk) obj).q;
    }

    @Override // defpackage.dsk
    public final String f() {
        return Boolean.toString(this.q);
    }

    public final int hashCode() {
        return Boolean.valueOf(this.q).hashCode();
    }

    @Override // defpackage.dsk
    public final dsk o(String str, gi giVar, ArrayList arrayList) {
        boolean zEquals = "toString".equals(str);
        boolean z = this.q;
        if (zEquals) {
            return new lsk(Boolean.toString(z));
        }
        throw new IllegalArgumentException(Boolean.toString(z) + "." + str + " is not a function.");
    }

    @Override // defpackage.dsk
    public final dsk p() {
        return new unk(Boolean.valueOf(this.q));
    }

    public final String toString() {
        return String.valueOf(this.q);
    }
}
