package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tnk extends bpk {
    public final transient bpk u;

    public tnk(bpk bpkVar) {
        this.u = bpkVar;
    }

    @Override // defpackage.bpk, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.u.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        bpk bpkVar = this.u;
        nal.L(i, bpkVar.size());
        return bpkVar.get((bpkVar.size() - 1) - i);
    }

    @Override // defpackage.bpk
    public final bpk i() {
        return this.u;
    }

    @Override // defpackage.bpk, java.util.List
    public final int indexOf(Object obj) {
        bpk bpkVar = this.u;
        int iLastIndexOf = bpkVar.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return (bpkVar.size() - 1) - iLastIndexOf;
        }
        return -1;
    }

    @Override // defpackage.bpk, java.util.List
    /* JADX INFO: renamed from: k */
    public final bpk subList(int i, int i2) {
        bpk bpkVar = this.u;
        nal.N(i, i2, bpkVar.size());
        return bpkVar.subList(bpkVar.size() - i2, bpkVar.size() - i).i();
    }

    @Override // defpackage.bpk, java.util.List
    public final int lastIndexOf(Object obj) {
        bpk bpkVar = this.u;
        int iIndexOf = bpkVar.indexOf(obj);
        if (iIndexOf >= 0) {
            return (bpkVar.size() - 1) - iIndexOf;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.u.size();
    }
}
