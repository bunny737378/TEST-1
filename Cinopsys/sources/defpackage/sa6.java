package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class sa6 extends ybd implements ut5 {
    public final /* synthetic */ ta6 A;
    public Iterator u;
    public int[] v;
    public int w;
    public int x;
    public boolean y;
    public /* synthetic */ ja3 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa6(ta6 ta6Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = ta6Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((sa6) v((ja3) obj2, (c9e) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        sa6 sa6Var = new sa6(this.A, ja3Var);
        sa6Var.z = (ja3) obj;
        return sa6Var;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0032  */
    /* JADX WARN: Code duplicated, block: B:19:0x0061  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0032 -> B:12:0x003b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0043 -> B:18:0x005c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r10) {
        /*
            r9 = this;
            ja3 r0 = r9.z
            c9e r0 = (defpackage.c9e) r0
            boolean r1 = r9.y
            ta6 r2 = r9.A
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L22
            if (r1 != r4) goto L1b
            int r1 = r9.x
            int r5 = r9.w
            int[] r6 = r9.v
            java.util.Iterator r7 = r9.u
            defpackage.d26.N(r10)
            r10 = r7
            goto L5c
        L1b:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            r9 = 0
            return r9
        L22:
            defpackage.d26.N(r10)
            java.util.ArrayList r10 = r2.a
            java.util.Iterator r10 = r10.iterator()
            r1 = r3
        L2c:
            boolean r5 = r10.hasNext()
            if (r5 == 0) goto L63
            java.lang.Object r5 = r10.next()
            int[] r5 = (int[]) r5
            r6 = r5
            r5 = r1
            r1 = r3
        L3b:
            int r7 = r6.length
            if (r1 >= r7) goto L61
            int r7 = r2.a(r5)
            r8 = -1
            if (r7 == r8) goto L5c
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r5)
            r9.z = r0
            r9.u = r10
            r9.v = r6
            r9.w = r5
            r9.x = r1
            r9.y = r4
            r0.d(r9, r2)
            jc3 r9 = defpackage.jc3.q
            return r9
        L5c:
            int r1 = r1 + 6
            int r5 = r5 + 6
            goto L3b
        L61:
            r1 = r5
            goto L2c
        L63:
            woi r9 = defpackage.woi.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sa6.x(java.lang.Object):java.lang.Object");
    }
}
