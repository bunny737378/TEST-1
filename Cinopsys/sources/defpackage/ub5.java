package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class ub5 implements b9e {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public ub5(File file) {
        this.a = (byte) 0;
        this.b = file;
        this.c = vb5.q;
    }

    @Override // defpackage.b9e
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new sb5(this);
            default:
                fd5 fd5Var = (fd5) this.b;
                ArrayList arrayList = new ArrayList();
                Iterator it = fd5Var.iterator();
                while (true) {
                    ed5 ed5Var = (ed5) it;
                    if (!ed5Var.hasNext()) {
                        ul2.w0(arrayList, (qv2) this.c);
                        return arrayList.iterator();
                    }
                    arrayList.add(ed5Var.next());
                }
                break;
        }
    }

    public ub5(fd5 fd5Var, qv2 qv2Var) {
        this.a = (byte) 1;
        this.b = fd5Var;
        this.c = qv2Var;
    }
}
