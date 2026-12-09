package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class odb extends q3 implements tx6 {
    public final xcb q;

    public odb(xcb xcbVar) {
        this.q = xcbVar;
    }

    @Override // defpackage.k0
    public final int b() {
        return this.q.t;
    }

    @Override // defpackage.k0, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.q.containsKey(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        fii fiiVar = this.q.q;
        hii[] hiiVarArr = new hii[8];
        for (int i = 0; i < 8; i++) {
            hiiVarArr[i] = new kii((byte) 0);
        }
        return new pdb(fiiVar, hiiVarArr);
    }
}
