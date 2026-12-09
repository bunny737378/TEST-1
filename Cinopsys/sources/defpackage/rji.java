package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class rji {
    public final int a;
    public final byte b;
    public final AtomicReference c;
    public final i23 d;

    /* JADX WARN: Multi-variable type inference failed */
    public rji(int i, long j) {
        this.a = (int) j;
        this.b = i;
        vdb vdbVar = vdb.v;
        vdbVar.getClass();
        this.c = new AtomicReference(vdbVar);
        this.d = new i23();
    }

    public final Object a(Object obj) {
        AtomicReference atomicReference;
        tdb tdbVar;
        Object obj2;
        tdb tdbVarI;
        Object obj3;
        gu3 gu3Var = gu3.a;
        long jA = gu3.A();
        do {
            atomicReference = this.c;
            tdbVar = (tdb) atomicReference.get();
            k3b k3bVar = (k3b) tdbVar.get(obj);
            obj2 = null;
            if (k3bVar != null && (obj3 = k3bVar.t) != null && jA - ((Number) k3bVar.q).longValue() < this.a) {
                obj2 = obj3;
            }
            if (k3bVar == null) {
                tdbVarI = tdbVar;
            } else {
                tdbVarI = obj2 != null ? tdbVar.e(obj).i(obj, k3bVar) : tdbVar.e(obj);
            }
        } while (!bvc.C(atomicReference, tdbVar, tdbVarI));
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00fa A[Catch: all -> 0x011c, LOOP:1: B:50:0x00ef->B:52:0x00fa, LOOP_END, TryCatch #3 {all -> 0x011c, blocks: (B:13:0x0035, B:48:0x00d1, B:49:0x00e1, B:50:0x00ef, B:52:0x00fa, B:53:0x010a), top: B:80:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00bb, code lost:
    
        if (r2 == null) goto L44;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.lang.Object r15, boolean r16, defpackage.gt5 r17, defpackage.ja3 r18) {
        /*
            Method dump skipped, instruction units count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rji.b(java.lang.Object, boolean, gt5, ja3):java.lang.Object");
    }

    public /* synthetic */ rji(long j) {
        this(64, j);
    }
}
