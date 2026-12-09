package defpackage;

import java.io.Closeable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class fc4 implements Closeable {
    public final String q;
    public final long t;
    public final ArrayList u;
    public final /* synthetic */ kc4 v;

    public fc4(kc4 kc4Var, String str, long j, ArrayList arrayList, long[] jArr) {
        str.getClass();
        jArr.getClass();
        this.v = kc4Var;
        this.q = str;
        this.t = j;
        this.u = arrayList;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ArrayList arrayList = this.u;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            mhk.b((l1g) obj);
        }
    }
}
