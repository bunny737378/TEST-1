package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class ts4 extends zlb {
    public final n9e l;
    public final cvg m;

    public ts4(final String str, final int i) {
        super(str, null, i);
        this.l = n9e.E;
        this.m = new cvg(new et5() { // from class: ss4
            @Override // defpackage.et5
            public final Object b() {
                int i2 = i;
                i9e[] i9eVarArr = new i9e[i2];
                for (int i3 = 0; i3 < i2; i3++) {
                    i9eVarArr[i3] = zsk.j(str + '.' + this.e[i3], idg.H, new i9e[0]);
                }
                return i9eVarArr;
            }
        });
    }

    @Override // defpackage.zlb, defpackage.i9e
    public final dtk e() {
        return this.l;
    }

    @Override // defpackage.zlb
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof i9e)) {
            return false;
        }
        i9e i9eVar = (i9e) obj;
        return i9eVar.e() == n9e.E && this.a.equals(i9eVar.a()) && e77.i(zsk.k(this), zsk.k(i9eVar));
    }

    @Override // defpackage.zlb
    public final int hashCode() {
        int iHashCode = this.a.hashCode();
        Iterator it = new cf0(this, (byte) 2).iterator();
        int iHashCode2 = 1;
        while (true) {
            ek4 ek4Var = (ek4) it;
            if (!ek4Var.hasNext()) {
                return (iHashCode * 31) + iHashCode2;
            }
            int i = iHashCode2 * 31;
            String str = (String) ek4Var.next();
            iHashCode2 = i + (str != null ? str.hashCode() : 0);
        }
    }

    @Override // defpackage.zlb, defpackage.i9e
    public final i9e j(int i) {
        return ((i9e[]) this.m.getValue())[i];
    }

    @Override // defpackage.zlb
    public final String toString() {
        return ql2.R0(new cf0(this, (byte) 2), ", ", this.a.concat("("), ")", null, 56);
    }
}
