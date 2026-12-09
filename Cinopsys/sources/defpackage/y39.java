package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class y39 {
    public final LinkedHashMap a = new LinkedHashMap();
    public final v4a b = new v4a();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, la3 la3Var) {
        w39 w39Var;
        v4a v4aVar;
        if (la3Var instanceof w39) {
            w39Var = (w39) la3Var;
            int i = w39Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                w39Var.z = i - Integer.MIN_VALUE;
            } else {
                w39Var = new w39(this, la3Var);
            }
        } else {
            w39Var = new w39(this, la3Var);
        }
        Object obj = w39Var.x;
        int i2 = w39Var.z;
        if (i2 == 0) {
            d26.N(obj);
            w39Var.v = str;
            v4aVar = this.b;
            w39Var.w = v4aVar;
            w39Var.z = 1;
            Object objC = v4aVar.c(w39Var);
            jc3 jc3Var = jc3.q;
            if (objC == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            v4a v4aVar2 = w39Var.w;
            String str2 = w39Var.v;
            d26.N(obj);
            v4aVar = v4aVar2;
            str = str2;
        }
        try {
            LinkedHashMap linkedHashMap = this.a;
            gu3 gu3Var = gu3.a;
            linkedHashMap.put(str, new Long(gu3.A()));
            return woi.a;
        } finally {
            v4aVar.g(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object b(long j, la3 la3Var) {
        x39 x39Var;
        v4a v4aVar;
        LinkedHashMap linkedHashMap = this.a;
        if (la3Var instanceof x39) {
            x39Var = (x39) la3Var;
            int i = x39Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                x39Var.z = i - Integer.MIN_VALUE;
            } else {
                x39Var = new x39(this, la3Var);
            }
        } else {
            x39Var = new x39(this, la3Var);
        }
        Object obj = x39Var.x;
        int i2 = x39Var.z;
        if (i2 == 0) {
            d26.N(obj);
            v4aVar = this.b;
            x39Var.w = v4aVar;
            x39Var.v = (int) j;
            x39Var.z = 1;
            Object objC = v4aVar.c(x39Var);
            jc3 jc3Var = jc3.q;
            if (objC == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = x39Var.v;
            v4aVar = x39Var.w;
            d26.N(obj);
        }
        try {
            gu3 gu3Var = gu3.a;
            long jA = gu3.A() - j;
            Collection collectionValues = linkedHashMap.values();
            collectionValues.getClass();
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                if (((Long) it.next()).longValue() < jA) {
                    it.remove();
                }
            }
            return ql2.D1(linkedHashMap.keySet());
        } finally {
            v4aVar.g(null);
        }
    }
}
