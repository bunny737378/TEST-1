package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class boa {
    public boolean b;
    public final ArrayList a = new ArrayList();
    public final CopyOnWriteArrayList c = new CopyOnWriteArrayList();

    public boa(boolean z) {
        this.b = z;
    }

    public abstract void b();

    public final void e() throws Exception {
        CopyOnWriteArrayList copyOnWriteArrayList = this.c;
        Iterator it = copyOnWriteArrayList.iterator();
        it.getClass();
        while (it.hasNext()) {
            cg5.z((AutoCloseable) it.next());
        }
        copyOnWriteArrayList.clear();
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((aoa) obj).h();
        }
        arrayList.clear();
    }

    public final void f(boolean z) {
        this.b = z;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            aoa aoaVar = (aoa) obj;
            aoaVar.i(aoaVar.i && z);
        }
    }

    public void a() {
    }

    public void c(tu0 tu0Var) {
    }

    public void d(tu0 tu0Var) {
    }
}
