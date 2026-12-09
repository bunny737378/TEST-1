package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class kdb extends q3 implements sx6 {
    public final /* synthetic */ byte q;
    public final l2 t;

    public /* synthetic */ kdb(l2 l2Var, byte b) {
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
            case 1:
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
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                return yg7.C((wcb) l2Var, (Map.Entry) obj);
            case 1:
                return ((wcb) l2Var).containsKey(obj);
            default:
                return ((vdb) l2Var).u.containsKey(obj);
        }
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.q;
        l2 l2Var = this.t;
        switch (b) {
            case 0:
                eii eiiVar = ((wcb) l2Var).q;
                eiiVar.getClass();
                gii[] giiVarArr = new gii[8];
                for (int i = 0; i < 8; i++) {
                    giiVarArr[i] = new iii((byte) 0);
                }
                return new mdb(eiiVar, giiVarArr);
            case 1:
                eii eiiVar2 = ((wcb) l2Var).q;
                eiiVar2.getClass();
                gii[] giiVarArr2 = new gii[8];
                for (int i2 = 0; i2 < 8; i2++) {
                    giiVarArr2[i2] = new iii((byte) 1);
                }
                return new mdb(eiiVar2, giiVarArr2);
            default:
                return new beb((vdb) l2Var, (byte) 0);
        }
    }
}
