package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class i03 extends RuntimeException {
    public final p3a q;
    public final p3a t;
    public final z2a u;
    public final int v;

    public i03(p3a p3aVar, p3a p3aVar2, z2a z2aVar, int i, Exception exc) {
        super(exc);
        this.q = p3aVar;
        this.t = p3aVar2;
        this.u = z2aVar;
        this.v = i;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        List listN;
        c9e c9eVarV = e9e.v(new h03(this, null));
        if (c9eVarV.hasNext()) {
            Object next = c9eVarV.next();
            if (c9eVarV.hasNext()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                while (c9eVarV.hasNext()) {
                    arrayList.add(c9eVarV.next());
                }
                listN = arrayList;
            } else {
                listN = bn1.N(next);
            }
        } else {
            listN = mp4.q;
        }
        return ycg.n0("\n            |Failed to execute op number " + this.v + ":\n            |" + ql2.R0(ql2.r1(50, listN), "\n", null, null, null, 62) + "\n            ");
    }
}
