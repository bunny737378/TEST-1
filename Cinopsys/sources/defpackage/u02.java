package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class u02 extends q2 {
    public final /* synthetic */ byte q;
    public final Object t;

    public u02(v02 v02Var) {
        this.q = (byte) 0;
        this.t = v02Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.q) {
            case 0:
                obj.getClass();
                throw new UnsupportedOperationException("CaseInsensitiveMap.values does not support add");
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // defpackage.q2
    public final int b() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                return ((v02) obj).u;
            case 1:
                return ((bdb) obj).c();
            case 2:
                return ((cdb) obj).c();
            default:
                return ((wdb) obj).c();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.q) {
            case 1:
                ((bdb) this.t).clear();
                break;
            case 2:
                ((cdb) this.t).clear();
                break;
            case 3:
                ((wdb) this.t).clear();
                break;
            default:
                super.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.q) {
            case 1:
                return ((bdb) this.t).containsValue(obj);
            case 2:
                return ((cdb) this.t).containsValue(obj);
            case 3:
                return ((wdb) this.t).containsValue(obj);
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.q;
        int i = 0;
        Object obj = this.t;
        switch (b) {
            case 0:
                return new t02((v02) obj);
            case 1:
                bdb bdbVar = (bdb) obj;
                bdbVar.getClass();
                gii[] giiVarArr = new gii[8];
                while (i < 8) {
                    giiVarArr[i] = new iii((byte) 2);
                    i++;
                }
                return new idb(bdbVar, giiVarArr);
            case 2:
                cdb cdbVar = (cdb) obj;
                hii[] hiiVarArr = new hii[8];
                while (i < 8) {
                    hiiVarArr[i] = new kii((byte) 1);
                    i++;
                }
                return new jdb(cdbVar, hiiVarArr);
            default:
                return new xdb((wdb) obj, (byte) 2);
        }
    }

    public /* synthetic */ u02(s2 s2Var, byte b) {
        this.q = b;
        this.t = s2Var;
    }
}
