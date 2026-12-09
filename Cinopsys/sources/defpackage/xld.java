package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class xld extends pzi {
    public final String b;
    public final mmd c;
    public final ki6 d;
    public final ef8 e = new ef8("SavedFilterEditorVM");
    public final n5g f;
    public final oyc g;

    /* JADX WARN: Multi-variable type inference failed */
    public xld(String str, mmd mmdVar, ki6 ki6Var) {
        this.b = str;
        this.c = mmdVar;
        this.d = ki6Var;
        omd omdVar = new omd(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 1048575);
        ym4 ym4Var = ym4.q;
        dvf dvfVar = dvf.t;
        n5g n5gVarA = o5g.a(new rld(false, "", omdVar, dvfVar, dvfVar, false, false, false, ym4Var));
        this.f = n5gVarA;
        this.g = rn3.s(n5gVarA);
        i53.A(e9e.r(this), null, null, new k62(this, 0 == true ? 1 : 0, (byte) 12), 3);
    }

    public static ArrayList h(List list, Object obj) {
        return list.contains(obj) ? ql2.d1(list, obj) : ql2.g1(list, obj);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0049, code lost:
    
        if (r6 == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.nmd r5, defpackage.la3 r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof defpackage.uld
            if (r0 == 0) goto L13
            r0 = r6
            uld r0 = (defpackage.uld) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            uld r0 = new uld
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.v
            int r1 = r0.x
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L2f
            if (r1 == r3) goto L2b
            if (r1 == r2) goto L2b
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r4)
            r4 = 0
            return r4
        L2b:
            defpackage.d26.N(r6)     // Catch: java.lang.Throwable -> L4f
            goto L4c
        L2f:
            defpackage.d26.N(r6)
            nmd r6 = defpackage.nmd.v     // Catch: java.lang.Throwable -> L4f
            ki6 r4 = r4.d     // Catch: java.lang.Throwable -> L4f
            jc3 r1 = defpackage.jc3.q
            if (r5 != r6) goto L43
            r0.x = r3     // Catch: java.lang.Throwable -> L4f
            java.lang.Object r6 = r4.c(r0)     // Catch: java.lang.Throwable -> L4f
            if (r6 != r1) goto L4c
            goto L4b
        L43:
            r0.x = r2     // Catch: java.lang.Throwable -> L4f
            java.lang.Object r6 = r4.b(r0)     // Catch: java.lang.Throwable -> L4f
            if (r6 != r1) goto L4c
        L4b:
            return r1
        L4c:
            java.util.List r6 = (java.util.List) r6     // Catch: java.lang.Throwable -> L4f
            goto L55
        L4f:
            r4 = move-exception
            acd r6 = new acd
            r6.<init>(r4)
        L55:
            java.lang.Throwable r4 = defpackage.dcd.a(r6)
            if (r4 == 0) goto L5d
            mp4 r6 = defpackage.mp4.q
        L5d:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xld.e(nmd, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x005b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0077  */
    /* JADX WARN: Code duplicated, block: B:24:0x007a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x005b -> B:12:0x0030). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object f(defpackage.nmd r18, defpackage.la3 r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r19
            boolean r2 = r1 instanceof defpackage.vld
            if (r2 == 0) goto L17
            r2 = r1
            vld r2 = (defpackage.vld) r2
            int r3 = r2.B
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.B = r3
            goto L1c
        L17:
            vld r2 = new vld
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.z
            int r3 = r2.B
            r4 = 1
            if (r3 == 0) goto L39
            if (r3 != r4) goto L32
            rld r3 = r2.y
            java.lang.Object r5 = r2.x
            n5g r6 = r2.w
            nmd r7 = r2.v
            defpackage.d26.N(r1)
        L30:
            r8 = r3
            goto L5f
        L32:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            r0 = 0
            return r0
        L39:
            defpackage.d26.N(r1)
            n5g r1 = r0.f
            r6 = r1
            r1 = r18
        L41:
            java.lang.Object r5 = r6.getValue()
            r3 = r5
            rld r3 = (defpackage.rld) r3
            r2.v = r1
            r2.w = r6
            r2.x = r5
            r2.y = r3
            r2.B = r4
            java.lang.Object r7 = r0.e(r1, r2)
            jc3 r8 = defpackage.jc3.q
            if (r7 != r8) goto L5b
            return r8
        L5b:
            r8 = r7
            r7 = r1
            r1 = r8
            goto L30
        L5f:
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            mx6 r11 = defpackage.ayc.h0(r1)
            r15 = 0
            r16 = 503(0x1f7, float:7.05E-43)
            r9 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            rld r1 = defpackage.rld.a(r8, r9, r10, r11, r12, r13, r14, r15, r16)
            boolean r1 = r6.i(r5, r1)
            if (r1 == 0) goto L7a
            woi r0 = defpackage.woi.a
            return r0
        L7a:
            r1 = r7
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xld.f(nmd, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(la3 la3Var) {
        wld wldVar;
        Object acdVar;
        n5g n5gVar;
        Object value;
        if (la3Var instanceof wld) {
            wldVar = (wld) la3Var;
            int i = wldVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                wldVar.x = i - Integer.MIN_VALUE;
            } else {
                wldVar = new wld(this, la3Var);
            }
        } else {
            wldVar = new wld(this, la3Var);
        }
        Object objY = wldVar.v;
        int i2 = wldVar.x;
        ja3 ja3Var = null;
        byte b = 1;
        try {
            if (i2 == 0) {
                d26.N(objY);
                ki6 ki6Var = this.d;
                wldVar.x = 1;
                objY = ki6Var.c.y(new ai6(ki6Var, ja3Var, b), wldVar);
                jc3 jc3Var = jc3.q;
                if (objY == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objY);
            }
            acdVar = (List) objY;
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        if (dcd.a(acdVar) != null) {
            acdVar = mp4.q;
        }
        List list = (List) acdVar;
        do {
            n5gVar = this.f;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, rld.a((rld) value, null, null, null, ayc.h0(list), false, false, null, 495)));
        return woi.a;
    }

    public final void i(gt5 gt5Var) {
        n5g n5gVar;
        Object value;
        rld rldVar;
        do {
            n5gVar = this.f;
            value = n5gVar.getValue();
            rldVar = (rld) value;
        } while (!n5gVar.i(value, rld.a(rldVar, null, (omd) gt5Var.j(rldVar.c), null, null, false, false, null, 507)));
    }
}
