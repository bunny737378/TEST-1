package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public abstract class kv5 implements Cloneable {
    public final qv5 q;
    public qv5 t;

    public kv5(qv5 qv5Var) {
        this.q = qv5Var;
        if (qv5Var.m()) {
            ds.i("Default instance must be immutable.");
            throw null;
        }
        this.t = qv5Var.o();
    }

    public static void g(List list, List list2) {
        byte[] bArr = l67.a;
        list.getClass();
        if (list instanceof g47) {
            list2.addAll(list);
            return;
        }
        int size = list.size();
        if (list2 instanceof ArrayList) {
            ((ArrayList) list2).ensureCapacity(list2.size() + size);
        } else if (list2 instanceof zfc) {
            zfc zfcVar = (zfc) list2;
            int i = zfcVar.u + size;
            Object[] objArr = zfcVar.t;
            if (i > objArr.length) {
                if (objArr.length == 0) {
                    zfcVar.t = new Object[Math.max(i, 10)];
                } else {
                    int length = objArr.length;
                    while (length < i) {
                        length = bjb.c(length, 3, 2, 1, 10);
                    }
                    zfcVar.t = Arrays.copyOf(zfcVar.t, length);
                }
            }
        }
        int size2 = list2.size();
        if (!(list instanceof RandomAccess)) {
            for (Object obj : list) {
                if (obj == null) {
                    k(size2, list2);
                    throw null;
                }
                list2.add(obj);
            }
            return;
        }
        int size3 = list.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj2 = list.get(i2);
            if (obj2 == null) {
                k(size2, list2);
                throw null;
            }
            list2.add(obj2);
        }
    }

    public static void k(int i, List list) {
        String str = "Element at index " + (list.size() - i) + " is null.";
        for (int size = list.size() - 1; size >= i; size--) {
            list.remove(size);
        }
        throw new NullPointerException(str);
    }

    public final Object clone() {
        kv5 kv5Var = (kv5) this.q.j(5);
        kv5Var.t = i();
        return kv5Var;
    }

    public final qv5 h() {
        qv5 qv5VarI = i();
        qv5VarI.getClass();
        boolean zC = true;
        byte bByteValue = ((Byte) qv5VarI.j(1)).byteValue();
        if (bByteValue != 1) {
            if (bByteValue == 0) {
                zC = false;
            } else {
                wfc wfcVar = wfc.b;
                wfcVar.getClass();
                zC = wfcVar.a(qv5VarI.getClass()).c(qv5VarI);
                qv5VarI.j(2);
            }
        }
        if (zC) {
            return qv5VarI;
        }
        throw new wv2("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final qv5 i() {
        boolean zM = this.t.m();
        qv5 qv5Var = this.t;
        if (!zM) {
            return qv5Var;
        }
        qv5Var.getClass();
        wfc wfcVar = wfc.b;
        wfcVar.getClass();
        wfcVar.a(qv5Var.getClass()).b(qv5Var);
        qv5Var.n();
        return this.t;
    }

    public final void j() {
        if (this.t.m()) {
            return;
        }
        qv5 qv5VarO = this.q.o();
        qv5 qv5Var = this.t;
        wfc wfcVar = wfc.b;
        wfcVar.getClass();
        wfcVar.a(qv5VarO.getClass()).a(qv5VarO, qv5Var);
        this.t = qv5VarO;
    }
}
