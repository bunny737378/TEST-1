package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.UUID;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class wfl {
    public static final WeakHashMap a = new WeakHashMap();
    public static final WeakHashMap b = new WeakHashMap();

    public static void a(Throwable th) {
        Throwable cause;
        boolean z;
        j7k j7kVar;
        ufl uflVar;
        WeakHashMap weakHashMap = b;
        synchronized (weakHashMap) {
            cause = th;
            while (true) {
                if (cause == null) {
                    z = false;
                    break;
                } else {
                    if (weakHashMap.containsKey(cause)) {
                        z = true;
                        break;
                    }
                    cause = cause.getCause();
                }
            }
            weakHashMap.put(th, Boolean.valueOf(z));
        }
        if (cause == null) {
            WeakHashMap weakHashMap2 = a;
            synchronized (weakHashMap2) {
                Throwable cause2 = th;
                while (true) {
                    if (cause2 == null) {
                        j7kVar = null;
                        break;
                    } else {
                        if (weakHashMap2.containsKey(cause2)) {
                            weakHashMap2.put(th, (vfl) weakHashMap2.get(cause2));
                            j7kVar = new j7k();
                            break;
                        }
                        cause2 = cause2.getCause();
                    }
                }
            }
            if (j7kVar != null || (uflVar = agl.c().b) == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (uflVar = agl.c().b; uflVar != null; uflVar = uflVar.q) {
                arrayList.add(uflVar);
            }
            UUID uuid = ((ufl) arrayList.get(0)).t;
            ((ufl) arrayList.get(0)).getClass();
            int size = arrayList.size();
            fx6 fx6Var = nx6.t;
            qgl.v(size, "expectedSize");
            qgl.v(size, "initialCapacity");
            Object[] objArrCopyOf = new Object[size];
            int size2 = arrayList.size();
            qgl.v(size2, "expectedSize");
            qgl.v(size2, "initialCapacity");
            Object[] objArrCopyOf2 = new Object[size2];
            int i = 0;
            boolean z2 = false;
            int i2 = 0;
            boolean z3 = false;
            for (ufl uflVar2 : d26.K(arrayList)) {
                String str = uflVar2.v;
                int iB = qx6.b(objArrCopyOf2.length, i2 + 1);
                if (iB > objArrCopyOf2.length || z3) {
                    objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, iB);
                    z3 = false;
                }
                int i3 = i2 + 1;
                objArrCopyOf2[i2] = str;
                hgl hglVarG = uflVar2.g();
                hglVarG.getClass();
                int iB2 = qx6.b(objArrCopyOf.length, i + 1);
                if (iB2 > objArrCopyOf.length || z2) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iB2);
                    z2 = false;
                }
                objArrCopyOf[i] = hglVarG;
                i++;
                i2 = i3;
            }
            WeakHashMap weakHashMap3 = a;
            synchronized (weakHashMap3) {
                d2d d2dVarM = nx6.m(i2, objArrCopyOf2);
                if (d2dVarM == null) {
                    throw new NullPointerException("Null spansNames");
                }
                d2d d2dVarM2 = nx6.m(i, objArrCopyOf);
                if (d2dVarM2 == null) {
                    throw new NullPointerException("Null extras");
                }
                weakHashMap3.put(th, new vfl(d2dVarM, d2dVarM2, uuid));
            }
        }
    }
}
