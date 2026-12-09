package defpackage;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class ch7 {
    public static final er4 g = new er4((byte) 19);
    public final Context a;
    public final LinkedHashMap b;
    public int c;
    public final int d;
    public final LinkedHashSet e;
    public final Set f;

    public ch7(Context context, LinkedHashMap linkedHashMap, int i, int i2, Set set) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.a = context;
        this.b = linkedHashMap;
        this.c = i;
        this.d = i2;
        this.e = linkedHashSet;
        this.f = set;
    }

    public final int a(on4 on4Var) {
        nj7 nj7VarI = qsh.i(on4Var);
        synchronized (this) {
            Integer num = (Integer) this.b.get(nj7VarI);
            if (num != null) {
                int iIntValue = num.intValue();
                this.e.add(Integer.valueOf(iIntValue));
                return iIntValue;
            }
            int i = this.c;
            while (this.f.contains(Integer.valueOf(i))) {
                i = (i + 1) % rj7.c;
                if (i == this.c) {
                    throw new IllegalArgumentException("Cannot assign a valid layout index to the new layout: no free index left.");
                }
            }
            this.c = (i + 1) % rj7.c;
            this.e.add(Integer.valueOf(i));
            this.f.add(Integer.valueOf(i));
            this.b.put(nj7VarI, Integer.valueOf(i));
            return i;
        }
    }

    public final Object b(nc0 nc0Var) throws Throwable {
        Object objD = cy5.a.d(this.a, uj7.b, qsh.w(this.d), new p6(this, null, (byte) 24), nc0Var);
        return objD == jc3.q ? objD : woi.a;
    }
}
