package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class us1 {
    public final zs1 a;
    public final wt1 b;
    public final zt1 c;
    public final int d;
    public final m1g e;
    public final int[] f;
    public final ep1 g;
    public long h;
    public int i;

    public us1(zs1 zs1Var, wt1 wt1Var, zt1 zt1Var, long j) {
        zs1Var.getClass();
        wt1Var.getClass();
        zt1Var.getClass();
        this.a = zs1Var;
        this.b = wt1Var;
        this.c = zt1Var;
        this.d = (int) j;
        byte[] bArr = wt1Var.q;
        if (bArr.length <= 0) {
            ds.i("Empty match string not permitted for scanning");
            throw null;
        }
        this.e = zs1Var.h();
        int[] iArr = new int[bArr.length];
        int length = bArr.length;
        int i = 0;
        for (int i2 = 1; i2 < length; i2++) {
            while (i > 0 && wt1Var.a(i2) != wt1Var.a(i)) {
                i = iArr[i - 1];
            }
            if (wt1Var.a(i2) == wt1Var.a(i)) {
                i++;
            }
            iArr[i2] = i;
        }
        this.f = iArr;
        this.g = new ep1();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0045  */
    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    /* JADX WARN: Code duplicated, block: B:27:0x006f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x008d -> B:19:0x003f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(defpackage.la3 r13) {
        /*
            r12 = this;
            boolean r0 = r13 instanceof defpackage.rs1
            if (r0 == 0) goto L13
            r0 = r13
            rs1 r0 = (defpackage.rs1) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            rs1 r0 = new rs1
            r0.<init>(r12, r13)
        L18:
            java.lang.Object r13 = r0.v
            int r1 = r0.x
            woi r2 = defpackage.woi.a
            r3 = 3
            r4 = 2
            r5 = 1
            m1g r6 = r12.e
            jc3 r7 = defpackage.jc3.q
            if (r1 == 0) goto L3c
            if (r1 == r5) goto L38
            if (r1 == r4) goto L3c
            if (r1 != r3) goto L31
            defpackage.d26.N(r13)
            return r2
        L31:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r12)
            r12 = 0
            return r12
        L38:
            defpackage.d26.N(r13)
            goto L51
        L3c:
            defpackage.d26.N(r13)
        L3f:
            boolean r13 = r6.t()
            if (r13 == 0) goto L59
            r0.x = r5
            ys1 r13 = defpackage.zs1.a
            zs1 r13 = r12.a
            java.lang.Object r13 = r13.d(r5, r0)
            if (r13 == r7) goto Lab
        L51:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto Lac
        L59:
            wt1 r13 = r12.b
            r1 = 0
            byte r13 = r13.a(r1)
            r8 = 0
            r1 = 6
            long r8 = defpackage.ul8.F(r6, r13, r8, r1)
            r10 = -1
            int r13 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            zt1 r1 = r12.c
            if (r13 != 0) goto L90
            r6.getClass()
            r13 = r6
            ep1 r13 = (defpackage.ep1) r13
            long r8 = r13.u
            r12.b(r8)
            long r8 = r12.h
            ep1 r10 = r1.f()
            long r10 = r13.v(r10)
            long r10 = r10 + r8
            r12.h = r10
            r0.x = r4
            java.lang.Object r13 = defpackage.o7g.b0(r1, r0)
            if (r13 != r7) goto L3f
            goto Lab
        L90:
            r12.b(r8)
            long r4 = r12.h
            ep1 r13 = r1.f()
            r13.getClass()
            long r8 = r6.u(r13, r8)
            long r8 = r8 + r4
            r12.h = r8
            r0.x = r3
            java.lang.Object r12 = defpackage.o7g.b0(r1, r0)
            if (r12 != r7) goto Lac
        Lab:
            return r7
        Lac:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.us1.a(la3):java.lang.Object");
    }

    public final void b(long j) throws IOException {
        long j2 = this.h + j;
        long j3 = this.d;
        if (j2 <= j3) {
            return;
        }
        StringBuilder sbU = bjb.u(j3, "Limit of ", " bytes exceeded while searching for \"");
        wt1 wt1Var = this.b;
        wt1Var.getClass();
        sbU.append(edg.B0(edg.t0(wt1Var.q), "\n", "\\n", false));
        sbU.append('\"');
        throw new IOException(sbU.toString());
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:27:0x0064  */
    /* JADX WARN: Code duplicated, block: B:32:0x0070  */
    /* JADX WARN: Code duplicated, block: B:37:0x009d  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:52:0x0080 A[ADDED_TO_REGION, EDGE_INSN: B:52:0x0080->B:35:0x0080 BREAK  A[LOOP:0: B:30:0x006c->B:34:0x0076], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x003f -> B:25:0x0058). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x004b -> B:21:0x004d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(defpackage.la3 r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.us1.c(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0068 A[PHI: r10 r11
      0x0068: PHI (r10v3 boolean) = (r10v6 boolean), (r10v8 boolean) binds: [B:24:0x0066, B:19:0x0045] A[DONT_GENERATE, DONT_INLINE]
      0x0068: PHI (r11v4 java.lang.Object) = (r11v14 java.lang.Object), (r11v1 java.lang.Object) binds: [B:24:0x0066, B:19:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0072  */
    /* JADX WARN: Code duplicated, block: B:32:0x0095  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c2 A[PHI: r10
      0x00c2: PHI (r10v2 boolean) = (r10v3 boolean), (r10v6 boolean) binds: [B:26:0x006e, B:22:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x00cc A[PHI: r10
      0x00cc: PHI (r10v1 boolean) = (r10v2 boolean), (r10v9 boolean) binds: [B:35:0x00ca, B:18:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008b, code lost:
    
        if (r1.e(r0) != r6) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d4, code lost:
    
        if (r11 == r6) goto L38;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x0095, please report this as an issue */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00d4 -> B:39:0x00d7). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(boolean r10, defpackage.la3 r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.us1.d(boolean, la3):java.lang.Object");
    }
}
