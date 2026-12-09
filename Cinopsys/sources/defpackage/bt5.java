package defpackage;

import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class bt5 {
    public final Executor a;
    public final fw2 b;
    public final Object c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final n0 h;

    public bt5(Executor executor, fw2 fw2Var) {
        executor.getClass();
        this.a = executor;
        this.b = fw2Var;
        this.c = new Object();
        this.g = new ArrayList();
        this.h = new n0(this, (byte) 7);
    }

    public final void a() {
        synchronized (this.c) {
            this.f = true;
            ArrayList arrayList = this.g;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((et5) obj).b();
            }
            this.g.clear();
        }
    }
}
