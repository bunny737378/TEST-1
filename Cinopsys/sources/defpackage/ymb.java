package defpackage;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public final class ymb {
    public final byte a;
    public final gt5 b;
    public final ReentrantLock c = new ReentrantLock();
    public final v4a d = new v4a();
    public int e;
    public boolean f;
    public final e53[] g;
    public final q8e h;
    public final je0 i;

    /* JADX WARN: Multi-variable type inference failed */
    public ymb(int i, gt5 gt5Var) {
        this.a = i;
        this.b = gt5Var;
        this.g = new e53[i];
        this.h = new q8e(i);
        this.i = new je0(i);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0076, code lost:
    
        if (r12 == r10) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.la3 r12) {
        /*
            r11 = this;
            je0 r0 = r11.i
            boolean r1 = r12 instanceof defpackage.wmb
            if (r1 == 0) goto L15
            r1 = r12
            wmb r1 = (defpackage.wmb) r1
            int r2 = r1.x
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.x = r2
            goto L1a
        L15:
            wmb r1 = new wmb
            r1.<init>(r11, r12)
        L1a:
            java.lang.Object r12 = r1.v
            int r2 = r1.x
            java.lang.String r3 = "Connection pool is closed"
            r4 = 21
            java.util.concurrent.locks.ReentrantLock r5 = r11.c
            q8e r6 = r11.h
            r7 = 2
            r8 = 0
            r9 = 1
            jc3 r10 = defpackage.jc3.q
            if (r2 == 0) goto L3f
            if (r2 == r9) goto L3b
            if (r2 != r7) goto L35
            defpackage.d26.N(r12)     // Catch: java.lang.Throwable -> Lad
            goto L79
        L35:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r11)
            return r8
        L3b:
            defpackage.d26.N(r12)
            goto L4a
        L3f:
            defpackage.d26.N(r12)
            r1.x = r9
            java.lang.Object r12 = r6.a(r1)
            if (r12 == r10) goto L78
        L4a:
            r5.lock()     // Catch: java.lang.Throwable -> Lad
            boolean r12 = r11.f     // Catch: java.lang.Throwable -> La8
            if (r12 != 0) goto La4
            boolean r12 = r0.isEmpty()     // Catch: java.lang.Throwable -> La8
            if (r12 != 0) goto L5f
            java.lang.Object r11 = r0.removeLast()     // Catch: java.lang.Throwable -> La8
            r5.unlock()     // Catch: java.lang.Throwable -> Lad
            return r11
        L5f:
            r5.unlock()     // Catch: java.lang.Throwable -> Lad
            int r12 = r11.e     // Catch: java.lang.Throwable -> Lad
            byte r0 = r11.a     // Catch: java.lang.Throwable -> Lad
            if (r12 >= r0) goto L9c
            v4a r12 = r11.d     // Catch: java.lang.Throwable -> Lad
            d31 r0 = new d31     // Catch: java.lang.Throwable -> Lad
            r2 = 7
            r0.<init>(r11, r8, r2)     // Catch: java.lang.Throwable -> Lad
            r1.x = r7     // Catch: java.lang.Throwable -> Lad
            java.lang.Object r12 = defpackage.qt.S(r12, r0, r1)     // Catch: java.lang.Throwable -> Lad
            if (r12 != r10) goto L79
        L78:
            return r10
        L79:
            e53 r12 = (defpackage.e53) r12     // Catch: java.lang.Throwable -> Lad
            r5.lock()     // Catch: java.lang.Throwable -> Lad
            boolean r0 = r11.f     // Catch: java.lang.Throwable -> L97
            if (r0 != 0) goto L90
            e53[] r0 = r11.g     // Catch: java.lang.Throwable -> L97
            int r1 = r11.e     // Catch: java.lang.Throwable -> L97
            int r2 = r1 + 1
            r11.e = r2     // Catch: java.lang.Throwable -> L97
            r0[r1] = r12     // Catch: java.lang.Throwable -> L97
            r5.unlock()     // Catch: java.lang.Throwable -> Lad
            return r12
        L90:
            r12.close()     // Catch: java.lang.Throwable -> L97
            defpackage.q7b.j0(r4, r3)     // Catch: java.lang.Throwable -> L97
            throw r8     // Catch: java.lang.Throwable -> L97
        L97:
            r11 = move-exception
            r5.unlock()     // Catch: java.lang.Throwable -> Lad
            throw r11     // Catch: java.lang.Throwable -> Lad
        L9c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Lad
            java.lang.String r12 = "Check failed."
            r11.<init>(r12)     // Catch: java.lang.Throwable -> Lad
            throw r11     // Catch: java.lang.Throwable -> Lad
        La4:
            defpackage.q7b.j0(r4, r3)     // Catch: java.lang.Throwable -> La8
            throw r8     // Catch: java.lang.Throwable -> La8
        La8:
            r11 = move-exception
            r5.unlock()     // Catch: java.lang.Throwable -> Lad
            throw r11     // Catch: java.lang.Throwable -> Lad
        Lad:
            r11 = move-exception
            r6.d()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ymb.a(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0056 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x006e A[Catch: all -> 0x007c, TryCatch #1 {all -> 0x007c, blocks: (B:30:0x006a, B:32:0x006e, B:34:0x0074, B:38:0x007b), top: B:46:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0072  */
    /* JADX WARN: Code duplicated, block: B:34:0x0074 A[Catch: all -> 0x007c, TryCatch #1 {all -> 0x007c, blocks: (B:30:0x006a, B:32:0x006e, B:34:0x0074, B:38:0x007b), top: B:46:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0078 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x007b A[Catch: all -> 0x007c, TRY_LEAVE, TryCatch #1 {all -> 0x007c, blocks: (B:30:0x006a, B:32:0x006e, B:34:0x0074, B:38:0x007b), top: B:46:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0057 -> B:25:0x0059). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:24:0x0057
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(long r8, defpackage.w10 r10, defpackage.la3 r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof defpackage.xmb
            if (r0 == 0) goto L13
            r0 = r11
            xmb r0 = (defpackage.xmb) r0
            int r1 = r0.A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.A = r1
            goto L18
        L13:
            xmb r0 = new xmb
            r0.<init>(r7, r11)
        L18:
            java.lang.Object r11 = r0.y
            int r1 = r0.A
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2e
            long r8 = r0.v
            o1d r10 = r0.x
            w10 r1 = r0.w
            defpackage.d26.N(r11)     // Catch: java.lang.Throwable -> L2c
            goto L59
        L2c:
            r11 = move-exception
            goto L65
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            return r3
        L34:
            defpackage.d26.N(r11)
        L37:
            o1d r11 = new o1d
            r11.<init>()
            oza r1 = new oza     // Catch: java.lang.Throwable -> L63
            r4 = 6
            r1.<init>(r4, r3, r11, r7)     // Catch: java.lang.Throwable -> L63
            r0.w = r10     // Catch: java.lang.Throwable -> L63
            r0.x = r11     // Catch: java.lang.Throwable -> L63
            r0.v = r8     // Catch: java.lang.Throwable -> L63
            r0.A = r2     // Catch: java.lang.Throwable -> L63
            long r4 = defpackage.bf3.g0(r8)     // Catch: java.lang.Throwable -> L63
            java.lang.Object r1 = defpackage.bv3.V(r4, r1, r0)     // Catch: java.lang.Throwable -> L63
            jc3 r4 = defpackage.jc3.q
            if (r1 != r4) goto L57
            return r4
        L57:
            r1 = r10
            r10 = r11
        L59:
            r11 = r10
            r10 = r1
            r1 = r0
            r0 = r3
            goto L6a
        L5e:
            r6 = r1
            r1 = r10
            r10 = r11
            r11 = r6
            goto L65
        L63:
            r1 = move-exception
            goto L5e
        L65:
            r6 = r11
            r11 = r10
            r10 = r1
            r1 = r0
            r0 = r6
        L6a:
            boolean r4 = r0 instanceof defpackage.lbh     // Catch: java.lang.Throwable -> L7c
            if (r4 == 0) goto L72
            r10.b()     // Catch: java.lang.Throwable -> L7c
            goto L79
        L72:
            if (r0 != 0) goto L7b
            java.lang.Object r11 = r11.q     // Catch: java.lang.Throwable -> L7c
            if (r11 == 0) goto L79
            return r11
        L79:
            r0 = r1
            goto L37
        L7b:
            throw r0     // Catch: java.lang.Throwable -> L7c
        L7c:
            r8 = move-exception
            java.lang.Object r9 = r11.q
            e53 r9 = (defpackage.e53) r9
            if (r9 == 0) goto L86
            r7.e(r9)
        L86:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ymb.b(long, w10, la3):java.lang.Object");
    }

    public final void c() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            this.f = true;
            for (e53 e53Var : this.g) {
                if (e53Var != null) {
                    e53Var.close();
                }
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void d(StringBuilder sb) {
        je0 je0Var = this.i;
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            pw7 pw7VarW = bn1.w();
            int i = je0Var.u;
            for (int i2 = 0; i2 < i; i2++) {
                pw7VarW.add(je0Var.get(i2));
            }
            pw7 pw7VarN = bn1.n(pw7VarW);
            sb.append("\t" + toString() + " (");
            sb.append("capacity=" + ((int) this.a) + ", ");
            sb.append("permits=" + Math.max(gf0.a.getIntVolatile(this.h, p8e.x), 0) + ", ");
            sb.append("queue=(size=" + pw7VarN.b() + ")[" + ql2.R0(pw7VarN, null, null, null, null, 63) + "]");
            sb.append(")");
            sb.append('\n');
            e53[] e53VarArr = this.g;
            int length = e53VarArr.length;
            int i3 = 0;
            for (int i4 = 0; i4 < length; i4++) {
                e53 e53Var = e53VarArr[i4];
                i3++;
                sb.append("\t\t[" + i3 + "] - " + (e53Var != null ? e53Var.q.toString() : null));
                sb.append('\n');
                if (e53Var != null) {
                    e53Var.i(sb);
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void e(e53 e53Var) {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            this.i.addLast(e53Var);
            reentrantLock.unlock();
            this.h.d();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
