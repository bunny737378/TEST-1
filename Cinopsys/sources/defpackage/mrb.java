package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class mrb {
    public final short a;
    public final long b;
    public final hc3 c;
    public final byte d;
    public final rp1 e;
    public final rp1 f;
    public final ArrayList g;
    public final je0 h;
    public final long i;
    public final int j;

    /* JADX WARN: Multi-variable type inference failed */
    public mrb(int i, long j, hc3 hc3Var, int i2) {
        hc3Var.getClass();
        this.a = i;
        this.b = j;
        this.c = hc3Var;
        this.d = i2;
        ja3 ja3Var = null;
        this.e = rn3.d(-1, 6, null);
        this.f = rn3.d(Integer.MAX_VALUE, 6, null);
        ws4 ws4Var = k60.v;
        ArrayList arrayList = new ArrayList(rl2.t0(ws4Var, 10));
        g2 g2Var = new g2(ws4Var);
        while (g2Var.hasNext()) {
            arrayList.add(new je0());
        }
        this.g = arrayList;
        this.h = new je0();
        this.i = uk4.d(this.b);
        this.j = this.a - this.d;
        i53.A(this.c, null, null, new hrb(this, ja3Var, (byte) 0), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(k60 k60Var, la3 la3Var) {
        jrb jrbVar;
        if (la3Var instanceof jrb) {
            jrbVar = (jrb) la3Var;
            int i = jrbVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                jrbVar.x = i - Integer.MIN_VALUE;
            } else {
                jrbVar = new jrb(this, la3Var);
            }
        } else {
            jrbVar = new jrb(this, la3Var);
        }
        Object obj = jrbVar.v;
        int i2 = jrbVar.x;
        woi woiVar = woi.a;
        if (i2 != 0) {
            if (i2 == 1) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        jrbVar.x = 1;
        fy1 fy1Var = new fy1(1, ayc.J(jrbVar));
        fy1Var.w();
        this.f.j(new irb(k60Var, fy1Var));
        this.e.j(woiVar);
        fy1Var.y(new uo1(this, (byte) 4));
        Object objT = fy1Var.t();
        jc3 jc3Var = jc3.q;
        return objT == jc3Var ? jc3Var : woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0049 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0047 -> B:18:0x0037). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x004b -> B:18:0x0037). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:22:0x0049
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final void b(defpackage.la3 r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof defpackage.krb
            if (r0 == 0) goto L13
            r0 = r7
            krb r0 = (defpackage.krb) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            krb r0 = new krb
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.v
            int r1 = r0.x
            r2 = 2
            r3 = 1
            jc3 r4 = defpackage.jc3.q
            if (r1 == 0) goto L34
            if (r1 == r3) goto L30
            if (r1 != r2) goto L2a
            defpackage.d26.N(r7)     // Catch: java.lang.Exception -> L4a java.util.concurrent.CancellationException -> L55
            goto L37
        L2a:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            return
        L30:
            defpackage.d26.N(r7)
            goto L41
        L34:
            defpackage.d26.N(r7)
        L37:
            r0.x = r3
            rp1 r7 = r6.e
            java.lang.Object r7 = r7.t(r0)
            if (r7 == r4) goto L49
        L41:
            r0.x = r2     // Catch: java.lang.Exception -> L4a java.util.concurrent.CancellationException -> L55
            java.lang.Object r7 = r6.c(r0)     // Catch: java.lang.Exception -> L4a java.util.concurrent.CancellationException -> L55
            if (r7 != r4) goto L37
        L49:
            return
        L4a:
            r7 = move-exception
            vc7 r1 = defpackage.ef8.b
            java.lang.String r1 = "PrioritySlidingWindow"
            java.lang.String r5 = "processQueue failed"
            defpackage.leg.g0(r1, r5, r7)
            goto L37
        L55:
            r6 = move-exception
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mrb.b(la3):void");
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0048 A[LOOP:1: B:18:0x0046->B:19:0x0048, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x006d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0085  */
    /* JADX WARN: Code duplicated, block: B:35:0x009c  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x00fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x009b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0030 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x007f A[ADDED_TO_REGION, EDGE_INSN: B:63:0x007f->B:26:0x007f BREAK  A[LOOP:2: B:21:0x0065->B:25:0x007b], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0096 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00f5 -> B:50:0x00f8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:15:0x0030
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(defpackage.la3 r14) {
        /*
            Method dump skipped, instruction units count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mrb.c(la3):java.lang.Object");
    }
}
