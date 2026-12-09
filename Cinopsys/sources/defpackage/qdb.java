package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class qdb extends k0 {
    public final /* synthetic */ byte q;
    public final l2 t;

    public /* synthetic */ qdb(l2 l2Var, byte b) {
        this.q = b;
        this.t = l2Var;
    }

    @Override // defpackage.k0
    public final int b() {
        byte b = this.q;
        l2 l2Var = this.t;
        switch (b) {
            case 0:
                return ((wcb) l2Var).t;
            default:
                return ((vdb) l2Var).u.c();
        }
    }

    @Override // defpackage.k0, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        byte b = this.q;
        l2 l2Var = this.t;
        switch (b) {
            case 0:
                return ((wcb) l2Var).containsValue(obj);
            default:
                return ((vdb) l2Var).containsValue(obj);
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.q;
        l2 l2Var = this.t;
        switch (b) {
            case 0:
                eii eiiVar = ((wcb) l2Var).q;
                eiiVar.getClass();
                gii[] giiVarArr = new gii[8];
                for (int i = 0; i < 8; i++) {
                    giiVarArr[i] = new iii((byte) 2);
                }
                return new mdb(eiiVar, giiVarArr);
            default:
                return new beb((vdb) l2Var, (byte) 1);
        }
    }
}
