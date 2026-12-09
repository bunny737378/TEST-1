package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class kok implements dsk {
    public final dsk q;
    public final String t;

    public kok(String str) {
        this.q = dsk.i;
        this.t = str;
    }

    @Override // defpackage.dsk
    public final Boolean b() {
        throw new IllegalStateException("Control is not a boolean");
    }

    @Override // defpackage.dsk
    public final Iterator d() {
        return null;
    }

    @Override // defpackage.dsk
    public final Double e() {
        throw new IllegalStateException("Control is not a double");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kok)) {
            return false;
        }
        kok kokVar = (kok) obj;
        return this.t.equals(kokVar.t) && this.q.equals(kokVar.q);
    }

    @Override // defpackage.dsk
    public final String f() {
        throw new IllegalStateException("Control is not a String");
    }

    public final int hashCode() {
        return this.q.hashCode() + (this.t.hashCode() * 31);
    }

    @Override // defpackage.dsk
    public final dsk o(String str, gi giVar, ArrayList arrayList) {
        throw new IllegalStateException("Control does not have functions");
    }

    @Override // defpackage.dsk
    public final dsk p() {
        return new kok(this.t, this.q.p());
    }

    public kok(String str, dsk dskVar) {
        this.q = dskVar;
        this.t = str;
    }
}
